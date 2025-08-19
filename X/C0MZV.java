package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* renamed from: X.0MZV, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZV {
    public final View LIZ;
    public ImageView LIZIZ;
    public TextView LIZJ;

    public C0MZV(View view) {
        this.LIZ = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.im.core.model.Message r5, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r6) {
        /*
            r4 = this;
            java.lang.String r0 = "currentMessage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3 = 0
            boolean r0 = X.C0MZZ.LIZLLL(r5, r6, r3)
            if (r0 != 0) goto L16
            android.view.View r1 = r4.LIZ
            if (r1 == 0) goto L15
            r0 = 8
            r1.setVisibility(r0)
        L15:
            return
        L16:
            com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfo r2 = X.C0MZZ.LIZJ(r6)
            if (r2 == 0) goto Lb8
            boolean r1 = r2.isSocialEffect()
            r0 = 1
            if (r1 != r0) goto Lb8
        L23:
            java.lang.String r1 = ""
            if (r0 == 0) goto La1
            boolean r0 = r2.canDuetTogether()
            if (r0 == 0) goto L94
            X.1DDX r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting.LIZ()
            java.lang.String r0 = r0.LJJ()
            if (r0 != 0) goto L9f
        L37:
            kotlin.Pair r2 = new kotlin.Pair
            r0 = 2131245390(0x7f08394e, float:1.8107255E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
        L43:
            android.view.View r0 = r4.LIZ
            if (r0 == 0) goto L4a
            r0.setVisibility(r3)
        L4a:
            android.widget.ImageView r1 = r4.LIZIZ
            r0 = 0
            if (r1 != 0) goto L5c
            android.view.View r3 = r4.LIZ
            if (r3 == 0) goto L92
            r1 = 2131361852(0x7f0a003c, float:1.8343468E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r1)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
        L5c:
            r4.LIZIZ = r1
            android.widget.TextView r1 = r4.LIZJ
            if (r1 != 0) goto L90
            android.view.View r1 = r4.LIZ
            if (r1 == 0) goto L6f
            r0 = 2131361853(0x7f0a003d, float:1.834347E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
        L6f:
            r4.LIZJ = r0
            android.widget.ImageView r1 = r4.LIZIZ
            if (r1 == 0) goto L82
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.setImageResource(r0)
        L82:
            android.widget.TextView r1 = r4.LIZJ
            if (r1 == 0) goto L8f
            java.lang.Object r0 = r2.getFirst()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1.setText(r0)
        L8f:
            return
        L90:
            r0 = r1
            goto L6f
        L92:
            r1 = r0
            goto L5c
        L94:
            X.1DDX r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting.LIZ()
            java.lang.String r0 = r0.LJIL()
            if (r0 != 0) goto L9f
            goto L37
        L9f:
            r1 = r0
            goto L37
        La1:
            kotlin.Pair r2 = new kotlin.Pair
            r0 = 2131839632(0x7f114a90, float:1.931252E38)
            java.lang.String r0 = X.C817760Vvn.LJFF(r0)
            if (r0 == 0) goto Lad
            r1 = r0
        Lad:
            r0 = 2131245392(0x7f083950, float:1.810726E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            goto L43
        Lb8:
            r0 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MZV.LIZ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):void");
    }
}
