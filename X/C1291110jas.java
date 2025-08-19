package X;

import com.bytedance.frameworks.baselib.netx.NetX;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunk;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import java.io.InputStream;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291110jas extends NetXChunk {
    public final Converter<TypedInput, ?> LJI;
    public final C02SS LJII;

    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunk
    public final Gson getDefaultGson() {
        return NetX.INSTANCE.getNetXConfig().gson();
    }

    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunk
    public final <R> R pbConvert(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) this.LJI.convert(this.LJII);
    }

    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunk
    public final <R> R gsonConvert(Gson gson, Class<R> clazz) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (R) this.LJI.convert(this.LJII);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.02SS] */
    public C1291110jas(int i, final InputStream originStream, final String str, final Map<String, Object> extra, Converter<TypedInput, ?> converter) {
        super(i, originStream, str, extra);
        Intrinsics.checkNotNullParameter(originStream, "originStream");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.LJI = converter;
        this.LJII = new TypedInput() { // from class: X.02SS
            @Override // com.bytedance.retrofit2.mime.TypedInput
            public final InputStream in() {
                return originStream;
            }

            @Override // com.bytedance.retrofit2.mime.TypedInput
            public final long length() {
                return originStream.available();
            }

            @Override // com.bytedance.retrofit2.mime.TypedInput
            public final String mimeType() {
                String str2 = str;
                if (str2 == null) {
                    String str3 = (String) extra.get("content-type");
                    if (str3 == null) {
                        return "";
                    }
                    return str3;
                }
                return str2;
            }
        };
    }
}
