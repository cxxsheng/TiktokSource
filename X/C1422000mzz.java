package X;

import com.bytedance.android.annie.bridge.ChooseAndUploadResultModel;
import com.bytedance.android.annie.bridge.method.IChooseMediaResultCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422000mzz implements IChooseMediaResultCallback {
    @Override // com.bytedance.android.annie.bridge.method.IChooseMediaResultCallback
    public final void onFailure(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ChooseAndUploadResultModel chooseAndUploadResultModel = new ChooseAndUploadResultModel();
        chooseAndUploadResultModel.LIZ(ChooseAndUploadResultModel.Code.Failed);
        chooseAndUploadResultModel.LIZIZ(msg);
        throw null;
    }

    @Override // com.bytedance.android.annie.bridge.method.IChooseMediaResultCallback
    public final void onSuccess(C1422030n02 c1422030n02, String msg) {
        Intrinsics.checkNotNullParameter(null, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        throw null;
    }
}
