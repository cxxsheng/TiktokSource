package X;

import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.android.bst.api.paramscheck.IParamsCheckLogger;

/* renamed from: X.1F2A, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F2A extends BaseBstModel {
    public final String LIZ;

    @Override // com.bytedance.android.bst.api.BaseBstModel
    public final boolean checkValid(IParamsCheckLogger iParamsCheckLogger) {
        return true;
    }

    @Override // com.bytedance.android.bst.api.BaseBstModel
    public final String getTag() {
        return "default";
    }

    @Override // com.bytedance.android.bst.api.BaseBstModel
    public final BaseBstModel copy() {
        return new C1F2A(this.LIZ);
    }

    public C1F2A(String str) {
        super("ecommerce", str);
        this.LIZ = str;
    }
}
