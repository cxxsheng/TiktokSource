package X;

import android.content.Context;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04G0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04G0 {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("diagnose_repo", 1);
    public static String LIZIZ = "";

    public static float LIZ(float f) {
        return f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
    }

    public static Typeface LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
        if (fontSync == null) {
            Typeface DEFAULT = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            return DEFAULT;
        }
        return fontSync;
    }
}
