package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabRevisitAreaLazyLoadExp;
import com.ss.android.ugc.aweme.xtab.newtab.strategy.LiveTabRevisitLoadStrategyManager;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aBX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929440aBX implements C0ZV7 {
    public final VHPreviewContext LIZ;
    public final Room LIZIZ;
    public final Lazy LIZJ;

    @Override // X.C0ZV7
    public final boolean LIZIZ() {
        Integer num;
        Long value;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModel;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Long> mutableLiveData2;
        if (!LiveTabPerformanceOptSetting.LIZ(4) || this.LIZ.p1.length() <= 0 || (num = this.LIZ.n) == null || num.intValue() != 0) {
            return false;
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModel2 = (LiveTabFeedCommonViewModel) this.LIZJ.getValue();
        Long lValueOf = null;
        if (liveTabFeedCommonViewModel2 != null && (mutableLiveData2 = liveTabFeedCommonViewModel2.z) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        Room room = this.LIZIZ;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        }
        if (!Intrinsics.areEqual(value, lValueOf) || (liveTabFeedCommonViewModel = (LiveTabFeedCommonViewModel) this.LIZJ.getValue()) == null || (mutableLiveData = liveTabFeedCommonViewModel.l) == null) {
            return false;
        }
        Integer value2 = mutableLiveData.getValue();
        int i = C932210aG0.LJIIIZ.LIZ;
        if (value2 == null || value2.intValue() != i) {
            return false;
        }
        return true;
    }

    public C929440aBX(Room room, VHPreviewContext previewContext) {
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        this.LIZ = previewContext;
        this.LIZIZ = room;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 817));
    }

    @Override // X.C0ZV7
    public final void LIZ(long j, boolean z) {
        if (z && C932210aG0.LIZLLL()) {
            C933550aIA.LIZ.getClass();
            C933550aIA.LIZ();
        }
        if (C932210aG0.LIZLLL()) {
            LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
            if (((C932970aHE) LiveTabRevisitAreaLazyLoadExp.LIZIZ.getValue()).LIZIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("roomId: ");
                sb.append(j);
                sb.append(" --- receive onFirstFrame: ");
                sb.append(z);
                sb.append(" -- complete: ");
                sb.append(LiveTabRevisitLoadStrategyManager.LIZ().hasComplete());
                sb.append(" --- error: ");
                sb.append(LiveTabRevisitLoadStrategyManager.LIZ().hasThrowable());
                C932530aGW.LJ("LiveTabRevisitLoadStrategyManager", StringBuilderCache.release(sb));
                if (z && !LiveTabRevisitLoadStrategyManager.LIZ().hasComplete() && !LiveTabRevisitLoadStrategyManager.LIZ().hasThrowable()) {
                    LiveTabRevisitLoadStrategyManager.LJ.LIZLLL = Boolean.valueOf(z);
                    LiveTabRevisitLoadStrategyManager.LIZ().onNext(Boolean.valueOf(z));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("发射首帧事件，firstFrame: ");
                    sb2.append(z);
                    C932530aGW.LIZIZ("LiveTabRevisitLoadStrategyManager", StringBuilderCache.release(sb2));
                    LiveTabRevisitLoadStrategyManager.LIZ().onComplete();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("首帧事件结束，firstFrame: ");
                    sb3.append(z);
                    C932530aGW.LIZIZ("LiveTabRevisitLoadStrategyManager", StringBuilderCache.release(sb3));
                }
            }
        }
    }
}
