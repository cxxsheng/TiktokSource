package Y;

import X.C1338580kpR;
import X.C1346850l2m;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService;
import com.ss.android.ugc.aweme.detail.api.DetailApi;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.ImService_extension;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes22.dex */
public class ACallableS12S1000000_28 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS12S1000000_28 aCallableS12S1000000_28) {
        return DetailApi.LJFF(aCallableS12S1000000_28.s0);
    }

    public static final Object call$2(ACallableS12S1000000_28 aCallableS12S1000000_28) {
        return DetailApi.LJFF(aCallableS12S1000000_28.s0);
    }

    public static final Object call$3(ACallableS12S1000000_28 aCallableS12S1000000_28) {
        return C1338580kpR.LJFF().getStickerDetail(aCallableS12S1000000_28.s0, 1).get();
    }

    public static final Object call$5(ACallableS12S1000000_28 aCallableS12S1000000_28) {
        return DetailFeedServiceImpl.LIZ().queryAweme(aCallableS12S1000000_28.s0, "");
    }

    public static final Object call$0(ACallableS12S1000000_28 aCallableS12S1000000_28) {
        try {
            return ImService_extension.getAllFriends(IMProxy.get(), new OfgAppIdToken(ClientKey.MicroGame, aCallableS12S1000000_28.s0));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.sha.sha174", "lam2imfoluse7", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getIMFollowUsers:ImService#showShareDialog occurred ofg exception! err=");
            sb.append(e);
            BdpLogger.e("ShareMicroGameFragment", StringBuilderCache.release(sb));
            return new ArrayList();
        }
    }

    public static final Object call$4(ACallableS12S1000000_28 aCallableS12S1000000_28) {
        try {
            return C1346850l2m.a.apply(IChallengeDetailService.CC.getInstance().LJIILL(aCallableS12S1000000_28.s0).getChallenge());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.par3.pub2", "lambda$fetchChallenge$16", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return null;
        }
    }

    public ACallableS12S1000000_28(String str, int i) {
        this.$t = i;
        switch (i) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
                this.s0 = str;
                break;
            case 1:
            default:
                this.s0 = str;
                break;
        }
    }
}
