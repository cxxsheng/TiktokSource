package X;

import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.TypedInput;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;

/* renamed from: X.0ja5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290620ja5<T extends Message<T, ?>> implements Converter<TypedInput, T> {
    public final ProtoAdapter<T> LIZ;

    public C1290620ja5(ProtoAdapter<T> protoAdapter) {
        this.LIZ = protoAdapter;
    }

    @Override // com.bytedance.retrofit2.Converter
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final T convert(TypedInput typedInput) throws IOException {
        try {
            return this.LIZ.decode(typedInput.in());
        } finally {
            typedInput.in().reset();
        }
    }
}
