package X;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21198317qk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(View view) {
        Context contextLJI;
        if (view == null || (contextLJI = C1621630sBy.LJI()) == null) {
            return;
        }
        Toast toast = new Toast(contextLJI);
        toast.setGravity(17, 0, 0);
        toast.setView(view);
        toast.setDuration(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
    }

    public static void LIZLLL(String str) {
        Toast toastMakeText;
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null && str != null && str.length() != 0 && (toastMakeText = Toast.makeText(contextLJI, str, 0)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
        }
    }

    public static void LIZ(int i, int i2) {
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI == null) {
            return;
        }
        String string = contextLJI.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZIZ(string, i2);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    public static void LIZIZ(final String str, final int i) {
        if (str != null && str.length() != 0) {
            if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                C783570Uhk.LIZ(new Function0() { // from class: X.17ql
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        C21198317qk.LIZIZ(str, i);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            Context contextLJI = C1621630sBy.LJI();
            if (contextLJI == null) {
                return;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                ((InterfaceC1423150n1q) C658270Pl8.LIZ(InterfaceC1423150n1q.class)).centerToast(contextLJI, str, i);
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    }
}
