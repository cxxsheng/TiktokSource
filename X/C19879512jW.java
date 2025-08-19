package X;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* renamed from: X.12jW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19879512jW extends Converter.Factory {
    public static final C19879512jW LIZ = new C19879512jW();

    @Override // retrofit2.Converter.Factory
    public final Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (Converter.Factory.getRawType(type) != Optional.class) {
            return null;
        }
        final Converter converterResponseBodyConverter = retrofit.responseBodyConverter(Converter.Factory.getParameterUpperBound(0, (ParameterizedType) type), annotationArr);
        return new Converter<ResponseBody, Optional<T>>(converterResponseBodyConverter) { // from class: X.12jc
            public final Converter<ResponseBody, T> LIZ;

            {
                this.LIZ = converterResponseBodyConverter;
            }

            @Override // retrofit2.Converter
            public final Object convert(ResponseBody responseBody) {
                return Optional.ofNullable(this.LIZ.convert(responseBody));
            }
        };
    }
}
