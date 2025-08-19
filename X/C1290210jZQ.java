package X;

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
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jZQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290210jZQ extends Converter.Factory {
    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        final Gson gson = C1145170fnU.LIZ;
        final TypeAdapter adapter = gson.getAdapter(TypeToken.get(type));
        Intrinsics.checkNotNull(adapter);
        return new Converter<TypedInput, T>(gson, adapter) { // from class: X.0jZO
            public final Gson LIZ;
            public final TypeAdapter<T> LIZIZ;

            @Override // com.bytedance.retrofit2.Converter
            public final Object convert(TypedInput typedInput) throws IOException {
                TypedInput value = typedInput;
                Intrinsics.checkNotNullParameter(value, "value");
                String strMimeType = value.mimeType();
                String charset = "UTF-8";
                if (strMimeType != null) {
                    charset = MimeUtil.parseCharset(strMimeType, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charset, "parseCharset(...)");
                }
                InputStreamReader inputStreamReader = new InputStreamReader(value.in(), charset);
                try {
                    T tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___ = this.LIZIZ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(this.LIZ.newJsonReader(inputStreamReader));
                    try {
                        inputStreamReader.close();
                        return tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.api.luc25", "con1", "java/io/IOException", ProfileManager.VERSION);
                        return tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___;
                    }
                } catch (Throwable th) {
                    try {
                        inputStreamReader.close();
                        throw th;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.go.api.luc25", "con1", "java/io/IOException", ProfileManager.VERSION);
                        throw th;
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                this.LIZ = gson;
                this.LIZIZ = adapter;
            }
        };
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        final Gson gson = C1145170fnU.LIZ;
        final TypeAdapter adapter = gson.getAdapter(TypeToken.get(type));
        Intrinsics.checkNotNull(adapter);
        return new Converter<T, TypedOutput>(gson, adapter) { // from class: X.0jZi
            public final Gson LIZ;
            public final TypeAdapter<T> LIZIZ;

            @Override // com.bytedance.retrofit2.Converter
            public final TypedOutput convert(Object obj) throws IOException {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
                JsonWriter jsonWriterNewJsonWriter = this.LIZ.newJsonWriter(new OutputStreamWriter(byteArrayOutputStream, Charset.forName("UTF-8")));
                this.LIZIZ.write(jsonWriterNewJsonWriter, obj);
                jsonWriterNewJsonWriter.close();
                return new TypedByteArray("application/json; charset=UTF-8", byteArrayOutputStream.toByteArray(), new String[0]);
            }

            {
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                this.LIZ = gson;
                this.LIZIZ = adapter;
            }
        };
    }
}
