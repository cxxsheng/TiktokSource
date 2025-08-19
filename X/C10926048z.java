package X;

import android.content.Context;
import android.graphics.Typeface;
import com.bytedance.dux.font.DuxFontHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.048z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10926048z {
    public static Typeface LIZ(Context context) {
        if (context == null) {
            Typeface DEFAULT = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            return DEFAULT;
        }
        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
        if (fontSync != null) {
            return fontSync;
        }
        Typeface DEFAULT2 = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT2, "DEFAULT");
        return DEFAULT2;
    }
}
