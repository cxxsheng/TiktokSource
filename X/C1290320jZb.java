package X;

import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.mime.TypedString;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.MediaType;

/* renamed from: X.0jZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290320jZb extends Converter.Factory {
    static {
        MediaType.parse("text/plain");
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (String.class.equals(type)) {
            return new Converter<TypedInput, String>() { // from class: X.0jZL
                @Override // com.bytedance.retrofit2.Converter
                public final String convert(TypedInput typedInput) {
                    TypedInput typedInput2 = typedInput;
                    if (typedInput2 instanceof TypedByteArray) {
                        String charset = "UTF-8";
                        if (typedInput2.mimeType() != null) {
                            charset = MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8");
                        }
                        return new String(((TypedByteArray) typedInput2).getBytes(), charset);
                    }
                    return null;
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        if (String.class.equals(type)) {
            return new Converter<String, TypedOutput>() { // from class: X.0jZc
                @Override // com.bytedance.retrofit2.Converter
                public final TypedOutput convert(String str) {
                    return new TypedString(str);
                }
            };
        }
        return null;
    }
}
