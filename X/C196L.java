package X;

import android.os.Handler;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonHideDescAB;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;

/* renamed from: X.196L, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C196L implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C196I a;

    public C196L(C196I c196i) {
        this.a = c196i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iDip2Px;
        this.a.LJIILLIIL();
        C21426618mT.LIZ("NativeButton", "执行实际展示逻辑");
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(this.a.LJIILLIIL, AdFeedComponentEnum.MANNOR_NATIVE_BUTTON, 3, null);
        C21615119bm c21615119bm = this.a.LJIJ;
        if (c21615119bm != null && c21615119bm.isAd()) {
            final C196I c196i = this.a;
            c196i.LIZIZ(c196i.LJJIIJ, new Runnable() { // from class: X.196R
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
                    C196I c196i2 = c196i;
                    iFeedRawAdLogServiceLJLLI.LJJJZ(c196i2.LJIJJ, c196i2.LIZ, false);
                    InteractivePlayableServiceImpl.LJI().LIZIZ(c196i.LJIILLIIL, false);
                }
            });
        }
        if (!LargeFontModeService.LIZ().isLargeFontMode()) {
            iDip2Px = (int) (UIUtils.dip2Px(this.a.LJIJJ, 5.0f) + 0.5d);
        } else {
            iDip2Px = 0;
        }
        AdShowUtilsServiceImpl.LJI().LIZJ(this.a.LJJIIJ, iDip2Px, 300, true);
        this.a.LJIILJJIL();
        C196I c196i2 = this.a;
        c196i2.LIZLLL = true;
        if (NativeButtonHideDescAB.LIZ(c196i2.LJIILLIIL)) {
            Handler handlerLJIIIIZZ = this.a.LIZ.LJIIIIZZ(0, null);
            final C196I c196i3 = this.a;
            handlerLJIIIIZZ.postDelayed(new Runnable() { // from class: X.196r
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    QLiveData<Boolean> qLiveData;
                    FeedItemFragmentVM feedItemFragmentVM = c196i3.LJJIJIIJI;
                    if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b7) != null) {
                        qLiveData.setValue(Boolean.FALSE);
                    }
                }
            }, 300L);
        }
    }
}
