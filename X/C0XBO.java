package X;

import com.bytedance.skity.graphics.Paint;
import com.bytedance.skity.text.TextLine;
import com.bytedance.skity.text.TextStyle;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XBO, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XBO {
    @JvmStatic
    public static TextLine LIZ(String string, Paint paint, TextStyle textStyle) {
        long nativePtr;
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(paint, "paint");
        long nativePtr2 = paint.getNativePtr();
        if (textStyle != null) {
            nativePtr = textStyle.getNativePtr();
        } else {
            nativePtr = 0;
        }
        long jNativeCreateLine = TextLine.nativeCreateLine(string, nativePtr2, nativePtr);
        if (jNativeCreateLine != 0) {
            return new TextLine(jNativeCreateLine);
        }
        return null;
    }
}
