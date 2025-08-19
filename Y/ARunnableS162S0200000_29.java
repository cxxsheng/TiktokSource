package Y;

import X.C1367150lZW;
import X.C1374850llw;
import X.C1375580ln7;
import X.C1377120lpb;
import X.C1381530lwi;
import X.C1381540lwj;
import X.C1381620lwr;
import X.C1381630lws;
import X.C1381640lwt;
import X.C291750BOw;
import X.C679360Qe3;
import X.InterpolatorC1392700mEj;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.xelement.LynxScrollView;
import com.ss.android.ugc.aweme.face2face.easteregg.CommentEasterEggView;
import com.ss.android.ugc.aweme.face2face.event.Face2FaceAdvertisementActivityInfo;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class ARunnableS162S0200000_29 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS162S0200000_29 aRunnableS162S0200000_29) {
        C1367150lZW c1367150lZW = (C1367150lZW) aRunnableS162S0200000_29.l0;
        c1367150lZW.c.selectTab((C1374850llw) aRunnableS162S0200000_29.l1);
    }

    public static final void run$0(ARunnableS162S0200000_29 aRunnableS162S0200000_29) {
        LynxScrollView this$0 = (LynxScrollView) aRunnableS162S0200000_29.l0;
        Ref.IntRef offset = (Ref.IntRef) aRunnableS162S0200000_29.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(offset, "$offset");
        this$0.scrollToOffsetInner(offset.element);
    }

    public static final void run$1(ARunnableS162S0200000_29 aRunnableS162S0200000_29) {
        C291750BOw c291750BOw = (C291750BOw) aRunnableS162S0200000_29.l0;
        View view = (View) aRunnableS162S0200000_29.l1;
        c291750BOw.getClass();
        c291750BOw.smoothScrollTo((view.getLeft() - (c291750BOw.getWidth() / 2)) - ((int) UIUtils.dip2Px(view.getContext(), 16)), 0);
    }

    public static final void run$4(ARunnableS162S0200000_29 aRunnableS162S0200000_29) {
        final C1375580ln7 c1375580ln7 = (C1375580ln7) aRunnableS162S0200000_29.l0;
        final ITransition iTransition = (ITransition) aRunnableS162S0200000_29.l1;
        if (c1375580ln7.LIZIZ.indexOfChild(c1375580ln7.LIZLLL) != -1 && ViewCompat.isAttachedToWindow(c1375580ln7.LIZLLL)) {
            c1375580ln7.LIZ.LIZIZ();
            c1375580ln7.LIZIZ();
            iTransition.LIZIZ();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(490);
            duration.setInterpolator(new InterpolatorC1392700mEj());
            duration.addUpdateListener(new AUListenerS24S0201000_29(iTransition, c1375580ln7.LIZJ.getMeasuredHeight(), c1375580ln7, 2));
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0ln9
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (!ViewCompat.isAttachedToWindow(c1375580ln7.LIZLLL)) {
                        return;
                    }
                    c1375580ln7.LIZ.onShowEnd();
                    c1375580ln7.getClass();
                    iTransition.onShowEnd();
                }
            });
            duration.start();
        }
    }

    public static final void run$2(ARunnableS162S0200000_29 aRunnableS162S0200000_29) {
        C1381540lwj c1381540lwjLIZ;
        C1381620lwr c1381620lwrLJJLJLI;
        C1377120lpb c1377120lpb = (C1377120lpb) aRunnableS162S0200000_29.l0;
        View view = (View) aRunnableS162S0200000_29.l1;
        C1381640lwt c1381640lwt = c1377120lpb.g;
        if (c1381640lwt != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            c1381640lwt.e = width;
            c1381640lwt.f = height;
            c1381640lwt.g = height;
            CommentEasterEggView commentEasterEggView = c1381640lwt.d;
            if (commentEasterEggView != null) {
                ViewGroup.LayoutParams layoutParams = commentEasterEggView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.height = height;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(commentEasterEggView, layoutParams2);
            }
            Face2FaceAdvertisementActivityInfo face2FaceAdvertisementActivityInfo = C679360Qe3.LIZ;
            if (c1377120lpb.getActivity() != null && face2FaceAdvertisementActivityInfo != null && face2FaceAdvertisementActivityInfo.LJJLL() == 1) {
                if (face2FaceAdvertisementActivityInfo.LJJZ() != null) {
                    List<String> imageUrls = face2FaceAdvertisementActivityInfo.LJJZ();
                    Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
                    if (!imageUrls.isEmpty()) {
                        for (String str : imageUrls) {
                            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                            Intrinsics.checkNotNullExpressionValue(iIMServiceCreateIIMServicebyMonsterPlugin, "getService(...)");
                            c1381640lwt.i.add(iIMServiceCreateIIMServicebyMonsterPlugin.getUtilService().LJIILLIIL(str));
                        }
                    }
                }
                List<String> listLJLI = face2FaceAdvertisementActivityInfo.LJLI();
                if (listLJLI != null && !CollectionUtils.isEmpty(listLJLI)) {
                    Face2FaceAdvertisementActivityInfo face2FaceAdvertisementActivityInfo2 = C679360Qe3.LIZ;
                    if (face2FaceAdvertisementActivityInfo2 != null && face2FaceAdvertisementActivityInfo2.LJJLJLI() != null && (c1381620lwrLJJLJLI = C679360Qe3.LIZ.LJJLJLI()) != null) {
                        c1377120lpb.l = c1381620lwrLJJLJLI.LJI().intValue();
                        c1377120lpb.n.clear();
                        c1377120lpb.n = c1381620lwrLJJLJLI.LJII();
                        c1377120lpb.o.clear();
                        c1377120lpb.o = c1381620lwrLJJLJLI.LJ();
                        c1377120lpb.p.clear();
                        c1377120lpb.p = c1381620lwrLJJLJLI.LJFF();
                        c1377120lpb.q.clear();
                        c1377120lpb.q = c1381620lwrLJJLJLI.LIZJ();
                        c1377120lpb.r.clear();
                        c1377120lpb.r = c1381620lwrLJJLJLI.LIZLLL();
                        c1377120lpb.s.clear();
                        c1377120lpb.s = c1381620lwrLJJLJLI.LIZ();
                        c1377120lpb.f3285t = c1381620lwrLJJLJLI.LIZIZ();
                    }
                    C1381530lwi c1381530lwi = new C1381530lwi();
                    c1381530lwi.LIZIZ = Integer.valueOf(c1377120lpb.l);
                    c1381530lwi.LIZ = listLJLI;
                    c1381530lwi.LIZJ = new Pair<>(Integer.valueOf(c1377120lpb.n.get(0).intValue()), Integer.valueOf(c1377120lpb.n.get(1).intValue()));
                    c1381530lwi.LIZLLL = Long.valueOf(c1377120lpb.f3284m);
                    c1381530lwi.LJ = new Pair<>(Integer.valueOf(c1377120lpb.o.get(0).intValue()), Integer.valueOf(c1377120lpb.o.get(1).intValue()));
                    c1381530lwi.LJFF = new Pair<>(Float.valueOf(c1377120lpb.p.get(0).floatValue()), Float.valueOf(c1377120lpb.p.get(1).floatValue()));
                    c1381530lwi.LJI = new C1381630lws(c1377120lpb.q.get(0).floatValue(), c1377120lpb.q.get(1).floatValue(), c1377120lpb.q.get(2).floatValue(), c1377120lpb.q.get(3).floatValue());
                    c1381530lwi.LJII = new Pair<>(Integer.valueOf(c1377120lpb.r.get(0).intValue()), Integer.valueOf(c1377120lpb.r.get(1).intValue()));
                    c1381530lwi.LJIIIIZZ = new Pair<>(Float.valueOf(c1377120lpb.s.get(0).floatValue()), Float.valueOf(c1377120lpb.s.get(1).floatValue()));
                    c1381530lwi.LJIIIZ = Float.valueOf(c1377120lpb.f3285t.floatValue());
                    c1381540lwjLIZ = c1381530lwi.LIZ();
                } else {
                    c1381540lwjLIZ = null;
                }
                C1381640lwt c1381640lwt2 = c1377120lpb.g;
                if (c1381640lwt2 != null) {
                    c1381640lwt2.LJFF(c1381540lwjLIZ, false);
                }
            }
        }
    }

    public ARunnableS162S0200000_29(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
