package X;

import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.newdetail.widget.PoiDetailBgView;
import com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.ui.detail.component.HeaderImageMaskView;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.163t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207558163t implements InterfaceC207541163c {
    public final BaseDitoView<?> LIZ;
    public final boolean LIZIZ;
    public PoiDetail LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public final int LJIIJJI;
    public boolean LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public FrameLayout LJIILL;
    public FrameLayout LJIILLIIL;
    public SmartImageView LJIIZILJ;
    public HeaderImageMaskView LJIJ;
    public PoiDetailBgView LJIJI;
    public PoiContentPlayerView LJIJJ;
    public final AObjectS179S0100000_42 LJIJJLI;

    @Override // X.InterfaceC207541163c
    public final InterfaceC1915360zpj LIZ() {
        final int iIntValue;
        Integer value = this.LIZ.getDataCenter().LJJJI().getValue();
        if (value != null && (iIntValue = value.intValue()) > 0) {
            return new InterfaceC1915360zpj() { // from class: X.163r
                @Override // X.InterfaceC1915360zpj
                public final Map<String, Object> getGlobalProps() {
                    return MapsKt__MapsKt.emptyMap();
                }

                @Override // X.InterfaceC1915360zpj
                public final Map<String, Object> LIZ() {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("top_offset", Integer.valueOf(UIUtils.px2dip(this.LIZ.LIZ.getContext(), iIntValue))));
                }
            };
        }
        return null;
    }

    public final void LIZLLL(int i) {
        FrameLayout frameLayout;
        if (i > 0) {
            if (i < 1000 && (frameLayout = this.LJIILL) != null) {
                frameLayout.setTranslationY(-(this.LJII + i));
            }
        } else {
            int i2 = -i;
            boolean z = this.LIZ.getDitoViewModel().a.dW() instanceof CustomBottomBehavior;
            int i3 = this.LJII;
            if (i2 <= i3) {
                FrameLayout frameLayout2 = this.LJIILL;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                FrameLayout frameLayout3 = this.LJIILL;
                if (frameLayout3 != null) {
                    frameLayout3.setAlpha(1.0f);
                }
                FrameLayout frameLayout4 = this.LJIILL;
                if (frameLayout4 != null) {
                    frameLayout4.setTranslationY(i2 - this.LJII);
                }
            } else {
                int i4 = this.LJIIIIZZ;
                if (i2 >= i4) {
                    FrameLayout frameLayout5 = this.LJIILL;
                    if (frameLayout5 != null) {
                        frameLayout5.setVisibility(4);
                    }
                    FrameLayout frameLayout6 = this.LJIILL;
                    if (frameLayout6 != null) {
                        frameLayout6.setAlpha(0.0f);
                    }
                    FrameLayout frameLayout7 = this.LJIILL;
                    if (frameLayout7 != null) {
                        frameLayout7.setTranslationY(0.0f);
                    }
                } else {
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        float f = ((i4 - i2) * 1.0f) / i5;
                        FrameLayout frameLayout8 = this.LJIILL;
                        if (frameLayout8 != null) {
                            frameLayout8.setVisibility(0);
                        }
                        FrameLayout frameLayout9 = this.LJIILL;
                        if (frameLayout9 != null) {
                            frameLayout9.setAlpha(f);
                        }
                    }
                }
            }
        }
        if (Intrinsics.areEqual(this.LJI, ProfileManager.VERSION)) {
            FrameLayout frameLayout10 = this.LJIILL;
            if (frameLayout10 != null) {
                frameLayout10.setVisibility(0);
            }
            FrameLayout frameLayout11 = this.LJIILL;
            if (frameLayout11 != null) {
                frameLayout11.setAlpha(1.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c4  */
    @Override // X.InterfaceC207541163c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1909810zgm r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207558163t.LIZIZ(X.0zgm):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0178  */
    @Override // X.InterfaceC207541163c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<?> r7) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207558163t.LIZJ(com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel):void");
    }

    public C207558163t(boolean z, BaseDitoView ditoView) {
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        this.LIZ = ditoView;
        this.LIZIZ = z;
        this.LJI = "0";
        Context context = ditoView.getContext();
        if (C1918340zuX.LIZIZ == 0) {
            C1918340zuX.LIZIZ = UIUtils.getStatusBarHeight(context);
        }
        this.LJIIJJI = 50;
        this.LJIILIIL = (int) UIUtils.dip2Px(ditoView.getContext(), 12.0f);
        this.LJIILJJIL = 1;
        this.LJIJJLI = new AObjectS179S0100000_42(this, 153);
    }
}
