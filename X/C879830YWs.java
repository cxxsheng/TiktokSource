package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879830YWs extends C0YJO {
    public static final /* synthetic */ int w = 0;

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C879830YWs(View itemView) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00de A[PHI: r4
      0x00de: PHI (r4v1 java.lang.Float) = (r4v0 java.lang.Float), (r4v3 java.lang.Float), (r4v3 java.lang.Float) binds: [B:58:0x00da, B:22:0x005a, B:24:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // X.C0YJO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r14, int r15) {
        /*
            r13 = this;
            java.lang.String r0 = "searchAggregateCommodity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            android.view.View r1 = r13.itemView
            r0 = 2131377097(0x7f0a3bc9, float:1.8374389E38)
            android.view.View r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.lighten.loader.SmartImageView r7 = (com.bytedance.lighten.loader.SmartImageView) r7
            android.view.View r1 = r13.itemView
            r0 = 2131377098(0x7f0a3bca, float:1.837439E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle r6 = r14.getCardTitle()
            if (r6 == 0) goto Le0
            com.ss.android.ugc.aweme.discover.model.commodity.select.PicConfig r0 = r6.getPicConfig()
            if (r0 == 0) goto Le0
            com.ss.android.ugc.aweme.discover.model.commodity.select.PicUrl r0 = r0.getPicUrl()
            if (r0 == 0) goto Le0
            com.ss.android.ugc.aweme.discover.model.commodity.select.UrlPath r0 = r0.getLightUrl()
            if (r0 == 0) goto Le0
            java.lang.String r8 = r0.getUrlPath()
            if (r8 == 0) goto Le0
            if (r7 == 0) goto L92
            r9 = 0
            r12 = 254(0xfe, float:3.56E-43)
            r10 = r9
            r11 = r9
            X.C1886730z5Y.LIZ(r7, r8, r9, r10, r11, r12)
        L43:
            r5 = 0
            if (r6 == 0) goto Ld9
            com.ss.android.ugc.aweme.discover.model.commodity.select.PicConfig r0 = r6.getPicConfig()
            if (r0 == 0) goto Ld9
            com.ss.android.ugc.aweme.discover.model.commodity.select.PicSize r0 = r0.getPicSize()
            if (r0 == 0) goto Ld9
            java.lang.Float r4 = r0.getWidth()
        L56:
            com.ss.android.ugc.aweme.discover.model.commodity.select.PicConfig r0 = r6.getPicConfig()
            if (r0 == 0) goto Lde
            com.ss.android.ugc.aweme.discover.model.commodity.select.PicSize r0 = r0.getPicSize()
            if (r0 == 0) goto Lde
            java.lang.Float r3 = r0.getHeight()
        L66:
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            if (r0 == 0) goto L90
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            if (r1 == 0) goto L8d
            if (r4 == 0) goto L7f
            float r0 = r4.floatValue()
            float r0 = X.C901003Xh.LIZ(r0)
            int r0 = (int) r0
            r1.width = r0
        L7f:
            if (r3 == 0) goto L8c
            float r0 = r3.floatValue()
            float r0 = X.C901003Xh.LIZ(r0)
            int r0 = (int) r0
            r1.height = r0
        L8c:
            r5 = r1
        L8d:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r7, r5)
        L90:
            if (r6 == 0) goto Ld8
        L92:
            com.ss.android.ugc.aweme.discover.model.TextConfig r0 = r6.getTextConfig()
            if (r0 == 0) goto La6
            java.lang.String r0 = r0.getTextContent()
            if (r0 == 0) goto La6
            r2.setText(r0)
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT_BOLD
            r2.setTypeface(r0)
        La6:
            com.ss.android.ugc.aweme.discover.model.TextConfig r0 = r6.getTextConfig()
            if (r0 == 0) goto Lb9
            java.lang.Float r0 = r0.getTextSize()
            if (r0 == 0) goto Lb9
            float r0 = r0.floatValue()
            r2.setTextSize(r0)
        Lb9:
            com.ss.android.ugc.aweme.discover.model.TextConfig r0 = r6.getTextConfig()
            if (r0 == 0) goto Ld8
            com.ss.android.ugc.aweme.discover.model.ColorConfig r0 = r0.getTextColor()
            if (r0 == 0) goto Ld8
            com.ss.android.ugc.aweme.discover.model.Color r0 = r0.getLight()
            if (r0 == 0) goto Ld8
            java.lang.String r0 = r0.getArgbHex()
            if (r0 == 0) goto Ld8
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r2.setTextColor(r0)
        Ld8:
            return
        Ld9:
            r4 = r5
            if (r6 == 0) goto Lde
            goto L56
        Lde:
            r3 = r5
            goto L66
        Le0:
            if (r7 == 0) goto L90
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C879830YWs.s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):void");
    }
}
