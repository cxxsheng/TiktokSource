package X;

import com.bytedance.android.annie.bridge.method.LoadingMethods$HideLoadingMethod;
import com.bytedance.android.annie.bridge.method.abs.ShowLoadingResultModel;

/* renamed from: X.0n0y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422610n0y {
    public final /* synthetic */ LoadingMethods$HideLoadingMethod LIZ;

    public final void LIZ() {
        ShowLoadingResultModel showLoadingResultModel = new ShowLoadingResultModel();
        showLoadingResultModel.LIZ(ShowLoadingResultModel.Code.Success);
        showLoadingResultModel.LIZIZ("SUCCESS");
        this.LIZ.finishWithResult(showLoadingResultModel);
    }

    public C1422610n0y(LoadingMethods$HideLoadingMethod loadingMethods$HideLoadingMethod) {
        this.LIZ = loadingMethods$HideLoadingMethod;
    }
}
