package X;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16044069v {
    public static final void LIZ(InterfaceC16043069u interfaceC16043069u, ElementType elementType, String reason) {
        Intrinsics.checkNotNullParameter(interfaceC16043069u, "<this>");
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (interfaceC16043069u.supportDebugInfo()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(interfaceC16043069u.hashCode());
            sb.append("]filter descriptor, type is ");
            sb.append(elementType);
            sb.append(", reason is ");
            sb.append(reason);
            interfaceC16043069u.log(StringBuilderCache.release(sb));
        }
    }
}
