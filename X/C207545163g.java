package X;

import O.O;
import Y.AObjectS179S0100000_42;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.ies.ugc.aweme.dito.interact.HeadUnfoldState;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.locallife.model.poi.resp.PoiDistanceModel;
import com.bytedance.locallife.model.poi.resp.PoiServerAbmap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageNavigationBar;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.163g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207545163g implements InterfaceC207541163c {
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
    public final AObjectS179S0100000_42 LJIIJJI;
    public final AObjectS179S0100000_42 LJIIL;

    @Override // X.InterfaceC207541163c
    public final InterfaceC1915360zpj LIZ() {
        return new InterfaceC1915360zpj() { // from class: X.163f
            @Override // X.InterfaceC1915360zpj
            public final Map<String, Object> getGlobalProps() {
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1915360zpj
            public final Map<String, Object> LIZ() {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("nav_bar_change_icon_threshold", Integer.valueOf(UIUtils.px2dip(this.LIZ.LIZ.getContext(), this.LIZ.LJI))));
            }
        };
    }

    public C207545163g(PoiQuickPageNavigationBar ditoView) {
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        this.LIZ = ditoView;
        this.LIZIZ = UIUtils.getStatusBarHeight(ditoView.getContext());
        this.LJIIJJI = new AObjectS179S0100000_42(this, 154);
        this.LJIIL = new AObjectS179S0100000_42(this, 155);
    }

    public final void LIZLLL(int i) {
        CustomBottomBehavior customBottomBehavior;
        PoiServerAbmap poiServerAbmap;
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = this.LIZ.getDitoViewModel().a.dW();
        if ((abstractInteractBehaviorDW instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorDW) != null) {
            PoiDetail poiDetail = this.LJIIIIZZ;
            if ((poiDetail != null && (poiServerAbmap = poiDetail.abMap) != null && poiServerAbmap.getPoiDetailHeadOptV2() == 3) || customBottomBehavior.P <= C1918340zuX.LJ(this.LIZ.getContext())) {
                customBottomBehavior.P = i + C1918340zuX.LJFF(this.LIZ.getContext());
                try {
                    final RecyclerView recyclerView = this.LIZ.getDitoViewModel().a.l;
                    if (recyclerView != null) {
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.163h
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                recyclerView.invalidateItemDecorations();
                            }
                        });
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.cat.def.poi146", "notbooff1", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.d("PoiDefaultQuickNaviBarController", O.C("noticeBodyOffset error:", e.getMessage()));
                }
            }
        }
    }

    @Override // X.InterfaceC207541163c
    public final void LIZIZ(C1909810zgm scrollMessage) {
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
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = this.LIZ.getDitoViewModel().a.dW();
        if (abstractInteractBehaviorDW instanceof CustomBottomBehavior) {
            customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorDW;
        } else {
            customBottomBehavior = null;
        }
        if (customBottomBehavior != null && this.LIZ.getDitoViewModel().g.LJJJJZ(1, "poi_use_content_player").getValue() != 0) {
            HeadUnfoldState headUnfoldState = customBottomBehavior.B;
            HeadUnfoldState headUnfoldState2 = HeadUnfoldState.STATE_HEAD_TRANSITION;
            if (headUnfoldState == headUnfoldState2) {
                BaseDitoView<?> baseDitoView = this.LIZ;
                if ((baseDitoView instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar15 = (PoiQuickPageNavigationBar) baseDitoView) != null) {
                    poiQuickPageNavigationBar15.LJJL(0.0f);
                }
                BaseDitoView<?> baseDitoView2 = this.LIZ;
                if ((baseDitoView2 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar14 = (PoiQuickPageNavigationBar) baseDitoView2) != null) {
                    poiQuickPageNavigationBar14.LJJJLIIL(0.0f);
                }
                this.LJIIJ = headUnfoldState2;
                return;
            }
            if (this.LJIIJ == headUnfoldState2) {
                int i2 = -i;
                Integer value2 = this.LIZ.getDataCenter().LJJJ().getValue();
                if ((value2 != null && i2 == value2.intValue()) || ((value = this.LIZ.getDataCenter().LJJJI().getValue()) != null && i2 == value.intValue())) {
                    this.LJIIJ = null;
                } else {
                    return;
                }
            }
        }
        int i3 = this.LIZJ;
        if (i <= i3) {
            BaseDitoView<?> baseDitoView3 = this.LIZ;
            if ((baseDitoView3 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar13 = (PoiQuickPageNavigationBar) baseDitoView3) != null) {
                poiQuickPageNavigationBar13.LJJL(0.0f);
            }
        } else {
            int i4 = this.LIZLLL;
            if (i >= i4) {
                BaseDitoView<?> baseDitoView4 = this.LIZ;
                if ((baseDitoView4 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar2 = (PoiQuickPageNavigationBar) baseDitoView4) != null) {
                    poiQuickPageNavigationBar2.LJJL(1.0f);
                }
            } else {
                int i5 = i4 - i3;
                if (i5 > 0) {
                    float f = ((i - i3) * 1.0f) / i5;
                    BaseDitoView<?> baseDitoView5 = this.LIZ;
                    if ((baseDitoView5 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) baseDitoView5) != null) {
                        poiQuickPageNavigationBar.LJJL(f);
                    }
                }
            }
        }
        int i6 = this.LJ;
        if (i <= i6) {
            BaseDitoView<?> baseDitoView6 = this.LIZ;
            if ((baseDitoView6 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar12 = (PoiQuickPageNavigationBar) baseDitoView6) != null) {
                poiQuickPageNavigationBar12.LJJJLIIL(0.0f);
            }
        } else {
            int i7 = this.LJFF;
            if (i >= i7) {
                BaseDitoView<?> baseDitoView7 = this.LIZ;
                if ((baseDitoView7 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar4 = (PoiQuickPageNavigationBar) baseDitoView7) != null) {
                    poiQuickPageNavigationBar4.LJJJLIIL(1.0f);
                }
            } else {
                int i8 = i7 - i6;
                if (i8 > 0) {
                    float f2 = ((i - i6) * 1.0f) / i8;
                    BaseDitoView<?> baseDitoView8 = this.LIZ;
                    if ((baseDitoView8 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar3 = (PoiQuickPageNavigationBar) baseDitoView8) != null) {
                        poiQuickPageNavigationBar3.LJJJLIIL(f2);
                    }
                }
            }
        }
        if (i <= this.LJI) {
            BaseDitoView<?> baseDitoView9 = this.LIZ;
            if ((baseDitoView9 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar11 = (PoiQuickPageNavigationBar) baseDitoView9) != null) {
                poiQuickPageNavigationBar11.LJJLIIIJ(false, false);
            }
        } else {
            BaseDitoView<?> baseDitoView10 = this.LIZ;
            if ((baseDitoView10 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar5 = (PoiQuickPageNavigationBar) baseDitoView10) != null) {
                poiQuickPageNavigationBar5.LJJLIIIJ(true, false);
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
                        poiQuickPageNavigationBar8.LJJJZ(false);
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
                        poiQuickPageNavigationBar6.LJJJZ(true);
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

    @Override // X.InterfaceC207541163c
    public final void LIZJ(BaseDitoModel<?> baseDitoModel) {
        PoiDetail poiDetail;
        int poiDetailHeadOptV2;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar2;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar3;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar4;
        PoiServerAbmap poiServerAbmap;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar5;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar6;
        C207564163z c207564163z;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar7;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar8;
        PoiDistanceModel poiDistanceModelLJFF;
        PoiDistanceModel poiDistanceModelLIZJ;
        PoiDistanceModel poiDistanceModelLIZLLL;
        PoiDistanceModel poiDistanceModelLJ;
        PoiDistanceModel poiDistanceModelLJI;
        C207564163z c207564163z2;
        PoiServerAbmap poiServerAbmap2;
        if (C1918340zuX.LJFF == 0) {
            C1918340zuX.LJI();
        }
        this.LIZJ = -C1918340zuX.LJFF;
        this.LIZLLL = -C1918340zuX.LIZ();
        this.LJ = -C1918340zuX.LIZ();
        int i = this.LIZIZ;
        this.LJFF = -i;
        this.LJI = (-(i + C1918340zuX.LJ(this.LIZ.getContext()))) / 2;
        Object obj = this.LIZ.getDitoViewModel().z.get("poi_detail");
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
        Integer value = this.LIZ.getDataCenter().LJJJ().getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        if (baseDitoModel instanceof C1909180zfl) {
            if (baseDitoModel != null && (c207564163z2 = (C207564163z) baseDitoModel.LIZJ()) != null) {
                poiDistanceModelLJI2 = c207564163z2.LJI();
            }
        } else {
            baseDitoModel = null;
        }
        if (poiDistanceModelLJI2 != null && (c207564163z = (C207564163z) baseDitoModel.LIZJ()) != null && c207564163z.LJ() != null) {
            this.LJII = true;
            C207564163z c207564163z3 = (C207564163z) baseDitoModel.LIZJ();
            if (c207564163z3 != null && (poiDistanceModelLJI = c207564163z3.LJI()) != null) {
                this.LIZJ = C1918340zuX.LIZIZ(poiDistanceModelLJI, this.LIZ.getContext());
            }
            C207564163z c207564163z4 = (C207564163z) baseDitoModel.LIZJ();
            if (c207564163z4 != null && (poiDistanceModelLJ = c207564163z4.LJ()) != null) {
                this.LIZLLL = C1918340zuX.LIZIZ(poiDistanceModelLJ, this.LIZ.getContext());
            }
            C207564163z c207564163z5 = (C207564163z) baseDitoModel.LIZJ();
            if (c207564163z5 != null && (poiDistanceModelLIZLLL = c207564163z5.LIZLLL()) != null) {
                this.LJ = C1918340zuX.LIZIZ(poiDistanceModelLIZLLL, this.LIZ.getContext());
            }
            C207564163z c207564163z6 = (C207564163z) baseDitoModel.LIZJ();
            if (c207564163z6 != null && (poiDistanceModelLIZJ = c207564163z6.LIZJ()) != null) {
                this.LJFF = C1918340zuX.LIZIZ(poiDistanceModelLIZJ, this.LIZ.getContext());
            }
            C207564163z c207564163z7 = (C207564163z) baseDitoModel.LIZJ();
            if (c207564163z7 != null && (poiDistanceModelLJFF = c207564163z7.LJFF()) != null) {
                this.LJI = C1918340zuX.LIZIZ(poiDistanceModelLJFF, this.LIZ.getContext());
            }
            BaseDitoView<?> baseDitoView = this.LIZ;
            if ((baseDitoView instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar8 = (PoiQuickPageNavigationBar) baseDitoView) != null) {
                poiQuickPageNavigationBar8.LJJJLZIJ();
            }
            BaseDitoView<?> baseDitoView2 = this.LIZ;
            if ((baseDitoView2 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar7 = (PoiQuickPageNavigationBar) baseDitoView2) != null) {
                poiQuickPageNavigationBar7.setHeaderIconColor(false);
            }
        } else {
            PoiDetail poiDetail2 = this.LJIIIIZZ;
            if (poiDetail2 != null && (poiServerAbmap = poiDetail2.abMap) != null && poiServerAbmap.getHeaderPhotoStyle() == 1 && iIntValue > 0) {
                this.LJI = (-(this.LIZIZ + C1918340zuX.LIZ())) / 2;
                BaseDitoView<?> baseDitoView3 = this.LIZ;
                if ((baseDitoView3 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar6 = (PoiQuickPageNavigationBar) baseDitoView3) != null) {
                    poiQuickPageNavigationBar6.LJJJLZIJ();
                }
                BaseDitoView<?> baseDitoView4 = this.LIZ;
                if ((baseDitoView4 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar5 = (PoiQuickPageNavigationBar) baseDitoView4) != null) {
                    poiQuickPageNavigationBar5.setHeaderIconColor(false);
                }
                this.LIZJ = -iIntValue;
                int i2 = -C1918340zuX.LJ(this.LIZ.getContext());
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
                    this.LJI = (-(this.LIZIZ + C1918340zuX.LIZ())) / 2;
                    BaseDitoView<?> baseDitoView6 = this.LIZ;
                    if ((baseDitoView6 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar3 = (PoiQuickPageNavigationBar) baseDitoView6) != null) {
                        poiQuickPageNavigationBar3.LJJJLZIJ();
                    }
                    BaseDitoView<?> baseDitoView7 = this.LIZ;
                    if ((baseDitoView7 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar2 = (PoiQuickPageNavigationBar) baseDitoView7) != null) {
                        poiQuickPageNavigationBar2.setHeaderIconColor(false);
                    }
                } else if (i3 == 3) {
                    this.LJI = -(C1918340zuX.LJ(this.LIZ.getContext()) + ((int) UIUtils.dip2Px(this.LIZ.getContext(), 30.0f)));
                    Integer value2 = this.LIZ.getDataCenter().LJJJ().getValue();
                    if (value2 != null) {
                        iIntValue2 = value2.intValue();
                    } else {
                        if (C1918340zuX.LJFF == 0) {
                            C1918340zuX.LJI();
                        }
                        iIntValue2 = C1918340zuX.LJFF;
                    }
                    this.LIZJ = -iIntValue2;
                    this.LIZLLL = -C1918340zuX.LJ(this.LIZ.getContext());
                    Integer value3 = this.LIZ.getDataCenter().LJJJ().getValue();
                    if (value3 != null) {
                        iIntValue3 = value3.intValue();
                    } else {
                        if (C1918340zuX.LJFF == 0) {
                            C1918340zuX.LJI();
                        }
                        iIntValue3 = C1918340zuX.LJFF;
                    }
                    this.LJ = -iIntValue3;
                    this.LJFF = -C1918340zuX.LJ(this.LIZ.getContext());
                    BaseDitoView<?> baseDitoView8 = this.LIZ;
                    if ((baseDitoView8 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) baseDitoView8) != null) {
                        poiQuickPageNavigationBar.setHeaderIconColor(true);
                    }
                }
            }
        }
        this.LIZ.getDataCenter().LJJJI().observe(this.LIZ, this.LJIIJJI);
        this.LIZ.getDataCenter().LJJJJ().observe(this.LIZ, this.LJIIL);
    }
}
