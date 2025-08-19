package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676090tbo extends FrameLayout {
    public final long a;
    public final int b;
    public C0ZRB c;
    public View d;
    public Surface e;
    public int f;
    public int g;
    public int h;
    public final RunnableC1676100tbp i;

    public final int getRenderHeight() {
        return this.g;
    }

    public final int getRenderWidth() {
        return this.f;
    }

    public final Surface getSurface() {
        return this.e;
    }

    public final void LIZ(boolean z) {
        if (z) {
            this.h = 0;
            BdpPool.postMain(this.a, this.i);
        } else {
            BdpPool.cancelRunnable(this.i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0tbp] */
    public C1676090tbo(Context context) {
        long jLongValue;
        int iIntValue;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        Long lLIZ = FeedDirectPlayGameConfig.LIZ().LIZ();
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 2000;
        }
        this.a = jLongValue;
        Integer numLJ = FeedDirectPlayGameConfig.LIZ().LJ();
        if (numLJ != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 10;
        }
        this.b = iIntValue;
        this.i = new Runnable() { // from class: X.0tbp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QLiveData<Boolean> qLiveData;
                C1676090tbo c1676090tbo = this.a;
                if (c1676090tbo.h > c1676090tbo.b) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("blank detect is true, frameCounter: ");
                sb.append(this.a.h);
                C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
                FeedDirectPlayCardViewModel feedDirectPlayCardViewModelLJIIL = C1676310tcA.LJIIL();
                if (feedDirectPlayCardViewModelLJIIL != null && (qLiveData = feedDirectPlayCardViewModelLJIIL.h) != null) {
                    qLiveData.setValue(Boolean.TRUE);
                }
            }
        };
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardPagerView", "com_ss_android_ugc_aweme_minigame_impl_merge_feed_directplay_FeedDirectPlayCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
