package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CQR, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CQR {
    public static final int LIZ(C2234351CQk type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if ((type instanceof C2234361CQl) && Intrinsics.areEqual(((C2234361CQl) type).LIZIZ, "id")) {
            String value = type.LIZ;
            Intrinsics.checkNotNullExpressionValue(value, "value");
            return Integer.parseInt(value);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDrawableId:Int unsupported ParamsType type: ");
        sb.append(type.LIZ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
