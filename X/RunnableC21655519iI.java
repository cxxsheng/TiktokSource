package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.DBHelper;
import com.ss.android.common.applog.LogReaper;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.clientreport.data.Config;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19iI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21655519iI implements Runnable {
    public static final ConcurrentHashMap<String, String> f = new ConcurrentHashMap<>();
    public CallbackRunnable _d_p;
    public final Context a;
    public final LogReaper b;
    public C21655619iJ c;
    public ScheduledFuture<?> d;
    public final AtomicBoolean e = new AtomicBoolean(false);

    public final boolean LIZ() {
        C21655619iJ c21655619iJ = this.c;
        if (c21655619iJ == null || c21655619iJ.LJFF != 1 || TextUtils.isEmpty(c21655619iJ.LIZLLL) || TextUtils.isEmpty(c21655619iJ.LJ) || ((HashSet) c21655619iJ.LIZJ).isEmpty() || c21655619iJ.LIZIZ <= 0 || TextUtils.isEmpty(c21655619iJ.LIZ())) {
            return false;
        }
        return true;
    }

    public final synchronized void LIZJ() {
        if (!LIZ()) {
            return;
        }
        ScheduledFuture<?> scheduledFuture = this.d;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.d.cancel(true);
        }
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor().scheduleWithFixedDelay(this, 0L, this.c.LIZIZ, TimeUnit.MILLISECONDS);
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        String strDoPost;
        C21655719iK.LIZLLL("start to pack and report forward events...");
        boolean z = true;
        int i = 1;
        if (!this.e.compareAndSet(false, true)) {
            C21655719iK.LIZIZ("start to pack and report forward events break for working conflict!", null);
            return;
        }
        List<Pair<Long, JSONObject>> arrayList = new ArrayList<>();
        try {
            arrayList = DBHelper.getInstance(this.a).queryForwardEvents(Config.DEFAULT_MAX_FILE_LENGTH);
        } finally {
            try {
                this.e.set(false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pack and report forward events completed. size = ");
                sb.append(arrayList.size());
                C21655719iK.LIZLLL(StringBuilderCache.release(sb));
            } finally {
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            DBHelper.getInstance(this.a).deleteForwardEvents(arrayList);
            JSONObject jSONObject2 = new JSONObject();
            LogReaper logReaper = this.b;
            synchronized (logReaper) {
                jSONObject = new JSONObject();
                C466210I9w.LIZ(logReaper.w, jSONObject);
            }
            C465930I8u.LIZ(this.a, jSONObject);
            InterfaceC21652419hn iHeaderCustomTimelyCallback = AppLog.getIHeaderCustomTimelyCallback();
            if (iHeaderCustomTimelyCallback != null) {
                try {
                    iHeaderCustomTimelyCallback.LIZ(jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.com.app1.for1.EventForwardWorker", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C21655719iK.LIZIZ("custom timely header update failed: ", th);
                    C21657319ia.LIZ.LJIIJJI("forward header update by callback failed", th, true);
                }
            }
            jSONObject2.put("header", jSONObject);
            jSONObject2.put("magic_tag", "ss_app_log");
            jSONObject2.put("_gen_time", System.currentTimeMillis());
            jSONObject2.put("local_time", System.currentTimeMillis() / 1000);
            JSONArray jSONArray = new JSONArray();
            Iterator<Pair<Long, JSONObject>> it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().second);
            }
            jSONObject2.put("event_v3", jSONArray);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            String strLJ = C466730IBw.LJ(NetUtil.addCommonParams(this.c.LIZ(), true), C466730IBw.LIZJ);
            if (StringUtils.isEmpty(strLJ)) {
                C21655719iK.LIZIZ("forward url is empty!", null);
            } else {
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes("UTF-8");
                ConcurrentHashMap<String, String> concurrentHashMap = f;
                C21657319ia.LIZ.LIZJ(1, "forward_request_cnt");
                if (AppLog.getLogEncryptSwitch()) {
                    try {
                        strDoPost = NetUtil.sendEncryptLog(AppLog.getLogCompressor(), strLJ, bytes, this.a, false, null, concurrentHashMap, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, true);
                    } catch (RuntimeException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.com.app1.for1.EventForwardWorker", "ru", "java/lang/RuntimeException", ProfileManager.VERSION);
                        C21655719iK.LIZIZ("send forward with encrypt exception", e);
                        C20469114wQ c20469114wQ = C21657319ia.LIZ;
                        c20469114wQ.LJ(StatsCountKeys.REQUEST_ERROR_COUNT, 1);
                        c20469114wQ.LJIIJJI("send forward with encrypt exception", e, true);
                        i = 1;
                        strDoPost = NetUtil.doPost(strLJ, bytes, true, "application/octet-stream;tt-data=b", false, concurrentHashMap, false, true);
                    }
                } else {
                    i = 1;
                    strDoPost = NetUtil.doPost(strLJ, bytes, true, "application/octet-stream;tt-data=b", false, concurrentHashMap, false, true);
                }
                if (strDoPost == null || strDoPost.isEmpty()) {
                    C20469114wQ c20469114wQ2 = C21657319ia.LIZ;
                    c20469114wQ2.LJ(StatsCountKeys.REQUEST_ERROR_COUNT, i);
                    c20469114wQ2.LIZJ(i, "forward_request_response_empty_cnt");
                    C21655719iK.LIZIZ("send forward response is empty", null);
                }
                JSONObject jSONObject3 = new JSONObject(strDoPost);
                if (!"ss_app_log".equals(jSONObject3.optString("magic_tag")) || !"success".equals(jSONObject3.optString("message"))) {
                    C21657319ia.LIZ.LIZJ(i, "forward_request_failed_cnt");
                    InterfaceC21656119iO interfaceC21656119iO = C21655719iK.LIZ;
                    if (interfaceC21656119iO != null) {
                        interfaceC21656119iO.w("sendLog response is not success", null);
                    }
                }
                C21657319ia.LIZ.LIZJ(arrayList.size(), "forward_event_report_completed");
                this.e.set(false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pack and report forward events completed. size = ");
                sb2.append(arrayList.size());
                C21655719iK.LIZLLL(StringBuilderCache.release(sb2));
            }
        }
    }

    public final void LIZIZ(JSONObject jSONObject) {
        long j;
        Context context = this.a;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("applog_forward");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        C21655619iJ c21655619iJ = new C21655619iJ();
        c21655619iJ.LIZ = jSONObjectOptJSONObject.optInt("version", 0);
        int iOptInt = jSONObjectOptJSONObject.optInt("interval", -1);
        if (iOptInt >= 0) {
            j = iOptInt * 1000;
        } else {
            j = 60000;
        }
        c21655619iJ.LIZIZ = j;
        c21655619iJ.LJ = jSONObjectOptJSONObject.optString("forward_report_path");
        c21655619iJ.LIZLLL = jSONObjectOptJSONObject.optString("forward_report_host");
        c21655619iJ.LJFF = jSONObjectOptJSONObject.optInt("forward_open", 0);
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("events");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                ((HashSet) c21655619iJ.LIZJ).add(jSONArrayOptJSONArray.optString(i));
            }
        }
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "applog_forward", 0).edit();
        editorEdit.putInt("version", c21655619iJ.LIZ);
        editorEdit.putLong("interval", c21655619iJ.LIZIZ);
        editorEdit.putStringSet("events", c21655619iJ.LIZJ);
        editorEdit.putString("forward_report_host", c21655619iJ.LIZLLL);
        editorEdit.putString("forward_report_path", c21655619iJ.LJ);
        editorEdit.putInt("forward_open", c21655619iJ.LJFF);
        editorEdit.apply();
        C21655619iJ c21655619iJ2 = this.c;
        if (c21655619iJ2 != null && c21655619iJ2.equals(c21655619iJ)) {
            return;
        }
        this.c = c21655619iJ;
        LIZJ();
    }

    public RunnableC21655519iI(Context context, LogReaper logReaper) {
        this.a = context;
        this.b = logReaper;
        C21655619iJ c21655619iJ = new C21655619iJ();
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "applog_forward", 0);
        int i = sharedPreferences.getInt("version", -1);
        if (i == -1) {
            c21655619iJ = null;
        } else {
            c21655619iJ.LIZ = i;
            c21655619iJ.LIZIZ = sharedPreferences.getLong("interval", 60000L);
            c21655619iJ.LIZJ.addAll(sharedPreferences.getStringSet("events", new HashSet()));
            c21655619iJ.LJ = sharedPreferences.getString("forward_report_path", "");
            c21655619iJ.LIZLLL = sharedPreferences.getString("forward_report_host", "");
            c21655619iJ.LJFF = sharedPreferences.getInt("forward_open", 0);
        }
        this.c = c21655619iJ;
        LIZJ();
    }

    public void onEvent(String str, AbstractC453580Hjl<JSONObject> abstractC453580Hjl) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (!LIZ() || !((HashSet) this.c.LIZJ).contains(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append(str);
        sb.append(" send forward...");
        C21655719iK.LIZLLL(StringBuilderCache.release(sb));
        JSONObject jSONObjectLIZ = abstractC453580Hjl.LIZ();
        DBHelper dBHelper = DBHelper.getInstance(this.a);
        if (jSONObjectLIZ != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        long jInsertForwardEvent = dBHelper.insertForwardEvent(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (jInsertForwardEvent < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("insert forward event failed: ");
            sb2.append(jInsertForwardEvent);
            C21655719iK.LIZIZ(StringBuilderCache.release(sb2), null);
        }
    }
}
