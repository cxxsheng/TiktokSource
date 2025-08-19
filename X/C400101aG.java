package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.global.config.settings.pojo.VCDV1ConfigStruct;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* renamed from: X.01aG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C400101aG {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C400101aG();
    }

    @JvmStatic
    public static final VCDV1ConfigStruct LIZ() {
        try {
            return C01Z8.LIZIZ.LIZ.getVcdV1ConfigInfo();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.vc.vcd1", "gv1con", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final boolean LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Unit.INSTANCE;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            return false;
        }
        callScope.getCallResult();
        try {
            return SettingsManager.getInstance().getBooleanValue("vcd_v2_enable", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.vc.vcd5", "isena2", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "aweme-account-throwable");
            return C400201aH.LIZ;
        }
    }
}
