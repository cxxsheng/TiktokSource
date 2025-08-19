package X;

import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290950jac extends Converter.Factory {
    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        String str = Logger.LIZ;
        if (Intrinsics.areEqual(C$Gson$Types.getRawType(type), BlenderResponse.class)) {
            final Gson gson = C615402Ll.LIZ;
            final TypeAdapter adapter = gson.getAdapter(TypeToken.get(type));
            Intrinsics.checkNotNull(adapter);
            return new Converter<TypedInput, T>(gson, adapter) { // from class: X.0jZN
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
                            CatcherTrace.reportThrowable(e, "c.b.a.bl.ba.co.n.pre3.ble6", "con1", "java/io/IOException", ProfileManager.VERSION);
                            return tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___;
                        }
                    } catch (Throwable th) {
                        try {
                            inputStreamReader.close();
                            throw th;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.bl.ba.co.n.pre3.ble6", "con1", "java/io/IOException", ProfileManager.VERSION);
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
        return null;
    }
}
