package Y;

import X.C1319820kLB;
import X.C1EWF;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.platformplayer.layout.LivePlayerWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotVideoNumPresenter;
import com.ss.android.ugc.aweme.hotspot.ui.indicator.HotSpotVideoNumIndicatorView;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class AObjectS126S0300000_22 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS126S0300000_22 aObjectS126S0300000_22, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C1EWF.LIZIZ(4, FunctoolsKt.LIZIZ((AbsPlayerWidget) aObjectS126S0300000_22.l0), "Start pulling stream, ready to observe a new VrBgImageEventController for vrBgLogUpdateOrSend");
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                liveService.observePlayerEventHub((IRoomEventHub) aObjectS126S0300000_22.l1, (LifecycleOwner) aObjectS126S0300000_22.l2, "livesdk_virtual_live_background_duration");
            }
        }
    }

    public static final void onChanged$0(AObjectS126S0300000_22 aObjectS126S0300000_22, Object obj) {
        if (((Ref.LongRef) aObjectS126S0300000_22.l0).element != 0 && ((LivePlayerWidget) aObjectS126S0300000_22.l1).context != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime > ((Ref.LongRef) aObjectS126S0300000_22.l0).element) {
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    iPerformanceManager.onStreamNetStallEnd();
                }
                IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager2 != null) {
                    iPerformanceManager2.onStreamNetStall(Long.valueOf(jElapsedRealtime - ((Ref.LongRef) aObjectS126S0300000_22.l0).element));
                }
            }
            ((LivePlayerWidget) aObjectS126S0300000_22.l1).getClass();
        }
    }

    public static final void onChanged$2(AObjectS126S0300000_22 aObjectS126S0300000_22, Object obj) {
        Pair pair = (Pair) obj;
        Boolean value = ((C1319820kLB) aObjectS126S0300000_22.l0).h.a.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(((C1319820kLB) aObjectS126S0300000_22.l0).h.c.getValue(), bool) && !Intrinsics.areEqual(((C1319820kLB) aObjectS126S0300000_22.l0).h.h.getValue(), bool)) {
            if (TextUtils.isEmpty(((HotSpotVideoNumPresenter) aObjectS126S0300000_22.l1).e) || TextUtils.equals((CharSequence) pair.getSecond(), ((HotSpotVideoNumPresenter) aObjectS126S0300000_22.l1).e)) {
                ((HotSpotVideoNumIndicatorView) aObjectS126S0300000_22.l2).setAlpha(((Number) pair.getFirst()).floatValue());
            }
        }
    }

    public AObjectS126S0300000_22(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
