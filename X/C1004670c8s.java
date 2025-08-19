package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager;
import com.ss.android.ugc.aweme.feed.constants.NearbyDotRemoveEvent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c8s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004670c8s extends TransmitTimerTask {
    public CallbackRunnable _d_p;
    public final String b;
    public final int c;
    public final NearbyGeneralBubbleStruct d;
    public final NearbyPageType e;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay(this);
            MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.0c8r
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String bubbleId;
                    Keva keva = C1003980c7l.LIZ;
                    C1004670c8s c1004670c8s = this.a;
                    if (C1003980c7l.LJIIJJI(c1004670c8s.c, c1004670c8s.e)) {
                        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                        if (Intrinsics.areEqual(NearbyGeneralBubbleManager.LJIIJ(this.a.e), this.a.b)) {
                            NearbyTabDotInfo nearbyTabDotInfoLJIIIZ = C1003980c7l.LJIIIZ(this.a.e);
                            NearbyGeneralBubbleStruct nearbyGeneralBubble = null;
                            if (nearbyTabDotInfoLJIIIZ != null) {
                                NearbyGeneralBubbleStruct nearbyGeneralBubble2 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
                                if (nearbyGeneralBubble2 != null) {
                                    bubbleId = nearbyGeneralBubble2.getBubbleId();
                                } else {
                                    bubbleId = null;
                                }
                                NearbyGeneralBubbleManager.LIZIZ(bubbleId);
                            }
                            NearbyPageType nearbyPageType = this.a.e;
                            if (nearbyTabDotInfoLJIIIZ != null) {
                                nearbyGeneralBubble = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
                            }
                            NearbyDotRemoveEvent nearbyDotRemoveEvent = NearbyDotRemoveEvent.GENERAL_TIME_TASK;
                            NearbyGeneralBubbleManager.LJIILJJIL(nearbyDotRemoveEvent.getValue(), nearbyPageType, nearbyGeneralBubble);
                            NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
                            int value = nearbyDotRemoveEvent.getValue();
                            C1004670c8s c1004670c8s2 = this.a;
                            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = c1004670c8s2.d;
                            NearbyPageType nearbyPageType2 = c1004670c8s2.e;
                            nearbyGeneralDotManager.getClass();
                            NearbyGeneralDotManager.LIZLLL(value, nearbyPageType2, nearbyGeneralBubbleStruct);
                            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "mDotDismissAutoTask: remove dot success!");
                            return;
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mDotDismissAutoTask: remove dot failed!taskBubbleType = ");
                    sb.append(this.a.c);
                    sb.append(",bubbleId = ");
                    sb.append(this.a.b);
                    sb.append(", lastBubbleId = ");
                    NearbyGeneralBubbleManager nearbyGeneralBubbleManager2 = NearbyGeneralBubbleManager.LIZ;
                    sb.append(NearbyGeneralBubbleManager.LJIIJ(this.a.e));
                    CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
                }
            });
        } finally {
            StackCarrier.restore(this);
        }
    }

    public C1004670c8s(String bubbleId, int i, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.b = bubbleId;
        this.c = i;
        this.d = nearbyGeneralBubbleStruct;
        this.e = pageType;
    }
}
