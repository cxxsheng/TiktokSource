package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.abscontainer.arch.platform.net.PlatformHttpRequestAPI;
import com.bytedance.common.profilesdk.ProfileManager;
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
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;

/* renamed from: X.0Drf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356560Drf {
    public static final PlatformHttpRequestAPI LIZ;

    static {
        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
        final Gson gson = new Gson();
        LIZ = (PlatformHttpRequestAPI) eCNetworkService.create("https://ec.ecombdapi.com/", PlatformHttpRequestAPI.class, new Converter.Factory(gson) { // from class: X.0jZU
            public final Gson LIZ;

            {
                this.LIZ = gson;
            }

            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                return new Converter<TypedInput, T>(this.LIZ, this.LIZ.getAdapter(TypeToken.get(type))) { // from class: X.0jZH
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
                            T tCom_google_gson_Gson$5__read$___twin___ = this.LIZIZ.com_google_gson_Gson$5__read$___twin___(this.LIZ.newJsonReader(inputStreamReader));
                            try {
                                inputStreamReader.close();
                                return tCom_google_gson_Gson$5__read$___twin___;
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.abscontainer.arc.pla.ne.ArchGsonResponseBodyConverter", "con1", "java/io/IOException", ProfileManager.VERSION);
                                return tCom_google_gson_Gson$5__read$___twin___;
                            }
                        } catch (Throwable th) {
                            try {
                                inputStreamReader.close();
                                throw th;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.sh.abscontainer.arc.pla.ne.ArchGsonResponseBodyConverter", "con1", "java/io/IOException", ProfileManager.VERSION);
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
                return new Converter<T, TypedOutput>(gson2, adapter) { // from class: X.0jZd
                    public static final Charset LIZJ = Charset.forName("UTF-8");
                    public final Gson LIZ;
                    public final TypeAdapter<T> LIZIZ;

                    @Override // com.bytedance.retrofit2.Converter
                    public final TypedOutput convert(Object obj) throws IOException {
                        StringWriter stringWriter = new StringWriter();
                        BufferedWriter bufferedWriter = new BufferedWriter(stringWriter);
                        JsonWriter jsonWriterNewJsonWriter = this.LIZ.newJsonWriter(bufferedWriter);
                        this.LIZIZ.write(jsonWriterNewJsonWriter, obj);
                        bufferedWriter.flush();
                        jsonWriterNewJsonWriter.close();
                        return new TypedByteArray("application/json; charset=UTF-8", stringWriter.toString().getBytes(LIZJ), new String[0]);
                    }

                    {
                        this.LIZ = gson2;
                        this.LIZIZ = adapter;
                    }
                };
            }
        });
    }
}
