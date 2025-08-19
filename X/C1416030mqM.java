package X;

import android.app.Activity;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.verify.monitor.RealNameFullMonitor;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final /* synthetic */ class C1416030mqM implements InterfaceC1416200mqd {
    public final /* synthetic */ Activity LIZ;
    public final /* synthetic */ CertificationSubmit LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ Bundle LIZLLL;
    public final /* synthetic */ InterfaceC1408120mdb LJ;
    public final /* synthetic */ boolean LJFF;

    public /* synthetic */ C1416030mqM(Activity activity, Bundle bundle, CertificationSubmit certificationSubmit, InterfaceC1408120mdb interfaceC1408120mdb, String str, boolean z) {
        this.LIZ = activity;
        this.LIZIZ = certificationSubmit;
        this.LIZJ = str;
        this.LIZLLL = bundle;
        this.LJ = interfaceC1408120mdb;
        this.LJFF = z;
    }

    public final void LIZ(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        Activity activity = this.LIZ;
        CertificationSubmit certificationSubmit = this.LIZIZ;
        String str = this.LIZJ;
        Bundle bundle = this.LIZLLL;
        InterfaceC1408120mdb interfaceC1408120mdb = this.LJ;
        boolean z3 = this.LJFF;
        HashMap map = new HashMap();
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("code", jSONObject.optInt("code", -1));
                jSONObject2.put(MiPushCommandMessage.KEY_REASON, jSONObject.optString(MiPushCommandMessage.KEY_REASON, ""));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ver.ut.ide1", "lam8ali1yunver7", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            map.put("sdk", jSONObject2);
        }
        IdentityVerifyUtil.LIZ(activity, certificationSubmit, str, bundle, false, 3, map, interfaceC1408120mdb, z3);
        try {
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aliyun_verify result ");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            String strRelease = StringBuilderCache.release(sb);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LJIIJ("VerifyUtils", strRelease);
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "code");
            String string = JSONObjectProtectorUtils.getString(jSONObject, MiPushCommandMessage.KEY_REASON);
            int i2 = certificationSubmit.certType;
            if (i == 1000) {
                z = true;
            } else {
                z = false;
            }
            IdentityVerifyUtil.LJIIIZ(str, bundle, 3, String.valueOf(i2), z, i, string);
            if (i == 1000) {
                z2 = true;
            } else {
                z2 = false;
            }
            RealNameFullMonitor.LIZIZ(str, z2, false, i, string, 3, certificationSubmit);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.ver.ut.ide1", "lam8ali1yunver7", "java/lang/Exception", ProfileManager.VERSION);
            LiveTraceLogger liveTraceLoggerInst2 = LiveTraceLogger.inst();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aliyun_verify ex:  ");
            sb2.append(e2);
            String strRelease2 = StringBuilderCache.release(sb2);
            liveTraceLoggerInst2.getClass();
            AbstractC212611182c.LIZLLL("VerifyUtils", strRelease2);
        }
    }
}
