package X;

import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q39, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q39 implements C0C3W {
    public final /* synthetic */ C0Q34 LIZ;

    public C0Q39(C0Q34 c0q34) {
        this.LIZ = c0q34;
    }

    @Override // X.C0C3W
    public final void LIZ(UpdateLinkmicStatusResultModel.Code errCode, String errMsg, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        UpdateLinkmicStatusResultModel updateLinkmicStatusResultModel = new UpdateLinkmicStatusResultModel();
        updateLinkmicStatusResultModel.setCode(errCode);
        updateLinkmicStatusResultModel.setMsg(errMsg);
        updateLinkmicStatusResultModel.setData(jsonObject);
        this.LIZ.finishWithResult(updateLinkmicStatusResultModel);
    }
}
