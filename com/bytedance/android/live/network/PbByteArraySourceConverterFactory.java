package com.bytedance.android.live.network;

import X.InterfaceC2334201GIl;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.TypedInput;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* loaded from: classes35.dex */
public class PbByteArraySourceConverterFactory extends Converter.Factory {
    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (type != InterfaceC2334201GIl.class) {
            return null;
        }
        return new Converter() { // from class: X.12M7
            @Override // com.bytedance.retrofit2.Converter
            public final Object convert(Object obj) {
                TypedInput typedInput = (TypedInput) obj;
                return new C12XG(typedInput.in(), 0, (int) typedInput.length());
            }
        };
    }
}
