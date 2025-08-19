package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.JvmStatic;

@ABKey("feed_double_ball_refresh_new_animation_style")
/* renamed from: X.039y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8403039y {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "feed_double_ball_refresh_new_animation_style", 31744, 0);

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ != 0 && LIZ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZ() {
        if (!ComplianceServiceProvider.businessService().isGuestMode() && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !PadCommonServiceImpl.LIZJ().isPad()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.TRUE;
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }
        return false;
    }
}
