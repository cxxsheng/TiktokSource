package X;

import com.bytedance.android.annie.bridge.method.LoadingMethods$ShowLoadingMethod;
import com.bytedance.android.annie.bridge.method.abs.ShowLoadingResultModel;

/* renamed from: X.0n0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422620n0z {
    public final /* synthetic */ LoadingMethods$ShowLoadingMethod LIZ;

    public final void LIZ() {
        ShowLoadingResultModel showLoadingResultModel = new ShowLoadingResultModel();
        showLoadingResultModel.LIZ(ShowLoadingResultModel.Code.Success);
        showLoadingResultModel.LIZIZ("SUCCESS");
        this.LIZ.finishWithResult(showLoadingResultModel);
    }

    public C1422620n0z(LoadingMethods$ShowLoadingMethod loadingMethods$ShowLoadingMethod) {
        this.LIZ = loadingMethods$ShowLoadingMethod;
    }
}
