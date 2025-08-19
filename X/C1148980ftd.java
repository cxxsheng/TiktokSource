package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster_api.DefaultAdCommentServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService;
import com.ss.android.ugc.aweme.utils.PolarisToastUtils;
import java.util.Arrays;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ftd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148980ftd {
    public static String LIZ;

    public static Activity LIZJ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Activity");
            return (Activity) applicationContext;
        }
        return currentActivity;
    }

    public static InterfaceC1148990fte LIZ(int i, String str) {
        InterfaceC1148990fte interfaceC1148990fte = (InterfaceC1148990fte) XBridgeKTXKt.createXModel(InterfaceC1148990fte.class);
        interfaceC1148990fte.setErrorCode(Integer.valueOf(i));
        interfaceC1148990fte.setErrorMsg(str);
        return interfaceC1148990fte;
    }

    public static C19761912Dm LIZIZ(Integer num, String str, String str2) {
        return new C19761912Dm(false, CollectionsKt__CollectionsKt.mutableListOf(new C964130b5U(CollectionsKt__CollectionsJVMKt.listOf(num), CollectionsKt__CollectionsJVMKt.listOf(str))), true, null, null, null, null, null, str2, null, null, null, null, null, null, null, null, null);
    }

    public static void LIZLLL(Context context, String str, int i, boolean z, String str2, boolean z2, Boolean bool) {
        IRewardedAdCommentService iRewardedAdCommentServiceLJII;
        if (z && str2 != null && str2.length() > 0 && (iRewardedAdCommentServiceLJII = DefaultAdCommentServiceImpl.LJII()) != null) {
            Intrinsics.areEqual(bool, Boolean.TRUE);
            iRewardedAdCommentServiceLJII.LIZ();
            iRewardedAdCommentServiceLJII.LIZIZ();
            iRewardedAdCommentServiceLJII.LIZJ();
        }
        if (!z2) {
            String string = context.getString(R.string.__res_0x7f113650);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str3 = String.format(string, Arrays.copyOf(new Object[]{str, Integer.valueOf(i)}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            PolarisToastUtils.LIZJ(1, context, str3);
        }
    }
}
