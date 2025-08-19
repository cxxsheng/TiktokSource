package Y;

import X.C102S;
import X.C1785670wSY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.luna.biz.entitlement.bean.SubsInfo;
import com.ss.android.ugc.aweme.miniluna.idl.user.GetMySubscriptionsResponse;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresherV1;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ACallableS20S1100000_35 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS20S1100000_35 aCallableS20S1100000_35) {
        String str = ((MomentCamera) aCallableS20S1100000_35.l1).LJJII;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMP4FilePath");
            str = null;
        }
        FileUtils.LJFF(str, aCallableS20S1100000_35.s0);
        String str3 = ((MomentCamera) aCallableS20S1100000_35.l1).LJJII;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMP4FilePath");
        } else {
            str2 = str3;
        }
        return Boolean.valueOf(FileUtils.LJIJI(str2));
    }

    public static final Object call$0(ACallableS20S1100000_35 aCallableS20S1100000_35) {
        GetMySubscriptionsResponse getMySubscriptionsResponseCreateFailure;
        GetMySubscriptionsResponse value;
        SubsInfo subsInfoLJJLIIIJLLLLLLLZ;
        boolean z;
        String str;
        String str2 = aCallableS20S1100000_35.s0;
        VipRefresherV1 vipRefresherV1 = (VipRefresherV1) aCallableS20S1100000_35.l1;
        try {
            C1785670wSY response = VipRefresher.g.getValue().LIZLLL().getResponse(str2);
            getMySubscriptionsResponseCreateFailure = null;
            if (response != null && (str = response.LIZIZ) != null) {
                Lazy lazy = JSONUtil.LIZ;
                value = (GetMySubscriptionsResponse) JSONUtil.LIZ(str, GetMySubscriptionsResponse.class);
            } else {
                value = null;
            }
            if (value != null && (subsInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) != null) {
                vipRefresherV1.getClass();
                if (subsInfoLJJLIIIJLLLLLLLZ.isVip() && subsInfoLJJLIIIJLLLLLLLZ.getExpireDate() <= C102S.LIZIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    value = VipRefresherV1.l.getValue();
                }
                getMySubscriptionsResponseCreateFailure = value;
            }
            if (getMySubscriptionsResponseCreateFailure == null) {
                getMySubscriptionsResponseCreateFailure = VipRefresherV1.l.getValue();
            }
            Result.m1866constructorimpl(getMySubscriptionsResponseCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.uti.VipRefresherV1$getLocalVipStatusAsync$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            getMySubscriptionsResponseCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(getMySubscriptionsResponseCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(getMySubscriptionsResponseCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            return VipRefresherV1.l.getValue();
        }
        return getMySubscriptionsResponseCreateFailure;
    }

    public ACallableS20S1100000_35(Object obj, String str, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }
}
