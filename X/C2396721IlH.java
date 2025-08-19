package X;

import android.os.Build;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScalingScaleToNon0Ab;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.SurfaceScalingOptSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IlH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396721IlH extends AbstractC2396701IlF {
    public final View LJIJJLI;
    public final View LJIL;
    public float LJJ;
    public int LJJI;
    public boolean LJJIFFI;

    @Override // X.AbstractC2396701IlF
    public final void LJII() {
        super.LJII();
        this.LJJ = 0.0f;
        this.LJJIFFI = true;
    }

    @Override // X.AbstractC2396701IlF
    public final void LJIIJ() {
        View view = this.LJIILLIIL;
        if (view != null) {
            view.clearAnimation();
        }
        LJII();
    }

    @Override // X.InterfaceC2396641Il9
    public final void LIZ() {
        this.LJI = false;
        this.LJFF = 0.0f;
        this.LJII = 0;
        this.LJIILJJIL = 2.14748365E9f;
        this.LJJIFFI = true;
        this.LJIIIIZZ = 0.0f;
    }

    public final FeedItemFragmentVM LJIIL() {
        C1025120cfr c1025120cfr;
        try {
            VideoItemParams videoItemParams = this.LJIJ;
            if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
                return (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.gen15.vid195", "gfeitvm", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.AbstractC2396701IlF
    public final void LJIIIZ() throws NoSuchMethodException, SecurityException {
        String aid;
        View view;
        PanelType panelType;
        MutableLiveData<C21588719Uc> mutableLiveData;
        MutableLiveData<C21588719Uc> mutableLiveData2;
        Aweme aweme;
        super.LJIIIZ();
        VideoItemParams videoItemParams = this.LJIJ;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume commentCurrentHeight = ");
        sb.append(this.LIZJ);
        sb.append(", commentTotalHeight = ");
        sb.append(this.LJIIL);
        sb.append("isVideoTopPosition = ");
        sb.append(this.LJI);
        sb.append(", videoCurrentPosition = ");
        sb.append(this.LJFF);
        C19MZ.LIZ(aid, StringBuilderCache.release(sb));
        if (this.LIZJ == 0.0f && this.LJI) {
            C21588719Uc c21588719Uc = this.LJIJJ;
            if (c21588719Uc == null || (panelType = c21588719Uc.LIZJ) == null) {
                panelType = PanelType.UNKNOWN;
            }
            C21588719Uc c21588719Uc2 = new C21588719Uc(0.0f, 0.0f, panelType);
            c21588719Uc2.LIZ = 0.0f;
            c21588719Uc2.LIZIZ = this.LJIIL;
            c21588719Uc2.LJIIIIZZ = 0.0f;
            c21588719Uc2.LIZLLL = C14HE.LJIJ;
            if (c21588719Uc2.LJII) {
                FeedItemFragmentVM feedItemFragmentVMLJIIL = LJIIL();
                if (feedItemFragmentVMLJIIL != null && (mutableLiveData2 = feedItemFragmentVMLJIIL.f5) != null) {
                    mutableLiveData2.setValue(c21588719Uc2);
                }
            } else {
                FeedItemFragmentVM feedItemFragmentVMLJIIL2 = LJIIL();
                if (feedItemFragmentVMLJIIL2 != null && (mutableLiveData = feedItemFragmentVMLJIIL2.f5) != null) {
                    mutableLiveData.postValue(c21588719Uc2);
                }
            }
        }
        if (SurfaceScalingOptSettings.LIZ() && (view = this.LJIILLIIL) != null && this.LIZJ != 0.0f && (view instanceof C0ZR5)) {
            C0ZR5 c0zr5 = (C0ZR5) view;
            if (c0zr5.getWidth() > ScreenUtils.getScreenWidth()) {
                c0zr5.LIZLLL();
            }
        }
    }

    public static float LJIIJJI(float f) {
        if (!((Boolean) VideoScalingScaleToNon0Ab.LIZ.getValue()).booleanValue() || f != 0.0f || Build.VERSION.SDK_INT < 35) {
            return f;
        }
        return 0.001f;
    }

    @Override // X.InterfaceC2396641Il9
    public final void LIZJ(C21589719Um transYAnimParams) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(transYAnimParams, "transYAnimParams");
        boolean z = true;
        this.LIZIZ = true;
        float fLJI = transYAnimParams.LIZ;
        if (fLJI <= transYAnimParams.LIZIZ) {
            z = false;
        }
        this.LJIIJJI = z;
        if (z) {
            if (transYAnimParams.LIZLLL == PanelType.COMMENT) {
                fLJI = AbstractC2396701IlF.LJI();
            }
            this.LJIIL = fLJI;
        }
        if (transYAnimParams.LIZJ > 0) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().getExperimentService().getClass();
            if (!C1058120dX5.LIZIZ() && transYAnimParams.LIZLLL == PanelType.COMMENT) {
                this.LJIIL = AbstractC2396701IlF.LJI() + transYAnimParams.LIZJ;
            }
        }
        VideoItemParams videoItemParams = this.LJIJ;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("panelTransYStart: isUp = ");
        sb.append(this.LJIIJJI);
        sb.append(", panelTotalHeight = ");
        sb.append(this.LJIIL);
        sb.append(", panelType = ");
        sb.append(transYAnimParams.LIZLLL);
        C19MZ.LIZ(aid, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0362 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x038e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03ed A[PHI: r1
      0x03ed: PHI (r1v43 float) = (r1v42 float), (r1v50 float) binds: [B:170:0x0305, B:209:0x03eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:365:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC2396641Il9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final X.C21588719Uc r43) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 1736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2396721IlH.LIZIZ(X.19Uc):void");
    }

    public C2396721IlH(View mRootView, View view) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.LJIJJLI = mRootView;
        this.LJIL = view;
        this.LJJIFFI = true;
    }

    public final ScaleAnimation LJIILIIL(float f, float f2, float f3) {
        float fLJIIJJI = LJIIJJI(this.LJII / f);
        float fLJIIJJI2 = LJIIJJI(f2 / f);
        C1240990iI2 c1240990iI2 = C1240990iI2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scale from ");
        sb.append(fLJIIJJI);
        sb.append(" to ");
        sb.append(fLJIIJJI2);
        c1240990iI2.i("manualAnim", StringBuilderCache.release(sb));
        return new ScaleAnimation(fLJIIJJI, fLJIIJJI2, fLJIIJJI, fLJIIJJI2, 1, 0.5f, 1, f3);
    }

    public final TranslateAnimation LJIILL(boolean z, double d, boolean z2) {
        float f;
        if (z) {
            float f2 = this.LJFF;
            float f3 = -((float) d);
            C1240990iI2 c1240990iI2 = C1240990iI2.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("animUp: transY from ");
            sb.append(f2);
            sb.append(" to ");
            sb.append(f3);
            c1240990iI2.i("translationAnim", StringBuilderCache.release(sb));
            return new TranslateAnimation(0.0f, 0.0f, f2, f3);
        }
        float f4 = this.LJFF;
        if (z2) {
            f = -((float) d);
        } else {
            f = 0.0f;
        }
        C1240990iI2 c1240990iI22 = C1240990iI2.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("animDown, transY from ");
        sb2.append(f4);
        sb2.append(" to ");
        sb2.append(f);
        c1240990iI22.i("translationAnim", StringBuilderCache.release(sb2));
        return new TranslateAnimation(0.0f, 0.0f, f4, f);
    }

    public final ScaleAnimation LJIILJJIL(double d, double d2, boolean z, float f, int i, boolean z2) {
        int i2 = i;
        double d3 = ((d - d2) / 2) + d2;
        float f2 = i2;
        if (z) {
            float f3 = this.LJII / f2;
            float fLJIIJJI = LJIIJJI(f / f2);
            C1240990iI2 c1240990iI2 = C1240990iI2.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("animUp: scale from ");
            sb.append(f3);
            sb.append(" to ");
            sb.append(fLJIIJJI);
            c1240990iI2.i("ScaleAnim", StringBuilderCache.release(sb));
            return new ScaleAnimation(f3, fLJIIJJI, f3, fLJIIJJI, 1, 0.5f, 1, (float) d3);
        }
        if (z2) {
            if (this.LJJI == 0) {
                this.LJJI = this.LIZLLL;
            }
            i2 = this.LJJI;
        }
        float fLJIIJJI2 = LJIIJJI(this.LJII / f2);
        float f4 = i2 / f2;
        C1240990iI2 c1240990iI22 = C1240990iI2.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("animDown: scale from ");
        sb2.append(fLJIIJJI2);
        sb2.append(" to ");
        sb2.append(f4);
        c1240990iI22.i("ScaleAnim", StringBuilderCache.release(sb2));
        return new ScaleAnimation(fLJIIJJI2, f4, fLJIIJJI2, f4, 1, 0.5f, 1, (float) d3);
    }
}
