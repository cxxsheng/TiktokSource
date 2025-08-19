package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.bullet.SearchDisableTranscodingBlankViewAB;
import com.ss.android.ugc.aweme.bullet.SearchTranscodingConfirmAB;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bkz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218181Bkz {
    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ() {
        T t2;
        CallScope callScope = new CallScope();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (C1532150pre.LJII()) {
                t2 = SynthesisTranscodeViewModel.q;
            } else {
                t2 = SynthesisTranscodeViewModel.p;
            }
            callResult.value = t2;
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZIZ() {
        T t2;
        CallScope callScope = new CallScope();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (C1532150pre.LJII()) {
                t2 = SynthesisTranscodeViewModel.o;
            } else {
                t2 = SynthesisTranscodeViewModel.n;
            }
            callResult.value = t2;
        }
        return (String) callScope.getCallResult().value;
    }

    public static boolean LIZJ(String str, boolean z) {
        if (z) {
            String[] strArr = C703802i9.LIZ;
            if (str == null) {
                str = "";
            }
            if (C703802i9.LIZ(str)) {
                return false;
            }
        }
        if (!SearchDisableTranscodingBlankViewAB.LIZ()) {
            return true;
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        String curUserId = iAccountUserServiceUserService.getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (!C2218311BlC.LIZIZ(curUserId)) {
            Intrinsics.checkNotNull(iAccountUserServiceUserService);
            if (!C2218311BlC.LJFF(iAccountUserServiceUserService, false) || ((Boolean) SearchTranscodingConfirmAB.LIZ.getValue()).booleanValue()) {
                return false;
            }
            return true;
        }
        return false;
    }
}
