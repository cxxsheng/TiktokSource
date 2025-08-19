package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: X.0I9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C466220I9x extends TransmitThread {
    public CallbackRunnable _d_p;
    public int u;
    public final /* synthetic */ C0I92 v;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
            throw null;
        } catch (Throwable th) {
            StackCarrier.restore((IContextGetter) this);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C466220I9x.LIZLLL():void");
    }

    public final void LJFF() throws JSONException {
        int i;
        C0H01 c0h01;
        if (C0I92.LJJ) {
            return;
        }
        C0IA1 c0ia1 = C466420IAr.LIZ().LIZ;
        c0ia1.getClass();
        c0ia1.LIZLLL = System.currentTimeMillis();
        DeviceRegisterManager.getAppTraitCallback();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (C0I92.LJJII <= 0) {
                C0I92.LJJII = jCurrentTimeMillis;
            }
            C0I92 c0i92 = this.v;
            c0i92.LJIIIZ = jCurrentTimeMillis;
            if (!NetworkUtils.isNetworkAvailable(c0i92.LJFF)) {
                C21657319ia.LIZ.LJ(StatsCountKeys.NO_NETWORK_COUNT, 1);
                this.v.LJI();
                return;
            }
            String strLJI = C466210I9w.LJI(this.v.LJFF);
            if (!StringUtils.isEmpty(strLJI)) {
                this.v.LJII.put("user_agent", strLJI);
            }
            if (!StringUtils.isEmpty(this.v.LJIIJJI)) {
                C0I92 c0i922 = this.v;
                c0i922.LJII.put("app_track", c0i922.LJIIJJI);
            }
            JSONObject jSONObject = new JSONObject(new JSONTokener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.v.LJII)));
            jSONObject.put("req_id", DeviceRegisterManager.getRequestId());
            if (this.v.LIZIZ) {
                jSONObject.put(Scene.SCENE_SERVICE, 2);
            }
            jSONObject.put("device_platform", "android");
            C0HI5.LIZ(jSONObject);
            try {
                Bundle bundle = new Bundle();
                Bundle bundle2 = C0I92.LJIJJLI;
                synchronized (bundle2) {
                    bundle.putAll(bundle2);
                }
                if (bundle.size() > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    for (String str : bundle.keySet()) {
                        jSONObject2.put(str, bundle.get(str));
                    }
                    jSONObject.put("custom", jSONObject2);
                }
                if (!TextUtils.isEmpty(null)) {
                    jSONObject.put("app_trait", (Object) null);
                }
                String str2 = C466620IBl.LIZIZ;
                String str3 = C466620IBl.LIZJ;
                if (!this.v.LIZIZ && !DeviceRegisterManager.isNewUserMode(this.v.LJFF)) {
                    DeviceRegisterManager.isTouristMode();
                }
                if (!StringUtils.isEmpty(str2)) {
                    jSONObject.put("app_language", str2);
                }
                if (!StringUtils.isEmpty(str3)) {
                    jSONObject.put("app_region", str3);
                }
                JSONObject jSONObject3 = C0I92.LJJIIJ;
                if (jSONObject3.length() > 0) {
                    jSONObject.put("register_custom", jSONObject3);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dev4.co.reg", "trudevid", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            this.v.LIZ(jSONObject);
            jSONObject.put("sdk_version", "3.7.3-rc.90-douyin");
            jSONObject.put("sdk_flavor", "china");
            if (DeviceRegisterManager.isTouristMode()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("guest_mode", i);
            C466210I9w.LIZIZ(jSONObject);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("magic_tag", "ss_app_log");
            jSONObject4.put("header", jSONObject);
            jSONObject4.put("_gen_time", System.currentTimeMillis());
            C0I92.LJJ = true;
            C0I92.LJJIIZ.set(Boolean.TRUE);
            C0IA1 c0ia12 = C466420IAr.LIZ().LIZ;
            c0ia12.getClass();
            c0ia12.LJFF = System.currentTimeMillis();
            boolean zLJ = LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4), jSONObject);
            if (zLJ) {
                System.currentTimeMillis();
                if (C0I92.LJJII > 0) {
                    C0I92.LJJII = 0L;
                }
                C0I92 c0i923 = this.v;
                C0I8Y c0i8y = c0i923.LJIIZILJ;
                if (c0i8y != null && (c0h01 = c0i923.LJIILJJIL) != null) {
                    c0h01.LIZIZ(c0i8y);
                }
            }
            C0I92.LJIIJ();
            if (!zLJ) {
                String strLIZJ = ((C0I8V) this.v.LJ).LIZJ();
                C0I92 c0i924 = this.v;
                boolean zIsEmpty = StringUtils.isEmpty(strLIZJ);
                c0i924.getClass();
                C0I92.LJFF(false, zIsEmpty);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.reg", "trudevid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C466220I9x(C0I8X c0i8x) {
        super("DeviceRegisterThread");
        this.v = c0i8x;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:(1:19)|35|(3:37|(5:142|39|(6:41|(1:43)|44|(1:46)|47|(1:53))|54|(1:56))|59)(19:60|(1:62)|(2:148|68)|(4:156|72|150|73)|78|(8:80|(2:84|(1:86))|87|282|95|(3:97|(3:146|99|161)(1:160)|102)|158|106)|107|(1:109)|110|(1:114)|115|(1:118)|140|119|(3:121|(1:124)|125)|128|(4:130|(1:132)|(1:134)|135)|136|137)|152|65|(0)|(0)|78|(0)|107|(0)|110|(2:112|114)(0)|115|(1:118)|140|119|(0)|128|(0)|136|137) */
    /* JADX WARN: Can't wrap try/catch for region: R(29:0|2|(1:4)(1:28)|5|(2:9|(2:11|(1:13)(1:27)))|14|(1:16)|(22:(1:19)|35|(3:37|(5:142|39|(6:41|(1:43)|44|(1:46)|47|(1:53))|54|(1:56))|59)(19:60|(1:62)|(2:148|68)|(4:156|72|150|73)|78|(8:80|(2:84|(1:86))|87|282|95|(3:97|(3:146|99|161)(1:160)|102)|158|106)|107|(1:109)|110|(1:114)|115|(1:118)|140|119|(3:121|(1:124)|125)|128|(4:130|(1:132)|(1:134)|135)|136|137)|152|65|(0)|(0)|78|(0)|107|(0)|110|(2:112|114)(0)|115|(1:118)|140|119|(0)|128|(0)|136|137)(19:(0)|(4:35|(0)(0)|152|65)(0)|(0)|(0)|78|(0)|107|(0)|110|(0)(0)|115|(0)|140|119|(0)|128|(0)|136|137)|20|(2:22|(3:138|29|(1:31)))|(0)(0)|(0)|(0)|78|(0)|107|(0)|110|(0)(0)|115|(0)|140|119|(0)|128|(0)|136|137|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x03af, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x03b0, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, "c.s.a.dev4.co.reg", "parseDTraitInfoAndCollect", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01e5, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01e6, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, "c.s.a.dev4.co.reg", "udevi", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x032c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0388 A[Catch: Exception -> 0x03af, TryCatch #1 {Exception -> 0x03af, blocks: (B:119:0x034e, B:121:0x0388, B:124:0x038e, B:125:0x03a9), top: B:140:0x034e }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0216 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(org.json.JSONObject r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1117
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C466220I9x.LJI(org.json.JSONObject):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0134 A[Catch: all -> 0x0163, TryCatch #1 {all -> 0x0163, blocks: (B:3:0x000a, B:5:0x0022, B:7:0x0026, B:9:0x0034, B:11:0x0045, B:37:0x00f5, B:39:0x0134, B:51:0x0158, B:48:0x014c, B:49:0x0153, B:53:0x015a, B:54:0x0162), top: B:60:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(java.lang.String r29, org.json.JSONObject r30) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C466220I9x.LJ(java.lang.String, org.json.JSONObject):boolean");
    }
}
