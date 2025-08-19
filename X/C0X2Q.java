package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X2Q, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X2Q {
    @JvmStatic
    public static final Drawable LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082cfb);
        if (drawable == null) {
            return null;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        return drawableMutate;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(android.widget.TextView r3, com.ss.android.ugc.aweme.comment.constants.CommentColorMode r4) {
        /*
            if (r3 != 0) goto L3
            return
        L3:
            android.content.Context r2 = r3.getContext()
            if (r4 == 0) goto L26
            int[] r1 = X.C0X2R.LIZ
            int r0 = r4.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L22
            r0 = 2
            if (r1 != r0) goto L26
            r0 = 2131099800(0x7f060098, float:1.7811963E38)
        L1a:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r2, r0)
            r3.setTextColor(r0)
            return
        L22:
            r0 = 2131100039(0x7f060187, float:1.7812448E38)
            goto L1a
        L26:
            r0 = 2131100050(0x7f060192, float:1.781247E38)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0X2Q.LIZIZ(android.widget.TextView, com.ss.android.ugc.aweme.comment.constants.CommentColorMode):void");
    }
}
