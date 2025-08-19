package X;

import O.O;
import Y.AObjectS174S0100000_37;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.interact.HeadUnfoldState;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiDistanceModel;
import com.bytedance.locallife.model.poi.resp.PoiServerAbmap;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageNavigationBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0zua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1918370zua implements InterfaceC1918360zuZ {
    public final BaseDitoView<?> LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public PoiDetail LJIIIIZZ;
    public int LJIIIZ;
    public HeadUnfoldState LJIIJ;
    public final AObjectS174S0100000_37 LJIIJJI;
    public final AObjectS174S0100000_37 LJIIL;

    @Override // X.InterfaceC1918360zuZ
    public final InterfaceC1915310zpe LIZ() {
        return new InterfaceC1915310zpe() { // from class: X.0zts
            @Override // X.InterfaceC1915310zpe
            public final Map<String, Object> LIZ() {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("nav_bar_change_icon_threshold", Integer.valueOf(UIUtils.px2dip(this.LIZ.LIZ.getContext(), this.LIZ.LJI))));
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

    public C1918370zua(PoiQuickPageNavigationBar ditoView) {
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        this.LIZ = ditoView;
        this.LIZIZ = UIUtils.getStatusBarHeight(ditoView.getContext());
        this.LJIIJJI = new AObjectS174S0100000_37(this, 0);
        this.LJIIL = new AObjectS174S0100000_37(this, 1);
    }

    public final void LIZLLL(int i) {
        CustomBottomBehavior customBottomBehavior;
        PoiServerAbmap poiServerAbmap;
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = this.LIZ.getDitoViewModel().a.gW();
        if ((abstractInteractBehaviorGW instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW) != null) {
            PoiDetail poiDetail = this.LJIIIIZZ;
            if ((poiDetail != null && (poiServerAbmap = poiDetail.abMap) != null && poiServerAbmap.getPoiDetailHeadOptV2() == 3) || customBottomBehavior.Q <= C1918330zuW.LJFF(this.LIZ.getContext())) {
                customBottomBehavior.Q = i + C1918330zuW.LJII(this.LIZ.getContext());
                try {
                    final RecyclerView recyclerView = this.LIZ.getDitoViewModel().a.l;
                    if (recyclerView != null) {
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0zub
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                recyclerView.invalidateItemDecorations();
                            }
                        });
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.cat.def.poi146", "notbooff1", "java/lang/Exception", ProfileManager.VERSION);
                    HostServiceUtilsKt.LJIIIIZZ().d("PoiDefaultQuickNaviBarController", O.C("noticeBodyOffset error:", e.getMessage()));
                }
            }
        }
    }

    @Override // X.InterfaceC1918360zuZ
    public final void LIZJ(C1907990zdq scrollMessage) {
        CustomBottomBehavior customBottomBehavior;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar2;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar3;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar4;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar5;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar6;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar7;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar8;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar9;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar10;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar11;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar12;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar13;
        Integer value;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar14;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar15;
        Intrinsics.checkNotNullParameter(scrollMessage, "scrollMessage");
        int i = scrollMessage.LJ;
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = this.LIZ.getDitoViewModel().a.gW();
        if (abstractInteractBehaviorGW instanceof CustomBottomBehavior) {
            customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW;
        } else {
            customBottomBehavior = null;
        }
        if (customBottomBehavior != null && this.LIZ.getDitoViewModel().g.LJJJJZI(1, "poi_use_content_player").getValue() != 0) {
            HeadUnfoldState headUnfoldState = customBottomBehavior.B;
            HeadUnfoldState headUnfoldState2 = HeadUnfoldState.STATE_HEAD_TRANSITION;
            if (headUnfoldState == headUnfoldState2) {
                BaseDitoView<?> baseDitoView = this.LIZ;
                if ((baseDitoView instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar15 = (PoiQuickPageNavigationBar) baseDitoView) != null) {
                    poiQuickPageNavigationBar15.LJJJJLL(0.0f);
                }
                BaseDitoView<?> baseDitoView2 = this.LIZ;
                if ((baseDitoView2 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar14 = (PoiQuickPageNavigationBar) baseDitoView2) != null) {
                    poiQuickPageNavigationBar14.LJJJJJ(0.0f);
                }
                this.LJIIJ = headUnfoldState2;
                return;
            }
            if (this.LJIIJ == headUnfoldState2) {
                int i2 = -i;
                Integer value2 = this.LIZ.getDataCenter().LJJJI().getValue();
                if ((value2 != null && i2 == value2.intValue()) || ((value = this.LIZ.getDataCenter().LJJJIL().getValue()) != null && i2 == value.intValue())) {
                    this.LJIIJ = null;
                } else {
                    return;
                }
            }
            if (customBottomBehavior.f7985X) {
                return;
            }
        }
        int i3 = this.LIZJ;
        if (i <= i3) {
            BaseDitoView<?> baseDitoView3 = this.LIZ;
            if ((baseDitoView3 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar13 = (PoiQuickPageNavigationBar) baseDitoView3) != null) {
                poiQuickPageNavigationBar13.LJJJJLL(0.0f);
            }
        } else {
            int i4 = this.LIZLLL;
            if (i >= i4) {
                BaseDitoView<?> baseDitoView4 = this.LIZ;
                if ((baseDitoView4 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar2 = (PoiQuickPageNavigationBar) baseDitoView4) != null) {
                    poiQuickPageNavigationBar2.LJJJJLL(1.0f);
                }
            } else {
                int i5 = i4 - i3;
                if (i5 > 0) {
                    float f = ((i - i3) * 1.0f) / i5;
                    BaseDitoView<?> baseDitoView5 = this.LIZ;
                    if ((baseDitoView5 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) baseDitoView5) != null) {
                        poiQuickPageNavigationBar.LJJJJLL(f);
                    }
                }
            }
        }
        int i6 = this.LJ;
        if (i <= i6) {
            BaseDitoView<?> baseDitoView6 = this.LIZ;
            if ((baseDitoView6 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar12 = (PoiQuickPageNavigationBar) baseDitoView6) != null) {
                poiQuickPageNavigationBar12.LJJJJJ(0.0f);
            }
        } else {
            int i7 = this.LJFF;
            if (i >= i7) {
                BaseDitoView<?> baseDitoView7 = this.LIZ;
                if ((baseDitoView7 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar4 = (PoiQuickPageNavigationBar) baseDitoView7) != null) {
                    poiQuickPageNavigationBar4.LJJJJJ(1.0f);
                }
            } else {
                int i8 = i7 - i6;
                if (i8 > 0) {
                    float f2 = ((i - i6) * 1.0f) / i8;
                    BaseDitoView<?> baseDitoView8 = this.LIZ;
                    if ((baseDitoView8 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar3 = (PoiQuickPageNavigationBar) baseDitoView8) != null) {
                        poiQuickPageNavigationBar3.LJJJJJ(f2);
                    }
                }
            }
        }
        if (i <= this.LJI) {
            BaseDitoView<?> baseDitoView9 = this.LIZ;
            if ((baseDitoView9 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar11 = (PoiQuickPageNavigationBar) baseDitoView9) != null) {
                poiQuickPageNavigationBar11.LJJJLIIL(false, false);
            }
        } else {
            BaseDitoView<?> baseDitoView10 = this.LIZ;
            if ((baseDitoView10 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar5 = (PoiQuickPageNavigationBar) baseDitoView10) != null) {
                poiQuickPageNavigationBar5.LJJJLIIL(true, false);
            }
        }
        if (this.LJIIIZ < 3 || this.LJII) {
            if (i <= this.LJI) {
                BaseDitoView<?> baseDitoView11 = this.LIZ;
                if ((baseDitoView11 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar9 = (PoiQuickPageNavigationBar) baseDitoView11) != null) {
                    poiQuickPageNavigationBar9.setHeaderIconColor(false);
                }
                if (this.LJIIIZ == 1 || this.LJII) {
                    BaseDitoView<?> baseDitoView12 = this.LIZ;
                    if ((baseDitoView12 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar8 = (PoiQuickPageNavigationBar) baseDitoView12) != null) {
                        poiQuickPageNavigationBar8.LJJJJLI(false);
                    }
                }
            } else {
                BaseDitoView<?> baseDitoView13 = this.LIZ;
                if ((baseDitoView13 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar7 = (PoiQuickPageNavigationBar) baseDitoView13) != null) {
                    poiQuickPageNavigationBar7.setHeaderIconColor(true);
                }
                if (this.LJIIIZ == 1 || this.LJII) {
                    BaseDitoView<?> baseDitoView14 = this.LIZ;
                    if ((baseDitoView14 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar6 = (PoiQuickPageNavigationBar) baseDitoView14) != null) {
                        poiQuickPageNavigationBar6.LJJJJLI(true);
                    }
                }
            }
        }
        BaseDitoView<?> baseDitoView15 = this.LIZ;
        if (!(baseDitoView15 instanceof PoiQuickPageNavigationBar) || (poiQuickPageNavigationBar10 = (PoiQuickPageNavigationBar) baseDitoView15) == null || !Intrinsics.areEqual(poiQuickPageNavigationBar10.getPageLayoutStyle(), ProfileManager.VERSION)) {
            return;
        }
        if (i < 0) {
            int i9 = -i;
            int i10 = this.LIZIZ;
            if (i9 < i10) {
                poiQuickPageNavigationBar10.setTranslationY(i);
                LIZLLL(this.LIZIZ + i);
                return;
            } else {
                poiQuickPageNavigationBar10.setTranslationY(-i10);
                LIZLLL(0);
                return;
            }
        }
        poiQuickPageNavigationBar10.setTranslationY(0.0f);
        LIZLLL(this.LIZIZ);
    }

    @Override // X.InterfaceC1918360zuZ
    public final void LIZIZ(BaseDitoModel<?> baseDitoModel) {
        PoiDetail poiDetail;
        int poiDetailHeadOptV2;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar2;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar3;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar4;
        PoiServerAbmap poiServerAbmap;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar5;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar6;
        AnonymousClass1641 anonymousClass1641;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar7;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar8;
        PoiDistanceModel poiDistanceModelLJFF;
        PoiDistanceModel poiDistanceModelLIZJ;
        PoiDistanceModel poiDistanceModelLIZLLL;
        PoiDistanceModel poiDistanceModelLJ;
        PoiDistanceModel poiDistanceModelLJI;
        AnonymousClass1641 anonymousClass16412;
        PoiServerAbmap poiServerAbmap2;
        if (C1918330zuW.LJI == 0) {
            C1918330zuW.LJIIIIZZ();
        }
        this.LIZJ = -C1918330zuW.LJI;
        this.LIZLLL = -C1918330zuW.LIZ();
        this.LJ = -C1918330zuW.LIZ();
        int i = this.LIZIZ;
        this.LJFF = -i;
        this.LJI = (-(i + C1918330zuW.LJFF(this.LIZ.getContext()))) / 2;
        Object obj = this.LIZ.getDitoViewModel().A.get("poi_detail");
        PoiDistanceModel poiDistanceModelLJI2 = null;
        if (obj instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj;
        } else {
            poiDetail = null;
        }
        this.LJIIIIZZ = poiDetail;
        if (poiDetail != null && (poiServerAbmap2 = poiDetail.abMap) != null) {
            poiDetailHeadOptV2 = poiServerAbmap2.getPoiDetailHeadOptV2();
        } else {
            poiDetailHeadOptV2 = 0;
        }
        this.LJIIIZ = poiDetailHeadOptV2;
        Integer value = this.LIZ.getDataCenter().LJJJI().getValue();
        if (value == null) {
            value = 0;
        }
        int iIntValue = value.intValue();
        if (baseDitoModel instanceof C1909010zfU) {
            if (baseDitoModel != null && (anonymousClass16412 = (AnonymousClass1641) baseDitoModel.LIZJ()) != null) {
                poiDistanceModelLJI2 = anonymousClass16412.LJI();
            }
        } else {
            baseDitoModel = null;
        }
        if (poiDistanceModelLJI2 != null && (anonymousClass1641 = (AnonymousClass1641) baseDitoModel.LIZJ()) != null && anonymousClass1641.LJ() != null) {
            this.LJII = true;
            AnonymousClass1641 anonymousClass16413 = (AnonymousClass1641) baseDitoModel.LIZJ();
            if (anonymousClass16413 != null && (poiDistanceModelLJI = anonymousClass16413.LJI()) != null) {
                this.LIZJ = C1918330zuW.LIZIZ(poiDistanceModelLJI, this.LIZ.getContext());
            }
            AnonymousClass1641 anonymousClass16414 = (AnonymousClass1641) baseDitoModel.LIZJ();
            if (anonymousClass16414 != null && (poiDistanceModelLJ = anonymousClass16414.LJ()) != null) {
                this.LIZLLL = C1918330zuW.LIZIZ(poiDistanceModelLJ, this.LIZ.getContext());
            }
            AnonymousClass1641 anonymousClass16415 = (AnonymousClass1641) baseDitoModel.LIZJ();
            if (anonymousClass16415 != null && (poiDistanceModelLIZLLL = anonymousClass16415.LIZLLL()) != null) {
                this.LJ = C1918330zuW.LIZIZ(poiDistanceModelLIZLLL, this.LIZ.getContext());
            }
            AnonymousClass1641 anonymousClass16416 = (AnonymousClass1641) baseDitoModel.LIZJ();
            if (anonymousClass16416 != null && (poiDistanceModelLIZJ = anonymousClass16416.LIZJ()) != null) {
                this.LJFF = C1918330zuW.LIZIZ(poiDistanceModelLIZJ, this.LIZ.getContext());
            }
            AnonymousClass1641 anonymousClass16417 = (AnonymousClass1641) baseDitoModel.LIZJ();
            if (anonymousClass16417 != null && (poiDistanceModelLJFF = anonymousClass16417.LJFF()) != null) {
                this.LJI = C1918330zuW.LIZIZ(poiDistanceModelLJFF, this.LIZ.getContext());
            }
            BaseDitoView<?> baseDitoView = this.LIZ;
            if ((baseDitoView instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar8 = (PoiQuickPageNavigationBar) baseDitoView) != null) {
                poiQuickPageNavigationBar8.LJJJJL();
            }
            BaseDitoView<?> baseDitoView2 = this.LIZ;
            if ((baseDitoView2 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar7 = (PoiQuickPageNavigationBar) baseDitoView2) != null) {
                poiQuickPageNavigationBar7.setHeaderIconColor(false);
            }
        } else {
            PoiDetail poiDetail2 = this.LJIIIIZZ;
            if (poiDetail2 != null && (poiServerAbmap = poiDetail2.abMap) != null && poiServerAbmap.getHeaderPhotoStyle() == 1 && iIntValue > 0) {
                this.LJI = (-(this.LIZIZ + C1918330zuW.LIZ())) / 2;
                BaseDitoView<?> baseDitoView3 = this.LIZ;
                if ((baseDitoView3 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar6 = (PoiQuickPageNavigationBar) baseDitoView3) != null) {
                    poiQuickPageNavigationBar6.LJJJJL();
                }
                BaseDitoView<?> baseDitoView4 = this.LIZ;
                if ((baseDitoView4 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar5 = (PoiQuickPageNavigationBar) baseDitoView4) != null) {
                    poiQuickPageNavigationBar5.setHeaderIconColor(false);
                }
                this.LIZJ = -iIntValue;
                int i2 = -C1918330zuW.LJFF(this.LIZ.getContext());
                this.LJFF = i2;
                this.LJI = (this.LJ + i2) / 2;
            } else {
                int i3 = this.LJIIIZ;
                if (i3 == 0) {
                    BaseDitoView<?> baseDitoView5 = this.LIZ;
                    if ((baseDitoView5 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar4 = (PoiQuickPageNavigationBar) baseDitoView5) != null) {
                        poiQuickPageNavigationBar4.setHeaderIconColor(false);
                    }
                } else if (i3 == 1) {
                    this.LJI = (-(this.LIZIZ + C1918330zuW.LIZ())) / 2;
                    BaseDitoView<?> baseDitoView6 = this.LIZ;
                    if ((baseDitoView6 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar3 = (PoiQuickPageNavigationBar) baseDitoView6) != null) {
                        poiQuickPageNavigationBar3.LJJJJL();
                    }
                    BaseDitoView<?> baseDitoView7 = this.LIZ;
                    if ((baseDitoView7 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar2 = (PoiQuickPageNavigationBar) baseDitoView7) != null) {
                        poiQuickPageNavigationBar2.setHeaderIconColor(false);
                    }
                } else if (i3 == 3) {
                    this.LJI = -(C1918330zuW.LJFF(this.LIZ.getContext()) + ((int) UIUtils.dip2Px(this.LIZ.getContext(), 30.0f)));
                    Integer value2 = this.LIZ.getDataCenter().LJJJI().getValue();
                    if (value2 == null) {
                        if (C1918330zuW.LJI == 0) {
                            C1918330zuW.LJIIIIZZ();
                        }
                        value2 = Integer.valueOf(C1918330zuW.LJI);
                    }
                    this.LIZJ = -value2.intValue();
                    this.LIZLLL = -C1918330zuW.LJFF(this.LIZ.getContext());
                    Integer value3 = this.LIZ.getDataCenter().LJJJI().getValue();
                    if (value3 == null) {
                        if (C1918330zuW.LJI == 0) {
                            C1918330zuW.LJIIIIZZ();
                        }
                        value3 = Integer.valueOf(C1918330zuW.LJI);
                    }
                    this.LJ = -value3.intValue();
                    this.LJFF = -C1918330zuW.LJFF(this.LIZ.getContext());
                    BaseDitoView<?> baseDitoView8 = this.LIZ;
                    if ((baseDitoView8 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) baseDitoView8) != null) {
                        poiQuickPageNavigationBar.setHeaderIconColor(true);
                    }
                }
            }
        }
        this.LIZ.getDataCenter().LJJJIL().observe(this.LIZ, this.LJIIJJI);
        this.LIZ.getDataCenter().LJJJJI().observe(this.LIZ, this.LJIIL);
    }
}
