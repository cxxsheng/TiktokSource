package X;

import Y.AObjectS179S0100000_42;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.interact.HeadUnfoldState;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.dito.poi.ui.HeaderImageMaskView;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageBackgroundView;
import com.bytedance.locallife.poi.newdetail.widget.PoiDetailBgView;
import com.bytedance.locallife.poi.newdetail.widget.contentplayer.PoiContentPlayerView;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* renamed from: X.164k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207575164k implements InterfaceC1918360zuZ {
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

    @Override // X.InterfaceC1918360zuZ
    public final InterfaceC1915310zpe LIZ() {
        Integer value = this.LIZ.getDataCenter().LJJJIL().getValue();
        if (value == null) {
            value = 0;
        }
        final int iIntValue = value.intValue();
        if (iIntValue > 0) {
            return new InterfaceC1915310zpe() { // from class: X.164A
                @Override // X.InterfaceC1915310zpe
                public final Map<String, Object> LIZ() {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("top_offset", Integer.valueOf(UIUtils.px2dip(this.LIZ.LIZ.getContext(), iIntValue))));
                }

                @Override // X.InterfaceC1915310zpe
                public final Map<String, Object> getGlobalProps() {
                    int i = C1918330zuW.LIZJ;
                    if (i > 0) {
                        int iLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(i));
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        return MapsKt__MapsKt.mapOf(TuplesKt.to("screenWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("contentWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("cubeScreenWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("padAndFoldPercent", Integer.valueOf(MathKt__MathJVMKt.roundToInt((iLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100))));
                    }
                    return MapsKt__MapsKt.emptyMap();
                }
            };
        }
        return null;
    }

    @Override // X.InterfaceC1918360zuZ
    public final void LIZJ(C1907990zdq scrollMessage) throws JSONException {
        PoiQuickPageBackgroundView poiQuickPageBackgroundView;
        int i;
        PoiDetailBgView poiDetailBgView;
        CustomBottomBehavior customBottomBehavior;
        PoiDetailBgView poiDetailBgView2;
        Intrinsics.checkNotNullParameter(scrollMessage, "scrollMessage");
        if (scrollMessage.LJFF >= 1 && (poiDetailBgView2 = this.LJIJI) != null) {
            poiDetailBgView2.setBgTop(0);
        }
        int i2 = scrollMessage.LJ;
        BaseDitoView<?> baseDitoView = this.LIZ;
        HeadUnfoldState headUnfoldState = null;
        if (baseDitoView instanceof PoiQuickPageBackgroundView) {
            poiQuickPageBackgroundView = (PoiQuickPageBackgroundView) baseDitoView;
        } else {
            poiQuickPageBackgroundView = null;
        }
        if (this.LJIIL) {
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = baseDitoView.getDitoViewModel().a.gW();
            if ((abstractInteractBehaviorGW instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW) != null) {
                headUnfoldState = customBottomBehavior.B;
            }
            if (headUnfoldState != HeadUnfoldState.STATE_HEAD_TRANSITION) {
                FrameLayout frameLayout = this.LJIILL;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                PoiContentPlayerView poiContentPlayerView = this.LJIJJ;
                if (poiContentPlayerView != null) {
                    poiContentPlayerView.LJ(this.LJII + i2);
                }
                LIZLLL(i2);
            } else {
                FrameLayout frameLayout2 = this.LJIILL;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(4);
                }
            }
        } else if (i2 <= 0 && this.LIZLLL == 3) {
            if (poiQuickPageBackgroundView != null) {
                poiQuickPageBackgroundView.LJJJLL(-i2);
            }
            if (this.LJFF) {
                LIZLLL(i2);
            }
        } else if (this.LIZIZ) {
            LIZLLL(i2);
        }
        if (Intrinsics.areEqual(this.LJI, ProfileManager.VERSION)) {
            PoiDetailBgView poiDetailBgView3 = this.LJIJI;
            if (poiDetailBgView3 != null) {
                poiDetailBgView3.setBgTop(0);
                return;
            }
            return;
        }
        if (i2 > 0) {
            return;
        }
        int i3 = -i2;
        int i4 = this.LJIIIZ;
        if (i3 <= i4) {
            i = this.LJIILJJIL;
        } else {
            if (i3 >= this.LJIIJ) {
                i = this.LJIILIIL;
            } else {
                i = (int) (this.LJIILIIL * (1 - (((r0 - i3) * 1.0f) / this.LJIIJJI)));
                int i5 = this.LJIILJJIL;
                if (i < i5) {
                    i = i5;
                }
            }
        }
        int i6 = i3 + i;
        if (i6 < i4) {
            PoiDetailBgView poiDetailBgView4 = this.LJIJI;
            if (poiDetailBgView4 != null) {
                poiDetailBgView4.setHeadOptSwitch(false);
            }
        } else if (i6 >= this.LJIIJ && (poiDetailBgView = this.LJIJI) != null) {
            poiDetailBgView.setHeadOptSwitch(true);
        }
        if (this.LJ) {
            if (i6 > this.LJIIIZ) {
                PoiDetailBgView poiDetailBgView5 = this.LJIJI;
                if (poiDetailBgView5 == null) {
                    return;
                }
                poiDetailBgView5.setBgTop(i6);
                return;
            }
            PoiDetailBgView poiDetailBgView6 = this.LJIJI;
            if (poiDetailBgView6 == null) {
                return;
            }
            poiDetailBgView6.setBgTop(C1918330zuW.LIZJ());
            return;
        }
        PoiDetailBgView poiDetailBgView7 = this.LJIJI;
        if (poiDetailBgView7 == null) {
            return;
        }
        poiDetailBgView7.setBgTop(i6);
    }

    public final void LIZLLL(int i) {
        CustomBottomBehavior customBottomBehavior;
        FrameLayout frameLayout;
        if (i > 0) {
            if (i < 1000 && (frameLayout = this.LJIILL) != null) {
                frameLayout.setTranslationY(-(this.LJII + i));
            }
        } else {
            int i2 = -i;
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = this.LIZ.getDitoViewModel().a.gW();
            if (abstractInteractBehaviorGW instanceof CustomBottomBehavior) {
                customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW;
            } else {
                customBottomBehavior = null;
            }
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
                if (customBottomBehavior != null && customBottomBehavior.f7985X) {
                    FrameLayout frameLayout4 = this.LJIILL;
                    if (frameLayout4 != null) {
                        frameLayout4.setTranslationY(0.0f);
                    }
                } else {
                    FrameLayout frameLayout5 = this.LJIILL;
                    if (frameLayout5 != null) {
                        frameLayout5.setTranslationY(i2 - this.LJII);
                    }
                }
            } else {
                int i4 = this.LJIIIIZZ;
                if (i2 >= i4) {
                    FrameLayout frameLayout6 = this.LJIILL;
                    if (frameLayout6 != null) {
                        frameLayout6.setVisibility(4);
                    }
                    FrameLayout frameLayout7 = this.LJIILL;
                    if (frameLayout7 != null) {
                        frameLayout7.setAlpha(0.0f);
                    }
                    FrameLayout frameLayout8 = this.LJIILL;
                    if (frameLayout8 != null) {
                        frameLayout8.setTranslationY(0.0f);
                    }
                } else {
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        float f = ((i4 - i2) * 1.0f) / i5;
                        FrameLayout frameLayout9 = this.LJIILL;
                        if (frameLayout9 != null) {
                            frameLayout9.setVisibility(0);
                        }
                        FrameLayout frameLayout10 = this.LJIILL;
                        if (frameLayout10 != null) {
                            frameLayout10.setAlpha(f);
                        }
                    }
                }
            }
        }
        if (Intrinsics.areEqual(this.LJI, ProfileManager.VERSION)) {
            FrameLayout frameLayout11 = this.LJIILL;
            if (frameLayout11 != null) {
                frameLayout11.setVisibility(0);
            }
            FrameLayout frameLayout12 = this.LJIILL;
            if (frameLayout12 != null) {
                frameLayout12.setAlpha(1.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0181  */
    @Override // X.InterfaceC1918360zuZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.locallife.dito.model.BaseDitoModel<?> r8) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207575164k.LIZIZ(com.bytedance.locallife.dito.model.BaseDitoModel):void");
    }

    public C207575164k(boolean z, BaseDitoView ditoView) {
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        this.LIZ = ditoView;
        this.LIZIZ = z;
        this.LJI = "0";
        C1918330zuW.LJI(ditoView.getContext());
        this.LJIIJJI = 50;
        this.LJIILIIL = (int) UIUtils.dip2Px(ditoView.getContext(), 12.0f);
        this.LJIILJJIL = 1;
        this.LJIJJLI = new AObjectS179S0100000_42(this, 0);
    }
}
