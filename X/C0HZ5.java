package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.message.util.ToolUtils;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HZ5, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0HZ5 {
    public static final Set<Integer> LIZIZ = new CopyOnWriteArraySet();
    public final Map<Integer, C0HBJ<C0HZX>> LIZ = new HashMap();

    public final JSONArray LIZ() {
        JSONArray jSONArray = new JSONArray();
        try {
            for (Integer num : ((HashMap) this.LIZ).keySet()) {
                if (LJIIIIZZ(num.intValue())) {
                    jSONArray.put(num);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.thi2.BaseChannelHelper", "buildApplogHeader", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("BaseChannelHelper", "buildApplogHeader:  ", th);
            StringBuilder sb = new StringBuilder();
            try {
                Iterator it = ((HashMap) this.LIZ).keySet().iterator();
                while (it.hasNext()) {
                    sb.append(String.format(" %s ", it.next()));
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.pus.thi2.BaseChannelHelper", "buildApplogHeader", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error when convert mPushChannelMap to str:");
                sb2.append(th2.getLocalizedMessage());
                sb = new StringBuilder(StringBuilderCache.release(sb2));
            }
            C441590HDe.LIZ(th, String.format("error when buildApplogHeader,mPushChannelMap.keySet() is %s", sb));
        }
        return jSONArray;
    }

    public C0HZ5() {
        if (((HashMap) this.LIZ).size() == 0) {
            if (((HashMap) this.LIZ).size() == 0) {
                Map<Integer, C0HBJ<C0HZX>> map = this.LIZ;
                final Application application = C0HAY.LIZ;
                ((HashMap) map).put(15, new C0HZ9(15, "com.bytedance.push.frontier.FrontierPushAdapter", "frontierPush", new C447290HZc(application) { // from class: X.0HZY
                    public final Context LIZ;

                    {
                        this.LIZ = application;
                    }

                    @Override // X.C447290HZc
                    public final boolean LIZ(C0HZS c0hzs, int i) {
                        if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i)) {
                            return true;
                        }
                        return false;
                    }
                }));
                Map<Integer, C0HBJ<C0HZX>> map2 = this.LIZ;
                final Application application2 = C0HAY.LIZ;
                ((HashMap) map2).put(21, new C0HZ9(21, "com.bytedance.push.sync.SyncPushAdapter", SyncSampleEntry.TYPE, new C447290HZc(application2) { // from class: X.0HZY
                    public final Context LIZ;

                    {
                        this.LIZ = application2;
                    }

                    @Override // X.C447290HZc
                    public final boolean LIZ(C0HZS c0hzs, int i) {
                        if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i)) {
                            return true;
                        }
                        return false;
                    }
                }));
            }
            final Application application3 = C0HAY.LIZ;
            ((HashMap) this.LIZ).put(1, new C0HZ9(1, "com.xm.MiPushAdapter", "xm/MiPush", new C447290HZc(application3) { // from class: X.0HZN
                public final Context LIZ;

                {
                    this.LIZ = application3;
                }

                @Override // X.C447290HZc
                public final boolean LIZ(C0HZS c0hzs, int i) {
                    if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i) && C0HZ3.LJIJJ().LIZIZ(i) != null) {
                        return true;
                    }
                    return false;
                }
            }));
            ((HashMap) this.LIZ).put(6, new C0HZ9(6, "com.um.UmPushAdapter", "um", new C447290HZc(application3) { // from class: X.0HZY
                public final Context LIZ;

                {
                    this.LIZ = application3;
                }

                @Override // X.C447290HZc
                public final boolean LIZ(C0HZS c0hzs, int i) {
                    if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i)) {
                        return true;
                    }
                    return false;
                }
            }));
            ((HashMap) this.LIZ).put(7, new C0HZ9(7, "com.hw.HWPushAdapter", "hw", new C447290HZc(application3) { // from class: X.0HZY
                public final Context LIZ;

                {
                    this.LIZ = application3;
                }

                @Override // X.C447290HZc
                public final boolean LIZ(C0HZS c0hzs, int i) {
                    if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i)) {
                        return true;
                    }
                    return false;
                }
            }));
            ((HashMap) this.LIZ).put(8, new C0HZ9(8, "com.mz.MzPushAdapter", "mz", new C447290HZc(application3) { // from class: X.0HZN
                public final Context LIZ;

                {
                    this.LIZ = application3;
                }

                @Override // X.C447290HZc
                public final boolean LIZ(C0HZS c0hzs, int i) {
                    if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i) && C0HZ3.LJIJJ().LIZIZ(i) != null) {
                        return true;
                    }
                    return false;
                }
            }));
            ((HashMap) this.LIZ).put(10, new C0HZ9(10, "com.coloros.OpPushAdapter", "op", new C447290HZc(application3) { // from class: X.0HZN
                public final Context LIZ;

                {
                    this.LIZ = application3;
                }

                @Override // X.C447290HZc
                public final boolean LIZ(C0HZS c0hzs, int i) {
                    if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i) && C0HZ3.LJIJJ().LIZIZ(i) != null) {
                        return true;
                    }
                    return false;
                }
            }));
            ((HashMap) this.LIZ).put(11, new C0HZ9(11, "com.vv.VvPushAdapter", "vv", new C447290HZc(application3) { // from class: X.0HZY
                public final Context LIZ;

                {
                    this.LIZ = application3;
                }

                @Override // X.C447290HZc
                public final boolean LIZ(C0HZS c0hzs, int i) {
                    if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i)) {
                        return true;
                    }
                    return false;
                }
            }));
            ((HashMap) this.LIZ).put(16, new C0HZ9(16, "com.smt.SmtPushAdapter", "SmtPush", new C447290HZc(application3) { // from class: X.0HZY
                public final Context LIZ;

                {
                    this.LIZ = application3;
                }

                @Override // X.C447290HZc
                public final boolean LIZ(C0HZS c0hzs, int i) {
                    if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i)) {
                        return true;
                    }
                    return false;
                }
            }));
            ((HashMap) this.LIZ).put(5, new C0HZ9(5, "com.fcm.FcmPushAdapter", "fcm", new C447290HZc(application3) { // from class: X.0HZY
                public final Context LIZ;

                {
                    this.LIZ = application3;
                }

                @Override // X.C447290HZc
                public final boolean LIZ(C0HZS c0hzs, int i) {
                    if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i)) {
                        return true;
                    }
                    return false;
                }
            }));
            Map<Integer, C0HBJ<C0HZX>> map3 = this.LIZ;
            final Application application4 = C0HAY.LIZ;
            ((HashMap) map3).put(14, new C0HZ9(14, "com.adm.push.AdmPushAdapter", "amazon", new C447290HZc(application4) { // from class: X.0HZY
                public final Context LIZ;

                {
                    this.LIZ = application4;
                }

                @Override // X.C447290HZc
                public final boolean LIZ(C0HZS c0hzs, int i) {
                    if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i)) {
                        return true;
                    }
                    return false;
                }
            }));
            ((HashMap) this.LIZ).put(22, new C0HZ9(22, "com.honor.HonorPushAdapter", "honorPush", new C447290HZc(application3) { // from class: X.0HZY
                public final Context LIZ;

                {
                    this.LIZ = application3;
                }

                @Override // X.C447290HZc
                public final boolean LIZ(C0HZS c0hzs, int i) {
                    if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i)) {
                        return true;
                    }
                    return false;
                }
            }));
            ((HashMap) this.LIZ).put(23, new C0HZ9(23, "com.um.mini.UmPushAdapter", "um_mini", new C447290HZc(application3) { // from class: X.0HZY
                public final Context LIZ;

                {
                    this.LIZ = application3;
                }

                @Override // X.C447290HZc
                public final boolean LIZ(C0HZS c0hzs, int i) {
                    if (c0hzs != null && c0hzs.isPushAvailable(this.LIZ, i)) {
                        return true;
                    }
                    return false;
                }
            }));
        }
    }

    public final C0HZS LIZIZ(int i) {
        C0HZX c0hzxLIZJ = LIZJ(Integer.valueOf(i));
        if (c0hzxLIZJ == null) {
            return null;
        }
        return c0hzxLIZJ.LIZIZ();
    }

    public final String LJFF(int i) throws JSONException {
        C0HZX c0hzxLIZJ = LIZJ(Integer.valueOf(i));
        if (c0hzxLIZJ != null) {
            return c0hzxLIZJ.LIZ();
        }
        return "unknown";
    }

    public final C0HZX LIZJ(Integer num) throws JSONException {
        Map<Integer, C0HBJ<C0HZX>> map;
        if (num != null && (map = this.LIZ) != null) {
            C0HBJ c0hbj = (C0HBJ) ((HashMap) map).get(num);
            if (c0hbj != null) {
                return (C0HZX) c0hbj.get(new Object[0]);
            }
            LIZLLL(num, this.LIZ);
            return null;
        }
        LIZLLL(num, this.LIZ);
        return null;
    }

    public static boolean LJIIIZ(int i) {
        if (C0HZA.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initAllowPushSet: mAllowPushSet = ");
            sb.append(LIZIZ);
            C0HZA.LIZIZ("BaseChannelHelper", StringBuilderCache.release(sb));
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) LIZIZ;
        if (copyOnWriteArraySet.isEmpty()) {
            C0HZB.LIZIZ().getClass();
            LJI(C0HZB.LIZJ().LLLLJ(), false);
        }
        return copyOnWriteArraySet.contains(Integer.valueOf(i));
    }

    public final int LJ(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getChannelId is called:");
        sb.append(str);
        C0HZA.LIZIZ("bdpush", StringBuilderCache.release(sb));
        if (this.LIZ == null || TextUtils.isEmpty(str)) {
            return -1;
        }
        for (Integer num : ((HashMap) this.LIZ).keySet()) {
            C0HZX c0hzxLIZJ = LIZJ(num);
            if (c0hzxLIZJ != null && str.equals(c0hzxLIZJ.LIZJ())) {
                return num.intValue();
            }
        }
        return -1;
    }

    public final boolean LJII(String str) {
        try {
            if (!TextUtils.isEmpty(str) && !"[]".equals(str)) {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() > 0) {
                    if (jSONArray.optInt(0) == -9307) {
                        return true;
                    }
                    String string = LIZ().toString();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        if (string.contains(jSONArray.optInt(i) + "")) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.thi2.BaseChannelHelper", "hasSupportChannel", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public final boolean LJIIIIZZ(int i) throws JSONException {
        C0HZX c0hzxLIZJ = LIZJ(Integer.valueOf(i));
        if (c0hzxLIZJ == null) {
            return false;
        }
        if (i != 7 && i != 10 && i != 11 && (i != 1 ? i != 22 : !ToolUtils.LJJIIJ())) {
            C0HZ1 c0hz1 = (C0HZ1) C0HZ3.LJIJJLI.LJIIJ();
            c0hz1.LJJ();
            if (c0hz1.g == null) {
                c0hz1.LJJI();
            }
            if (((ArrayList) c0hz1.g.c).contains(Integer.valueOf(i))) {
                return false;
            }
        }
        return c0hzxLIZJ.isSupport();
    }

    public static void LIZLLL(Integer num, Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (num == null) {
                jSONObject.put("channelId", "null");
            } else {
                jSONObject.put("channelId", num);
            }
            if (map == null) {
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "pushChannelMap is null");
            } else {
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, ((HashMap) map).keySet());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.thi2.BaseChannelHelper", "getChannelFailedEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ((C0HRI) C0HKM.LIZ(C0HRI.class)).monitorEvent("get_channel_failed", jSONObject, null, null);
    }

    public static void LJI(String str, boolean z) {
        if (z) {
            C0HZB.LIZIZ().getClass();
            C0HZB.LIZJ().LLJJJIL(str);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C0HZA.LIZ("support:" + str);
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (C0HZA.LIZ) {
                C0HZA.LIZIZ("BaseChannelHelper", "handlerApplogConfig: jsonArray = " + jSONArray);
            }
            ((CopyOnWriteArraySet) LIZIZ).clear();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                int iOptInt = jSONArray.optInt(i);
                if (iOptInt > 0) {
                    ((CopyOnWriteArraySet) LIZIZ).add(Integer.valueOf(iOptInt));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.thi2.BaseChannelHelper", "handlerApplogConfig", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
