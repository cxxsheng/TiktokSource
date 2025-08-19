package X;

import Y.ACListenerS14S0300000_13;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.PhotoHighlight;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165N, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C165N extends C164E {
    public final C165R c;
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
    public final View f4238m;
    public final DuxTextView n;
    public final DuxTextView o;
    public Boolean p;
    public final float q;
    public final float r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4239t;

    @Override // X.C164E
    public final void LJJIZ() {
    }

    @Override // X.C164E
    public final void k2() {
    }

    @Override // X.C164E
    public final void l2() {
    }

    @Override // X.C164E
    public final void m2() {
    }

    @Override // X.C164E
    public final void onDestroy() {
    }

    @Override // X.C164E
    public final void p2() {
    }

    @Override // X.C164E
    public final void q2() {
    }

    @Override // X.C164E
    public final void r2(int i) {
        this.g = i;
    }

    @Override // X.C164E
    public final void o2(int i, int i2) {
        if (this.f4239t && this.e == 2) {
            int i3 = i / 2;
            this.itemView.setTranslationY(((this.g - this.h) / 2) - i3);
            this.f4238m.setTranslationY(((this.g - this.h) / 2) - i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010e  */
    @Override // X.C164E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(com.ss.android.ugc.aweme.poi.model.PoiPhoto r9, final int r10, final int r11) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C165N.i2(com.ss.android.ugc.aweme.poi.model.PoiPhoto, int, int):void");
    }

    @Override // X.C164E
    public final void h2(C20646215jt itemData, int i, int i2, List<AlbumTabListModel> subTabItemList, int i3, int i4) {
        List<PoiPhoto> listLIZLLL;
        PoiPhoto poiPhoto;
        List<PoiPhoto> listLIZLLL2;
        PoiPhoto poiPhoto2;
        String title;
        String titleColor;
        String subtitleColor;
        String subtitle;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(subTabItemList, "subTabItemList");
        this.f4239t = true;
        int i5 = (i3 - this.h) / 2;
        this.f4238m.setVisibility(0);
        float f = i5;
        this.itemView.setTranslationY(f);
        this.f4238m.setTranslationY(f);
        AnonymousClass1644 anonymousClass1644LIZIZ = itemData.LIZIZ();
        if (anonymousClass1644LIZIZ != null && (listLIZLLL2 = anonymousClass1644LIZIZ.LIZLLL()) != null && (poiPhoto2 = listLIZLLL2.get(0)) != null) {
            DuxTextView duxTextView = this.n;
            PhotoHighlight photoHighlight = poiPhoto2.highlight;
            String str = "";
            if (photoHighlight == null || (title = photoHighlight.getTitle()) == null) {
                title = "";
            }
            duxTextView.setText(title);
            DuxTextView duxTextView2 = this.o;
            PhotoHighlight photoHighlight2 = poiPhoto2.highlight;
            if (photoHighlight2 != null && (subtitle = photoHighlight2.getSubtitle()) != null) {
                str = subtitle;
            }
            duxTextView2.setText(str);
            DuxTextView duxTextView3 = this.n;
            PhotoHighlight photoHighlight3 = poiPhoto2.highlight;
            String str2 = "#FFFFFF";
            if (photoHighlight3 == null || (titleColor = photoHighlight3.getTitleColor()) == null) {
                titleColor = "#FFFFFF";
            }
            duxTextView3.setTextColor(C0W7D.LIZ(titleColor));
            DuxTextView duxTextView4 = this.o;
            PhotoHighlight photoHighlight4 = poiPhoto2.highlight;
            if (photoHighlight4 != null && (subtitleColor = photoHighlight4.getSubtitleColor()) != null) {
                str2 = subtitleColor;
            }
            duxTextView4.setTextColor(C0W7D.LIZ(str2));
        }
        DuxTextView duxTextView5 = this.n;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView5, new ACListenerS14S0300000_13(this, duxTextView5, itemData, 20));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS14S0300000_13(this, itemView, itemData, 21));
        AnonymousClass1644 anonymousClass1644LIZIZ2 = itemData.LIZIZ();
        if (anonymousClass1644LIZIZ2 != null && (listLIZLLL = anonymousClass1644LIZIZ2.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(0)) != null) {
            i2(poiPhoto, i, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C165N(View itemView, C165R listener, List<Integer> list, int i, boolean z, int i2, int i3) {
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
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mfg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vx1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f4238m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lh__res_0x7f0a4e1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.n = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lhu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.o = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        if (i == 2 && (iLIZJ = C840850Wrw.LIZJ()) > 0) {
            float f = iLIZJ;
            this.q = ((this.g + UIUtils.dip2Px(itemView.getContext(), 12.0f)) / f) - 0.05f;
            float f2 = i3;
            this.r = (f2 - (C1918340zuX.LJ(itemView.getContext()) * 2)) / f;
            this.s = (f2 / f) - 0.1f;
        }
    }
}
