package X;

import android.content.Context;
import android.graphics.Typeface;
import com.bytedance.dux.font.DuxFontHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012640cLj {
    public static final /* synthetic */ int LIZ = 0;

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
        Typeface DEFAULT_BOLD = Typeface.DEFAULT_BOLD;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_BOLD, "DEFAULT_BOLD");
        return DEFAULT_BOLD;
    }
}
