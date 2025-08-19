package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAiConfigSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562980Lvp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(TextView textView) {
        String string;
        if (textView == null) {
            return;
        }
        C562990Lvq c562990LvqLIZ = ImAiConfigSetting.LIZ();
        if (c562990LvqLIZ == null || (string = c562990LvqLIZ.LJI()) == null) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b10);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView.setText(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r4, android.widget.ImageView r5) {
        /*
            if (r4 != 0) goto L3
            return
        L3:
            if (r5 != 0) goto L6
            return
        L6:
            X.0Lvq r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImAiConfigSetting.LIZ()
            if (r0 == 0) goto L22
            java.lang.String r3 = r0.LIZIZ()
            if (r3 == 0) goto L23
            int r0 = r3.length()
            if (r0 == 0) goto L23
            r1 = 0
        L19:
            r0 = 2131246343(0x7f083d07, float:1.8109188E38)
            if (r1 == 0) goto L25
            r5.setImageResource(r0)
            return
        L22:
            r3 = 0
        L23:
            r1 = 1
            goto L19
        L25:
            X.0Ljf r2 = new X.0Ljf
            r2.<init>(r5)
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r4, r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r2.LIZ
            r0.LJJIIZ = r1
            r0.LIZLLL = r3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cause_"
            r1.append(r0)
            java.lang.Class<X.0Lvp> r0 = X.C562980Lvp.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZ(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r2.LIZ
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C562980Lvp.LIZ(android.content.Context, android.widget.ImageView):void");
    }
}
