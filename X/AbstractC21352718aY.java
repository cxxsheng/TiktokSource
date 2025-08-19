package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18aY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21352718aY {
    public final long LIZ = 260;
    public final long LIZIZ = 430;
    public final boolean LIZJ = true;

    public abstract String LJ();

    public abstract boolean LJFF(C18Y5 c18y5);

    public void LJII(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
    }

    public abstract boolean LJIIIIZZ(C18Y5 c18y5);

    public long LIZIZ() {
        return this.LIZ;
    }

    public long LIZJ() {
        return this.LIZIZ;
    }

    public boolean LIZLLL() {
        return this.LIZJ;
    }

    public boolean LJIIIZ(C18Y5 styleContext) {
        C1673830tYA<C21401418iP> c1673830tYA;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        styleContext.LJFF.LIZLLL = LJ();
        InterfaceC21376618eP interfaceC21376618ePLJIILL = SplashAdServices.getSplashServiceV2().LJIILL();
        if (interfaceC21376618ePLJIILL != null && interfaceC21376618ePLJIILL.LJIJJ()) {
            SplashAdLogger.TRANSIT.i(LJ(), "keepCleanMode");
            AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(styleContext.LJ);
            if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.e) != null) {
                c1673830tYA.setValue(new C21401418iP(true, "loki_jsb", false));
            }
        } else {
            SplashAdLogger.TRANSIT.i(LJ(), "not keepCleanMode");
        }
        if (!LJFF(styleContext)) {
            InterfaceC21352818aZ transitListener = styleContext.LIZ.getTransitListener();
            if (transitListener != null) {
                transitListener.LIZ(260L, 430L, true);
            }
            LIZ(styleContext, 21500, "invalid", true);
            return false;
        }
        boolean zLJIIIIZZ = LJIIIIZZ(styleContext);
        SplashAdLogger splashAdLogger = SplashAdLogger.TRANSIT;
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSuccess: ");
        sb.append(zLJIIIIZZ);
        splashAdLogger.i(strLJ, StringBuilderCache.release(sb));
        if (zLJIIIIZZ) {
            InterfaceC21352818aZ transitListener2 = styleContext.LIZ.getTransitListener();
            if (transitListener2 != null) {
                transitListener2.LIZ(LIZIZ(), LIZJ(), LIZLLL());
            }
        } else {
            InterfaceC21352818aZ transitListener3 = styleContext.LIZ.getTransitListener();
            if (transitListener3 != null) {
                transitListener3.LIZ(260L, 430L, true);
                return zLJIIIIZZ;
            }
        }
        return zLJIIIIZZ;
    }

    public static void LJI(C18Y5 styleContext, boolean z) {
        C1673720tXz c1673720tXz;
        QArchLiveData<Pair<String, JSONObject>> qArchLiveData;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        C21350318aA c21350318aALIZ = styleContext.LJI.LIZ();
        Fragment feedItemFragment = styleContext.LJ;
        c21350318aALIZ.getClass();
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(feedItemFragment, null, true);
        if (viewModelProviderLIZ != null && (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) != null && (qArchLiveData = c1673720tXz.c) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("transition", z);
            qArchLiveData.setValue(new Pair<>("showLynxComponent", jSONObject));
        }
    }

    public void LIZ(final C18Y5 styleContext, int i, String str, final boolean z) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        C21388618gL c21388618gL = (C21388618gL) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(styleContext.LIZ, R.id.yqh);
        if (c21388618gL != null) {
            c21388618gL.LIZLLL();
        }
        styleContext.LIZ.animate().alpha(0.0f).setDuration(430L).setListener(new AnimatorListenerAdapter() { // from class: X.08iR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (z) {
                    AbstractC21352718aY abstractC21352718aY = this;
                    C18Y5 c18y5 = styleContext;
                    abstractC21352718aY.getClass();
                    AbstractC21352718aY.LJI(c18y5, false);
                }
            }
        }).start();
        SplashAdLogger splashAdLogger = SplashAdLogger.TRANSIT;
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fallback: ");
        sb.append(str);
        splashAdLogger.i(strLJ, StringBuilderCache.release(sb));
        styleContext.LJFF.LJII = i;
    }
}
