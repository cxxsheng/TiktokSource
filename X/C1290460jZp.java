package X;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.Buffer;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* renamed from: X.0jZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290460jZp extends Converter.Factory {
    public final Gson LIZ;

    public C1290460jZp(Gson gson) {
        this.LIZ = gson;
    }

    @Override // retrofit2.Converter.Factory
    public final Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        final TypeAdapter adapter = this.LIZ.getAdapter(TypeToken.get(type));
        final Gson gson = this.LIZ;
        return new Converter<ResponseBody, T>(gson, adapter) { // from class: X.0jaD
            public final Gson LIZ;
            public final TypeAdapter<T> LIZIZ;

            @Override // retrofit2.Converter
            public final Object convert(ResponseBody responseBody) {
                ResponseBody responseBody2 = responseBody;
                JsonReader jsonReaderNewJsonReader = this.LIZ.newJsonReader(responseBody2.charStream());
                try {
                    T tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___ = this.LIZIZ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReaderNewJsonReader);
                    if (jsonReaderNewJsonReader.peek() == JsonToken.END_DOCUMENT) {
                        return tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___;
                    }
                    throw new JsonIOException("JSON document was not fully consumed.");
                } finally {
                    responseBody2.close();
                }
            }

            {
                this.LIZ = gson;
                this.LIZIZ = adapter;
            }
        };
    }

    @Override // retrofit2.Converter.Factory
    public final Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        final TypeAdapter adapter = this.LIZ.getAdapter(TypeToken.get(type));
        final Gson gson = this.LIZ;
        return new Converter<T, RequestBody>(gson, adapter) { // from class: X.0jZo
            public static final MediaType LIZJ = MediaType.get("application/json; charset=UTF-8");
            public static final Charset LIZLLL = Charset.forName("UTF-8");
            public final Gson LIZ;
            public final TypeAdapter<T> LIZIZ;

            @Override // retrofit2.Converter
            public final RequestBody convert(Object obj) throws IOException {
                Buffer buffer = new Buffer();
                JsonWriter jsonWriterNewJsonWriter = this.LIZ.newJsonWriter(new OutputStreamWriter(buffer.outputStream(), LIZLLL));
                this.LIZIZ.write(jsonWriterNewJsonWriter, obj);
                jsonWriterNewJsonWriter.close();
                return RequestBody.create(LIZJ, buffer.readByteString());
            }

            {
                this.LIZ = gson;
                this.LIZIZ = adapter;
            }
        };
    }
}
