package X;

import android.graphics.text.LineBreakConfig;
import android.text.StaticLayout;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0FPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393920FPv {
    @JvmStatic
    public static final boolean LIZ(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    @JvmStatic
    public static final void LIZIZ(StaticLayout.Builder builder, int i, int i2) {
        builder.setLineBreakConfig(new LineBreakConfig.Builder().setLineBreakStyle(i).setLineBreakWordStyle(i2).build());
    }
}
