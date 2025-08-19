package Y;

import X.AbstractC21573019Ob;
import X.AbstractC21647719h2;
import X.C19OA;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.mask.ui.MultiSegmentMaskView;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;

/* loaded from: classes36.dex */
public class AObserverS400S0200000_40 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS400S0200000_40 aObserverS400S0200000_40, Object obj) {
        ((Number) obj).intValue();
        if (((AbstractC21647719h2) aObserverS400S0200000_40.l0).isCurrentPager("page_feed")) {
            C19OA c19oaU = ((AbstractC21573019Ob) aObserverS400S0200000_40.l1).U();
            if (c19oaU != null) {
                c19oaU.LJII(((AbstractC21573019Ob) aObserverS400S0200000_40.l1).getDetailFeedContext().getActivity());
                return;
            }
            return;
        }
        C19OA c19oaU2 = ((AbstractC21573019Ob) aObserverS400S0200000_40.l1).U();
        if (c19oaU2 == null) {
            return;
        }
        c19oaU2.LJIIJJI(((AbstractC21573019Ob) aObserverS400S0200000_40.l1).getDetailFeedContext().getActivity());
    }

    public static final void onChanged$1(AObserverS400S0200000_40 aObserverS400S0200000_40, Object obj) {
        final int alpha;
        Integer numValueOf;
        Drawable background;
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (PlayerSettingCenter.getBottomMaskReport()) {
            MultiSegmentMaskView multiSegmentMaskViewLJJL = ((FeedBottomMaskPresenter) aObserverS400S0200000_40.l0).LJJL();
            if (multiSegmentMaskViewLJJL != null && (background = multiSegmentMaskViewLJJL.getBackground()) != null) {
                alpha = background.getAlpha();
            } else {
                alpha = -1;
            }
            MultiSegmentMaskView multiSegmentMaskViewLJJL2 = ((FeedBottomMaskPresenter) aObserverS400S0200000_40.l0).LJJL();
            final Integer numValueOf2 = null;
            if (multiSegmentMaskViewLJJL2 != null) {
                numValueOf = Integer.valueOf(multiSegmentMaskViewLJJL2.getVisibility());
            } else {
                numValueOf = null;
            }
            final String strLJJLIIIIJ = FeedBottomMaskPresenter.LJJLIIIIJ(numValueOf);
            MultiSegmentMaskView multiSegmentMaskViewLJJL3 = ((FeedBottomMaskPresenter) aObserverS400S0200000_40.l0).LJJL();
            if (multiSegmentMaskViewLJJL3 != null) {
                numValueOf2 = Integer.valueOf(multiSegmentMaskViewLJJL3.getHeight());
            }
            final FeedBottomMaskPresenter feedBottomMaskPresenter = (FeedBottomMaskPresenter) aObserverS400S0200000_40.l0;
            Task.callInBackground(new Callable() { // from class: X.14AU
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    if (!zBooleanValue) {
                        FeedBottomMaskPresenter feedBottomMaskPresenter2 = feedBottomMaskPresenter;
                        ConcurrentHashMap<String, String> concurrentHashMap = feedBottomMaskPresenter2.G;
                        if (feedBottomMaskPresenter2.f10021J && (!concurrentHashMap.isEmpty())) {
                            feedBottomMaskPresenter.LJJLIIIJJIZ(alpha, numValueOf2, "unselected", strLJJLIIIIJ, concurrentHashMap);
                        }
                    }
                    feedBottomMaskPresenter.f10021J = zBooleanValue;
                    return Unit.INSTANCE;
                }
            });
        }
        if (PlayerSettingCenter.INSTANCE.getVideoBrightConfig().LJJII()) {
            final FeedBottomMaskPresenter feedBottomMaskPresenter2 = (FeedBottomMaskPresenter) aObserverS400S0200000_40.l0;
            final Fragment fragment = (Fragment) aObserverS400S0200000_40.l1;
            Task.callInBackground(new Callable() { // from class: X.14AR
                /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
                /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0093  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() {
                    /*
                        r9 = this;
                        boolean r0 = r1
                        r8 = 0
                        if (r0 == 0) goto L95
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter r0 = r2
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LJJIZ()
                        X.0tB6 r1 = r0.mFeedContext
                        if (r1 == 0) goto L93
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter r0 = r2
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJJIJLIJ()
                        if (r0 == 0) goto L91
                        java.lang.String r0 = r0.getAid()
                    L1b:
                        com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.getViewHolderByAwemeId(r0)
                        if (r0 == 0) goto L93
                        com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView r0 = r0.getFeedPlayerView()
                        if (r0 == 0) goto L93
                        android.view.View r6 = r0.getVideoView()
                    L2b:
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck.LIZ
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter r0 = r2
                        com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.LJJIJLIJ()
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter r0 = r2
                        android.view.View r4 = r0.LJJLI()
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter r0 = r2
                        com.ss.android.ugc.aweme.feed.mask.ui.MultiSegmentMaskView r3 = r0.LJJL()
                        kotlin.jvm.internal.ALambdaS513S0200000_40 r7 = new kotlin.jvm.internal.ALambdaS513S0200000_40
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter r2 = r2
                        androidx.fragment.app.Fragment r1 = r3
                        r0 = 21
                        r7.<init>(r2, r1, r0)
                        bytekn.foundation.logger.Log r2 = bytekn.foundation.logger.Log.INSTANCE
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "startDynamicLightCheck=====================,sourceId = "
                        r1.append(r0)
                        if (r5 == 0) goto L5b
                        java.lang.String r8 = r5.getAid()
                    L5b:
                        r1.append(r8)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "DynamicLightCheck"
                        r2.d(r0, r1)
                        android.os.Handler r1 = com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck.LIZ()
                        r0 = 1
                        com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r1, r0)
                        com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck.LJ = r5
                        com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck.LIZJ = r7
                        java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                        r0.<init>(r6)
                        com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck.LJFF = r0
                        if (r3 == 0) goto L8e
                        X.14AP r2 = new X.14AP
                        r2.<init>()
                        com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
                        X.14AQ r0 = r0.getVideoBrightConfig()
                        long r0 = r0.LJIJJLI()
                        t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
                    L8e:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L91:
                        r0 = r8
                        goto L1b
                    L93:
                        r6 = r8
                        goto L2b
                    L95:
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck.LIZ
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter r0 = r2
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJJIJLIJ()
                        if (r0 == 0) goto La3
                        java.lang.String r8 = r0.getAid()
                    La3:
                        com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck.LIZJ(r8)
                        goto L8e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C14AR.call():java.lang.Object");
                }
            });
        }
    }

    public AObserverS400S0200000_40(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
