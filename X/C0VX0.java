package X;

import android.content.pm.PackageInfo;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionAction;
import com.ss.android.ugc.aweme.account.ui.theme.FetchThemeConfigTask;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VX0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VX0 {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-1249466752);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static PopViewCloseType LIZLLL(LoginPageInteractionAction loginPageInteractionAction) {
        Intrinsics.checkNotNullParameter(loginPageInteractionAction, "<this>");
        int i = C799740VIr.LIZ[loginPageInteractionAction.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return PopViewCloseType.CLOSE_BY_X_BTN;
                }
                return PopViewCloseType.CLICK_OUTSIDE_CLOSE;
            }
            return PopViewCloseType.CLOSE_BY_SYSTEM_BACK;
        }
        return PopViewCloseType.CLOSE_BY_X_BTN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b7, code lost:
    
        if ((r2 instanceof com.bytedance.ies.ugc.appcontext.AppMonitor.IHomeActivity) == false) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.content.Context r7) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VX0.LIZ(android.content.Context):boolean");
    }

    public static void LIZJ(long j, InterfaceC800540VLt fetchDataCallback, final Function0 continueWithBlock, Function0 hasThemeDataBlock) {
        Intrinsics.checkNotNullParameter(fetchDataCallback, "fetchDataCallback");
        Intrinsics.checkNotNullParameter(continueWithBlock, "continueWithBlock");
        Intrinsics.checkNotNullParameter(hasThemeDataBlock, "hasThemeDataBlock");
        FetchThemeConfigTask.a.getClass();
        if (!FetchThemeConfigTask.b) {
            ((ArrayList) FetchThemeConfigTask.c).add(fetchDataCallback);
            Task.delay(j).continueWith(new Continuation() { // from class: X.02gW
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    continueWithBlock.invoke();
                    return Unit.INSTANCE;
                }
            });
        } else {
            hasThemeDataBlock.invoke();
        }
    }
}
