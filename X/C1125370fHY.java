package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedApi;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fHY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125370fHY {
    public static final /* synthetic */ C1125370fHY LIZ = new C1125370fHY();

    public static LiveFeedApi LIZ() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        BusinessComponentServiceUtils.getLiveAllService().getClass();
        sb.append(Live.getLiveDomain());
        IBuilder iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb));
        final Gson gson = C1119580f8D.LIZ;
        Object objCreate = iBuilderCreateBuilder.addConverterFactory(new Converter.Factory(gson) { // from class: X.0jZS
            public final Gson LIZ;

            {
                if (gson != null) {
                    this.LIZ = gson;
                    return;
                }
                throw new NullPointerException("gson == null");
            }

            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                return new Converter<TypedInput, T>(this.LIZ, this.LIZ.getAdapter(TypeToken.get(type))) { // from class: X.0jZJ
                    public final Gson LIZ;
                    public final TypeAdapter<T> LIZIZ;

                    @Override // com.bytedance.retrofit2.Converter
                    public final Object convert(TypedInput typedInput) throws IOException {
                        TypedInput typedInput2 = typedInput;
                        String charset = "UTF-8";
                        if (typedInput2.mimeType() != null) {
                            charset = MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8");
                        }
                        InputStreamReader inputStreamReader = new InputStreamReader(typedInput2.in(), charset);
                        try {
                            T tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ = this.LIZIZ.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(this.LIZ.newJsonReader(inputStreamReader));
                            try {
                                inputStreamReader.close();
                                return tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___;
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.liv305", "con1", "java/io/IOException", ProfileManager.VERSION);
                                return tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___;
                            }
                        } catch (Throwable th) {
                            try {
                                inputStreamReader.close();
                                throw th;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.fee9.liv305", "con1", "java/io/IOException", ProfileManager.VERSION);
                                throw th;
                            }
                        }
                    }

                    {
                        this.LIZ = gson;
                        this.LIZIZ = typeAdapter;
                    }
                };
            }

            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
                final TypeAdapter adapter = this.LIZ.getAdapter(TypeToken.get(type));
                final Gson gson2 = this.LIZ;
                return new Converter<T, TypedOutput>(gson2, adapter) { // from class: X.0jZg
                    public static final Charset LIZJ = Charset.forName("UTF-8");
                    public final Gson LIZ;
                    public final TypeAdapter<T> LIZIZ;

                    @Override // com.bytedance.retrofit2.Converter
                    public final TypedOutput convert(Object obj) throws IOException {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
                        JsonWriter jsonWriterNewJsonWriter = this.LIZ.newJsonWriter(new OutputStreamWriter(byteArrayOutputStream, LIZJ));
                        this.LIZIZ.write(jsonWriterNewJsonWriter, obj);
                        jsonWriterNewJsonWriter.close();
                        return new TypedByteArray("application/json; charset=UTF-8", byteArrayOutputStream.toByteArray(), new String[0]);
                    }

                    {
                        this.LIZ = gson2;
                        this.LIZIZ = adapter;
                    }
                };
            }
        }).build().create(LiveFeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LiveFeedApi) objCreate;
    }
}
