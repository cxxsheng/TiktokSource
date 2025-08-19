package X;

import android.app.Activity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogStyle;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.update.UpdateGrayApkPreDownloadHelper;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.UpdateTokenCertHelper;
import java.io.File;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12FD, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C12FD implements IDynamicPopViewHandler {
    public static boolean LIZ;

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final Map<String, String> LLIIZ() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final Map<String, String> getExtraMobParams() {
        UpdateManager.LIZ.getClass();
        return MapsKt__MapsJVMKt.mapOf(new Pair("target_version", String.valueOf(UpdateManager.LJFF)));
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILLJJLI(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILL(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
        LIZ = false;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILLL(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
        LIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final boolean LLILIL(C2243481Ckh param) {
        int i;
        Intrinsics.checkNotNullParameter(param, "param");
        boolean z = UpdateGrayApkPreDownloadHelper.LIZ;
        UpdateManager.LIZ.getClass();
        if (UpdateManager.LJIIL() != null && (i = UpdateManager.LJI) != 0 && i != 3) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gray apk don't ready, cannot show ");
        sb.append(getBusinessId());
        UpdateLogKt.LIZLLL(StringBuilderCache.release(sb));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILII(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
        UpdateManager.LIZ.getClass();
        File fileLJIIL = UpdateManager.LJIIL();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (fileLJIIL != null && currentActivity != null) {
            UpdateTokenCertHelper updateTokenCertHelper = UpdateTokenCertHelper.LIZ;
            int i = UpdateManager.LJFF;
            updateTokenCertHelper.getClass();
            UpdateTokenCertHelper.LIZIZ(currentActivity, fileLJIIL, i, true);
            return;
        }
        IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络请求失败，暂时无法安装", null, null, 0, false, null, false, 252, null);
        if (iDuxToastOperationMakeShowSystemToast$default != null) {
            iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gray dialog positive click error, readyFile ");
        sb.append(fileLJIIL);
        sb.append(" context ");
        sb.append(currentActivity);
        UpdateLogKt.LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final boolean LLIL(DynamicPopViewDialogStyle dynamicPopViewDialogStyle, C2243481Ckh c2243481Ckh) {
        C1279580jIH.LIZ(this, dynamicPopViewDialogStyle, c2243481Ckh);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILLIZIL(C2243481Ckh param, PopViewCloseType closeType) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
    }
}
