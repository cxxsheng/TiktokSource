package X;

import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21045717Hg {
    public static final <T extends FlexModel<T>> FlexModel<T> LIZ(FlexModel<T> flexModel) {
        Intrinsics.checkNotNullParameter(flexModel, "<this>");
        if (flexModel instanceof InterfaceC21248217yn) {
            Object flexInstance = ((InterfaceC21248217yn) flexModel).getFlexInstance();
            Intrinsics.checkNotNull(flexInstance, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<T of com.bytedance.android.live.link.compat.impl.ModelXCastKt.<get-flexInstance>>");
            return (FlexModel) flexInstance;
        }
        return flexModel;
    }
}
