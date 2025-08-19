package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.NetX;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunk;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Parser;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.im.format.model.response.Format;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291120jat extends NetXChunk {
    public final Converter<TypedInput, ?> LJI;
    public final C02SR LJII;

    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunk
    public final Gson getDefaultGson() {
        return NetX.INSTANCE.getNetXConfig().gson();
    }

    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunk
    public final <R> R pbConvert(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) ProtoAdapter.get(type).decode(getData());
    }

    public static Object LIZIZ(Class cls) throws NoSuchMethodException, SecurityException {
        try {
            Method method = cls.getMethod("getDefaultInstance", new Class[0]);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, method, new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.mo.chu.for17", "gdefins1", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException("Failed to get default instance for " + cls, e);
        }
    }

    public final GeneratedMessageV3 LIZ(Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            Format.PBResponse from = Format.PBResponse.parseFrom(getData());
            Object objLIZIZ = LIZIZ(type);
            Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.google.protobuf.GeneratedMessageV3");
            Parser<? extends GeneratedMessageV3> parserForType = ((GeneratedMessageV3) objLIZIZ).getParserForType();
            if (parserForType != null) {
                GeneratedMessageV3 from2 = parserForType.parseFrom(from.getBody());
                if (from2 != null) {
                    return from2;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.mo.chu.for17", "forpbcon1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("FormatNetXChunk", "formatPbConvert exception: " + e);
            return null;
        }
    }

    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunk
    public final <R> R gsonConvert(Gson gson, Class<R> clazz) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (R) this.LJI.convert(this.LJII);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.02SR] */
    public C1291120jat(int i, final InputStream originStream, final String str, final Map<String, Object> extra, Converter<TypedInput, ?> converter) {
        super(i, originStream, str, extra);
        Intrinsics.checkNotNullParameter(originStream, "originStream");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.LJI = converter;
        this.LJII = new TypedInput() { // from class: X.02SR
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
