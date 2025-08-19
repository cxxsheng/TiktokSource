package X;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.092v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23506092v {
    @JvmStatic
    public static CharSequence LIZ(CharSequence charSeq, TextPaint paint, int i, int i2) {
        Intrinsics.checkNotNullParameter(charSeq, "charSeq");
        Intrinsics.checkNotNullParameter(paint, "paint");
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSeq, 0, charSeq.length(), paint, i);
        Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(...)");
        builderObtain.setMaxLines(i2);
        builderObtain.setAlignment(Layout.Alignment.ALIGN_NORMAL);
        builderObtain.setEllipsize(TextUtils.TruncateAt.END);
        StaticLayout staticLayoutBuild = builderObtain.build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        CharSequence text = staticLayoutBuild.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }
}
