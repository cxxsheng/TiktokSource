package X;

import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkSource;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.TypedInput;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291330jbE<R> extends NetXChunkSource {
    public final TypedInput d;
    public final Converter<TypedInput, R> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1291330jbE(TypedInput value, Converter<TypedInput, R> originalConverter) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(originalConverter, "originalConverter");
        this.d = value;
        this.e = originalConverter;
    }
}
