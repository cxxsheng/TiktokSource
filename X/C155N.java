package X;

import com.bytedance.android.ecom.bcm.track.impl.monitor.ContentParser;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.155N, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C155N implements ContentParser {
    public static final C155N LIZIZ = new C155N();

    @Override // com.bytedance.android.ecom.bcm.track.impl.monitor.ContentParser
    public final boolean accept(String str) {
        return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "application/json", false, 2, (Object) null);
    }

    public final JsonElement LIZIZ(String str) {
        ContentParser.LIZ.getClass();
        JsonElement jsonElement = GsonProtectorUtils.parse((JsonParser) ContentParser.Companion.LIZ.getValue(), str);
        Intrinsics.checkExpressionValueIsNotNull(jsonElement, "parser.parse(body)");
        return jsonElement;
    }

    @Override // com.bytedance.android.ecom.bcm.track.impl.monitor.ContentParser
    public final JsonElement LIZ(TypedOutput typedOutput, String str) throws UnsupportedEncodingException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        typedOutput.writeTo(byteArrayOutputStream);
        String string = byteArrayOutputStream.toString(str);
        Intrinsics.checkExpressionValueIsNotNull(string, "output.toString(charsetName)");
        return LIZIZ(string);
    }
}
