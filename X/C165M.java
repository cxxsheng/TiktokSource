package X;

import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165M, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C165M extends AbstractC207579164o {
    public final C165Q c;
    public final List<Integer> d;
    public final int e;
    public final boolean f;
    public int g;
    public final int h;
    public final FrameLayout i;
    public final SmartImageView j;
    public final View k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f4236m;
    public final DuxTextView n;
    public final DuxTextView o;
    public Boolean p;
    public final float q;
    public final float r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4237t;

    @Override // X.AbstractC207579164o
    public final void LJJIZ() {
    }

    @Override // X.AbstractC207579164o
    public final void k2() {
    }

    @Override // X.AbstractC207579164o
    public final void l2() {
    }

    @Override // X.AbstractC207579164o
    public final void m2() {
    }

    @Override // X.AbstractC207579164o
    public final void onDestroy() {
    }

    @Override // X.AbstractC207579164o
    public final void p2() {
    }

    @Override // X.AbstractC207579164o
    public final void q2() {
    }

    @Override // X.AbstractC207579164o
    public final void r2(int i) {
        this.g = i;
    }

    @Override // X.AbstractC207579164o
    public final void o2(int i, int i2) {
        if (this.f4237t && this.e == 2) {
            int i3 = i / 2;
            this.itemView.setTranslationY(((this.g - this.h) / 2) - i3);
            this.f4236m.setTranslationY(((this.g - this.h) / 2) - i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0109  */
    @Override // X.AbstractC207579164o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(com.ss.android.ugc.aweme.poi.model.PoiPhoto r8, final int r9, final int r10) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C165M.i2(com.ss.android.ugc.aweme.poi.model.PoiPhoto, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d2  */
    @Override // X.AbstractC207579164o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.C20646115js r6, int r7, int r8, java.util.List<com.ss.android.ugc.aweme.poi.model.AlbumTabListModel> r9, int r10, int r11) {
        /*
            r5 = this;
            java.lang.String r0 = "itemData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "subTabItemList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 1
            r5.f4237t = r0
            int r0 = r5.h
            int r10 = r10 - r0
            int r1 = r10 / 2
            android.view.View r0 = r5.itemView
            float r1 = (float) r1
            r0.setTranslationY(r1)
            android.view.View r0 = r5.f4236m
            r0.setTranslationY(r1)
            X.1645 r0 = r6.LIZIZ()
            r3 = 0
            if (r0 == 0) goto L9d
            java.util.List r0 = r0.LIZLLL()
            if (r0 == 0) goto L9d
            java.lang.Object r4 = r0.get(r3)
            com.ss.android.ugc.aweme.poi.model.PoiPhoto r4 = (com.ss.android.ugc.aweme.poi.model.PoiPhoto) r4
            if (r4 == 0) goto L9d
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            r1 = 0
            if (r0 == 0) goto Ld2
            java.lang.String r0 = r0.getTitle()
            if (r0 == 0) goto Ld2
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            if (r0 == 0) goto L45
            java.lang.String r1 = r0.getTitle()
        L45:
            java.lang.String r2 = ""
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 != 0) goto Ld2
            android.view.View r0 = r5.f4236m
            r0.setVisibility(r3)
            com.bytedance.dux.text.DuxTextView r1 = r5.n
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            if (r0 == 0) goto Ld0
            java.lang.String r0 = r0.getTitle()
            if (r0 == 0) goto Ld0
        L5e:
            r1.setText(r0)
            com.bytedance.dux.text.DuxTextView r1 = r5.o
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            if (r0 == 0) goto L6e
            java.lang.String r0 = r0.getSubtitle()
            if (r0 == 0) goto L6e
            r2 = r0
        L6e:
            r1.setText(r2)
            com.bytedance.dux.text.DuxTextView r1 = r5.n
            kotlin.text.Regex r0 = X.C1345910l1G.LIZ
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            java.lang.String r2 = "#FFFFFF"
            if (r0 == 0) goto L81
            java.lang.String r0 = r0.getTitleColor()
            if (r0 != 0) goto L82
        L81:
            r0 = r2
        L82:
            int r0 = X.C1345910l1G.LIZIZ(r0)
            r1.setTextColor(r0)
            com.bytedance.dux.text.DuxTextView r1 = r5.o
            com.ss.android.ugc.aweme.poi.model.PhotoHighlight r0 = r4.highlight
            if (r0 == 0) goto L96
            java.lang.String r0 = r0.getSubtitleColor()
            if (r0 == 0) goto L96
            r2 = r0
        L96:
            int r0 = X.C1345910l1G.LIZIZ(r2)
            r1.setTextColor(r0)
        L9d:
            com.bytedance.dux.text.DuxTextView r2 = r5.n
            Y.ACListenerS21S0300000_20 r1 = new Y.ACListenerS21S0300000_20
            r0 = 1
            r1.<init>(r2, r5, r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            android.view.View r2 = r5.itemView
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            Y.ACListenerS21S0300000_20 r1 = new Y.ACListenerS21S0300000_20
            r0 = 2
            r1.<init>(r2, r5, r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            X.1645 r0 = r6.LIZIZ()
            if (r0 == 0) goto Lcf
            java.util.List r0 = r0.LIZLLL()
            if (r0 == 0) goto Lcf
            java.lang.Object r0 = r0.get(r3)
            com.ss.android.ugc.aweme.poi.model.PoiPhoto r0 = (com.ss.android.ugc.aweme.poi.model.PoiPhoto) r0
            if (r0 == 0) goto Lcf
            r5.i2(r0, r7, r8)
        Lcf:
            return
        Ld0:
            r0 = r2
            goto L5e
        Ld2:
            android.view.View r1 = r5.f4236m
            r0 = 8
            r1.setVisibility(r0)
            goto L9d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C165M.h2(X.15js, int, int, java.util.List, int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C165M(View itemView, C165Q listener, List<Integer> list, int i, boolean z, int i2, int i3) {
        int iLIZJ;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
        this.d = list;
        this.e = i;
        this.f = z;
        this.g = i2;
        this.h = i3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.…_head_image_bg_container)");
        this.i = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.findViewById(R.….item_trip_head_image_bg)");
        this.j = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "itemView.findViewById(R.…rip_head_image_bg_shadow)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "itemView.findViewById(R.…item_trip_head_image_pic)");
        this.l = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vx1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "itemView.findViewById(R.id.title_container)");
        this.f4236m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lh__res_0x7f0a4e1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "itemView.findViewById(R.id.image_title)");
        this.n = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lhu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "itemView.findViewById(R.id.image_subtitle)");
        this.o = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        if (i == 2 && (iLIZJ = C305480BrT.LIZJ()) > 0) {
            float f = iLIZJ;
            this.q = ((this.g + UIUtils.dip2Px(itemView.getContext(), 12.0f)) / f) - 0.05f;
            float f2 = i3;
            this.r = (f2 - (C1918330zuW.LJFF(itemView.getContext()) * 2)) / f;
            this.s = (f2 / f) - 0.1f;
        }
    }
}
