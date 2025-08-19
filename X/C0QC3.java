package X;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdkapi.depend.model.broadcast.IPreviewCameraSizeAndLocationController;
import com.bytedance.android.livesdkapi.depend.model.broadcast.IPreviewLayoutVisibilityChangeListener;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0QC3, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QC3 implements IPreviewCameraSizeAndLocationController, IPreviewLayoutVisibilityChangeListener {
    public static boolean LJIJI;
    public final InterfaceC639670OwE LIZ;
    public final InterfaceC672850QKq LIZIZ;
    public final IFocusContext LIZJ;
    public final View LIZLLL;
    public final boolean LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public Pair<Integer, Integer> LJIILLIIL;
    public Pair<Integer, Integer> LJIIZILJ;
    public Pair<Integer, Integer> LJIJ;

    public final void LIZLLL() {
        Pair<Integer, Integer> pair = this.LJIIZILJ;
        if (pair != null) {
            Pair<Integer, Integer> pair2 = this.LJIJ;
            if (pair2 != null && pair2.getFirst().intValue() == pair.getFirst().intValue() && pair2.getSecond().intValue() == pair.getSecond().intValue()) {
                ALogger.i("anchor_resolution", "reStoreOldPreviewResolution equal");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reStoreOldPreviewResolution :");
            sb.append(pair);
            ALogger.i("anchor_resolution", StringBuilderCache.release(sb));
            InterfaceC639670OwE interfaceC639670OwE = this.LIZ;
            if (interfaceC639670OwE != null) {
                interfaceC639670OwE.LLZILL(pair.getFirst().intValue(), pair.getSecond().intValue());
            }
            this.LJIJ = pair;
        }
    }

    public final boolean LIZJ(boolean z) {
        if (this.LJIILIIL && this.LIZ != null) {
            if (this.LJIILL && z) {
                return true;
            }
            if (this.LJIILJJIL) {
                LIZ(this, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, true, false, z, 128);
                if (!z) {
                    LJ(null);
                    IFocusContext iFocusContext = this.LIZJ;
                    if (iFocusContext != null) {
                        iFocusContext.setEnable(true);
                    }
                }
                this.LJIILJJIL = false;
                LJIJI = false;
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.IPreviewLayoutVisibilityChangeListener
    public final void onLiveLayoutShow(boolean z) {
        if (this.LJIILIIL && this.LIZ != null && this.LJIILJJIL) {
            LJ(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08657b));
            LIZ(this, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, false, z, false, 256);
        }
    }

    public final void LJ(Drawable drawable) {
        View view;
        View viewG;
        ViewParent parent;
        View viewG2;
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        Object parent2 = null;
        View view2 = null;
        parent2 = null;
        if (NewStartLiveFragmentConfig.LIZ(null)) {
            InterfaceC639670OwE interfaceC639670OwE = this.LIZ;
            if (interfaceC639670OwE != null && (viewG2 = interfaceC639670OwE.G()) != null) {
                parent = viewG2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
                view2.setBackground(drawable);
            }
            if (drawable == null) {
                if (C1559805wv.LIZ.getValue().booleanValue() && this.LJ) {
                    if (view2 != null) {
                        LayoutParamExtensionsKt.LJIILJJIL(0, view2);
                        return;
                    }
                    return;
                } else {
                    if (view2 == null) {
                        return;
                    }
                    LayoutParamExtensionsKt.LJIILJJIL(UIUtils.getStatusBarHeight(view2.getContext()), view2);
                    return;
                }
            }
            if (view2 == null) {
                return;
            }
            LayoutParamExtensionsKt.LJIILJJIL(0, view2);
            return;
        }
        InterfaceC639670OwE interfaceC639670OwE2 = this.LIZ;
        if (interfaceC639670OwE2 != null && (viewG = interfaceC639670OwE2.G()) != null) {
            parent2 = viewG.getParent();
        }
        if ((parent2 instanceof ViewGroup) && (view = (View) parent2) != null) {
            view.setBackground(drawable);
        }
    }

    public final void LIZIZ(int i) {
        Pair<Integer, Integer> pair;
        if (i != 1) {
            if (i == 2) {
                AnchorVideoResolutionManager.LIZ.getClass();
                pair = AnchorVideoResolutionManager.LJIIJJI(false);
                if (pair == null) {
                    return;
                }
            } else {
                return;
            }
        } else {
            AnchorVideoResolutionManager.LIZ.getClass();
            Map<String, Pair<Integer, Integer>> map = AnchorVideoResolutionManager.LIZIZ;
            boolean zContainsKey = map.containsKey(AnchorVideoResolutionManager.LJII);
            Integer numValueOf = Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H);
            Integer numValueOf2 = Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W);
            if (!zContainsKey || (pair = map.get(AnchorVideoResolutionManager.LJII)) == null) {
                pair = new Pair<>(numValueOf2, numValueOf);
            }
        }
        Pair<Integer, Integer> pair2 = this.LJIJ;
        if (pair2 != null && pair2.getFirst().intValue() == pair.getFirst().intValue() && pair2.getSecond().intValue() == pair.getSecond().intValue()) {
            ALogger.i("anchor_resolution", "changePreviewSize equal");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changePreviewSize :");
        sb.append(pair);
        ALogger.i("anchor_resolution", StringBuilderCache.release(sb));
        InterfaceC639670OwE interfaceC639670OwE = this.LIZ;
        if (interfaceC639670OwE != null) {
            interfaceC639670OwE.LLZILL(pair.getFirst().intValue(), pair.getSecond().intValue());
        }
        this.LJIJ = pair;
    }

    public C0QC3(InterfaceC639670OwE interfaceC639670OwE, InterfaceC672850QKq interfaceC672850QKq, IFocusContext iFocusContext, View view, boolean z) {
        this.LIZ = interfaceC639670OwE;
        this.LIZIZ = interfaceC672850QKq;
        this.LIZJ = iFocusContext;
        this.LIZLLL = view;
        this.LJ = z;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.IPreviewCameraSizeAndLocationController
    public final boolean setPreviewSizeAndLocation(int i, int i2, int i3, int i4, boolean z) {
        View viewG;
        boolean z2;
        View rootView;
        InterfaceC639670OwE interfaceC639670OwE = this.LIZ;
        if (interfaceC639670OwE == null) {
            return false;
        }
        if (!this.LJIILIIL) {
            if (!this.LJIILJJIL) {
                Point pointLJIILJJIL = null;
                if (this.LJ) {
                    View view = this.LIZLLL;
                    if (view != null && (rootView = view.getRootView()) != null) {
                        viewG = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ult);
                    } else {
                        viewG = null;
                    }
                } else {
                    viewG = interfaceC639670OwE.G();
                }
                if (this.LJ) {
                    pointLJIILJJIL = new Point(OpenOptimizeTakePhotoMaxW.OPTION_W, 1080);
                } else {
                    InterfaceC639670OwE interfaceC639670OwE2 = this.LIZ;
                    if (interfaceC639670OwE2 != null) {
                        pointLJIILJJIL = interfaceC639670OwE2.LJIILJJIL();
                    }
                }
                if (viewG == null || ((!(viewG.getParent() instanceof FrameLayout) && !(viewG.getParent() instanceof RelativeLayout)) || viewG.getHeight() == 0 || viewG.getWidth() == 0)) {
                    z2 = false;
                } else {
                    this.LJI = viewG.getHeight();
                    this.LJFF = viewG.getWidth();
                    this.LJII = viewG.getLeft();
                    this.LJIIIIZZ = viewG.getTop();
                    z2 = true;
                }
                if (pointLJIILJJIL == null) {
                    z2 = false;
                }
                this.LJIILIIL = z2;
            }
            if (!this.LJIILIIL) {
                return false;
            }
        }
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        this.LJIIJJI = i3;
        this.LJIIL = i4;
        LJ(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08657b));
        LIZ(this, i, i2, i3, i4, false, z, false, 256);
        this.LJIILJJIL = true;
        LJIJI = true;
        return true;
    }

    public static void LIZ(C0QC3 c0qc3, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, int i5) {
        IFocusContext iFocusContext;
        List<Point> listLLD;
        if ((i5 & 64) != 0) {
            z = false;
        }
        if ((i5 & 128) != 0) {
            z2 = false;
        }
        if ((i5 & 256) != 0) {
            z3 = false;
        }
        InterfaceC639670OwE interfaceC639670OwE = c0qc3.LIZ;
        String str = ProfileManager.VERSION;
        if (interfaceC639670OwE != null) {
            View viewG = interfaceC639670OwE.G();
            if (!z3 && viewG != null) {
                if (viewG.getParent() instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
                    layoutParams.topMargin = i4;
                    layoutParams.leftMargin = i3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewG, layoutParams);
                } else if (viewG.getParent() instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i, i2);
                    layoutParams2.topMargin = i4;
                    layoutParams2.leftMargin = i3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewG, layoutParams2);
                }
            }
            if (z2) {
                AnchorVideoResolutionManager.LIZ.getClass();
                List listLJIIIIZZ = AnchorVideoResolutionManager.LJIIIIZZ();
                if (listLJIIIIZZ == null || listLJIIIIZZ.isEmpty()) {
                    ALogger.i("anchor_resolution", "ve not have capture resolution");
                    InterfaceC639670OwE interfaceC639670OwE2 = c0qc3.LIZ;
                    if (interfaceC639670OwE2 != null && (listLLD = interfaceC639670OwE2.LLD()) != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLD, 10));
                        for (Point point : listLLD) {
                            arrayList.add(new Pair(Integer.valueOf(point.y), Integer.valueOf(point.x)));
                        }
                        AnchorVideoResolutionManager.LIZ.getClass();
                        AnchorVideoResolutionManager.LJJI(arrayList);
                    }
                }
                AnchorVideoResolutionManager.LIZ.getClass();
                Pair pairLJII = AnchorVideoResolutionManager.LJII();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ve finalResolution is ");
                sb.append(pairLJII);
                ALogger.i("anchor_resolution", StringBuilderCache.release(sb));
                Pair pairLJII2 = AnchorVideoResolutionManager.LJII();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("choose resolution is :");
                sb2.append(pairLJII2);
                ALogger.i("anchor_resolution", StringBuilderCache.release(sb2));
                interfaceC639670OwE.LLZILL(((Number) pairLJII2.getFirst()).intValue(), ((Number) pairLJII2.getSecond()).intValue());
                if (!c0qc3.LJIILL) {
                    try {
                        Point pointLLIILZL = interfaceC639670OwE.LLIILZL();
                        int i6 = pointLLIILZL.x;
                        if (i6 != 0) {
                            c0qc3.LJIILLIIL = new Pair<>(Integer.valueOf(i6), Integer.valueOf(pointLLIILZL.y));
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("previewResolution resolution is :");
                        sb3.append(pointLLIILZL);
                        ALogger.i("anchor_resolution", StringBuilderCache.release(sb3));
                        c0qc3.LJIILL = true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.pre187", "app1pre4con", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("anchor_resolution", e);
                    }
                }
            } else if (c0qc3.LJIILL) {
                Pair<Integer, Integer> pair = c0qc3.LJIILLIIL;
                if (pair != null) {
                    if (pair.getFirst().intValue() > pair.getSecond().intValue()) {
                        pair = new Pair<>(pair.getSecond(), pair.getFirst());
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("revert to oldPreviewResolution :");
                    sb4.append(pair);
                    ALogger.i("anchor_resolution", StringBuilderCache.release(sb4));
                    InterfaceC639670OwE interfaceC639670OwE3 = c0qc3.LIZ;
                    if (interfaceC639670OwE3 != null) {
                        interfaceC639670OwE3.LLZILL(pair.getFirst().intValue(), pair.getSecond().intValue());
                    }
                    c0qc3.LJIJ = pair;
                }
                c0qc3.LJIILL = false;
            }
            interfaceC639670OwE.setPreviewSize(i, i2);
        }
        if (!z2 && (iFocusContext = c0qc3.LIZJ) != null) {
            iFocusContext.setEnable(false);
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_PREVIEW_CHANGE_SIZE_AND_LOCATION, null, null, null);
        if (!z) {
            str = "0";
        }
        c944660aa5LIZJ.LJIIIIZZ(str, "reset");
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
