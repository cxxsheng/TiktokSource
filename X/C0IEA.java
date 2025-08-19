package X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IEA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IEA implements InterfaceC21654019i3, Runnable {
    public CallbackRunnable _d_p;
    public String a;
    public volatile boolean b;
    public List<String> d;
    public volatile long c = 200;
    public final BlockingQueue<C0IEB> e = new LinkedBlockingQueue();

    @Override // X.InterfaceC21654019i3
    public final boolean isEnable() {
        return this.b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<String> list;
        while (!Thread.interrupted() && this.b) {
            try {
                JSONObject headerCopy = AppLog.getHeaderCopy();
                if (headerCopy != null && !headerCopy.isNull("device_id") && !TextUtils.isEmpty(this.a)) {
                    C0IEB c0ieb = (C0IEB) ((LinkedBlockingQueue) this.e).take();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(c0ieb);
                    ((LinkedBlockingQueue) this.e).drainTo(arrayList);
                    HashMap map = new HashMap();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C0IEB c0ieb2 = (C0IEB) it.next();
                        if (c0ieb2 != null) {
                            JSONArray jSONArray = c0ieb2.LIZIZ;
                            if (jSONArray != null && jSONArray.length() > 0) {
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    try {
                                        try {
                                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                            if (jSONObjectOptJSONObject != null) {
                                                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                                while (itKeys.hasNext()) {
                                                    String next = itKeys.next();
                                                    if (!TextUtils.isEmpty(next) && (((list = this.d) != null && ((CopyOnWriteArrayList) list).contains(next)) || next.contains("url"))) {
                                                        String strOptString = jSONObjectOptJSONObject.optString(next);
                                                        if (!TextUtils.isEmpty(strOptString) && strOptString.contains("?")) {
                                                            try {
                                                                jSONObjectOptJSONObject.put(next, Uri.encode(strOptString));
                                                            } catch (JSONException e) {
                                                                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.EventVerifyWrapper", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.EventVerifyWrapper", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                    } catch (ConcurrentModificationException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.EventVerifyWrapper", "ru", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                                    }
                                }
                            }
                            String str = c0ieb2.LIZ;
                            JSONArray jSONArray2 = (JSONArray) map.get(str);
                            if (jSONArray != null && jSONArray.length() > 0) {
                                if (jSONArray2 != null && jSONArray2.length() > 0) {
                                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                        jSONArray2.put(jSONArray.optJSONObject(i2));
                                    }
                                    jSONArray = jSONArray2;
                                }
                                map.put(str, jSONArray);
                            } else {
                                jSONArray = jSONArray2;
                                map.put(str, jSONArray);
                            }
                        }
                    }
                    try {
                        String strAddCommonParams = NetUtil.addCommonParams(Uri.parse(this.a).buildUpon().toString(), true);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("header", AppLog.getHeaderCopy());
                        jSONObject.put("local_time", System.currentTimeMillis() / 1000);
                        jSONObject.put("magic_tag", "ss_app_log");
                        jSONObject.put("time_sync", AppLog.getInstance(null).getTimeSync());
                        for (Map.Entry entry : map.entrySet()) {
                            if (entry != null) {
                                jSONObject.put((String) entry.getKey(), entry.getValue());
                            }
                        }
                        byte[] bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8");
                        Map<String, String> logHttpHeader = AppLog.getLogHttpHeader();
                        if (AppLog.getLogEncryptSwitch()) {
                            NetUtil.sendEncryptLog(AppLog.getLogCompressor(), strAddCommonParams, bytes, null, false, null, logHttpHeader, null, false, false);
                        } else {
                            NetUtil.doPost(strAddCommonParams, bytes, false, "application/octet-stream;tt-data=b", false, logHttpHeader, false, false);
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.com.app1.EventVerifyWrapper", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (this.c > 0) {
                        try {
                            Thread.sleep(this.c);
                        } catch (InterruptedException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.com.app1.EventVerifyWrapper", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                        }
                    }
                } else {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.com.app1.EventVerifyWrapper", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                    }
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.com.app1.EventVerifyWrapper", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
    }

    @Override // X.InterfaceC21654019i3
    public final void LIZIZ(List<String> list) {
        this.d = new CopyOnWriteArrayList(list);
    }

    @Override // X.InterfaceC21654019i3
    public final void LJFF(long j) {
        if (j >= 0) {
            this.c = j;
        }
    }

    @Override // X.InterfaceC21654019i3
    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/service/2/app_log_test/");
        this.a = StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC21654019i3
    public final void LIZLLL(String str, JSONArray jSONArray) {
        if (this.b && !TextUtils.isEmpty(str) && jSONArray != null && jSONArray.length() > 0) {
            this.e.add(new C0IEB(str, jSONArray));
        }
    }

    @Override // X.InterfaceC21654019i3
    public final void LJ(boolean z, Context context) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        if (this.b) {
            new ThreadPlus(this, "EventVerifyWrapper", true).start();
        }
    }

    @Override // X.InterfaceC21654019i3
    public final void LIZ(String str, final Context context) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("report_interval");
                if (!TextUtils.isEmpty(queryParameter)) {
                    try {
                        LJFF(Long.parseLong(queryParameter));
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.com.app1.EventVerifyWrapper", "loginEtWithScheme", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    }
                }
                Uri.Builder builderBuildUpon = Uri.parse(uri.getQueryParameter("callback_url")).buildUpon();
                builderBuildUpon.appendQueryParameter(Constants.APP_ID, String.valueOf(AppLog.getAppId()));
                builderBuildUpon.appendQueryParameter("device_id", AppLog.getServerDeviceId());
                builderBuildUpon.appendQueryParameter("device_model", Build.MODEL);
                final String string = builderBuildUpon.build().toString();
                new ThreadPlus(new Runnable() { // from class: X.0HN4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = null;
                        try {
                            str2 = NetworkClient.getDefault().get(string, null, null);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.EventVerifyWrapper$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            try {
                                if (new JSONObject(str2).optInt("status") == 200) {
                                    this.c.LJ(true, context);
                                }
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.com.app1.EventVerifyWrapper$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                    }
                }, "EventVerifyWrapper", true).start();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.EventVerifyWrapper", "loginEtWithScheme", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
