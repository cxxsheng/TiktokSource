package X;

import com.bytedance.android.annie.bridge.ChooseMediaResultModel;
import com.bytedance.android.annie.bridge.method.IChooseMediaResultCallback;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n06, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422070n06 implements IChooseMediaResultCallback {
    @Override // com.bytedance.android.annie.bridge.method.IChooseMediaResultCallback
    public final void onFailure(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ChooseMediaResultModel chooseMediaResultModel = new ChooseMediaResultModel();
        chooseMediaResultModel.LIZ(ChooseMediaResultModel.Code.Failed);
        chooseMediaResultModel.LIZIZ(msg);
        throw null;
    }

    @Override // com.bytedance.android.annie.bridge.method.IChooseMediaResultCallback
    public final void onSuccess(C1422030n02 c1422030n02, String msg) {
        Intrinsics.checkNotNullParameter(null, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        new ArrayList();
        throw null;
    }
}
