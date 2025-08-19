package X;

import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17UM, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17UM<T> {
    public final C17P3<T> LIZ;

    public C17UM(C17P3<T> keyImpl) {
        Intrinsics.checkNotNullParameter(keyImpl, "keyImpl");
        this.LIZ = keyImpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FlexModelBase LIZ(FlexModel flexModel) {
        Intrinsics.checkNotNullParameter(flexModel, "<this>");
        if (flexModel instanceof FlexModelBase) {
            return (FlexModelBase) flexModel;
        }
        if (flexModel instanceof ModelExtensionBase) {
            Object flexInstance = ((ModelExtensionBase) flexModel).getFlexInstance();
            Intrinsics.checkNotNull(flexInstance, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<*>");
            return LIZ((FlexModel) flexInstance);
        }
        if (flexModel instanceof FlexModel.Delegated) {
            return ((FlexModel.Delegated) flexModel).getDelegate();
        }
        return null;
    }
}
