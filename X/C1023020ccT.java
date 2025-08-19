package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.ProfileListSwipeBackMonitorSwitch;
import com.ss.android.ugc.aweme.profile.util.DetailFeedAnimUtils$SwipeMonitor$report$1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0ccT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023020ccT implements InterfaceC1023030ccU {
    public final String LIZ = "detail_swipe_back";
    public C1023040ccV LIZIZ;

    public C1023020ccT() {
        C1023040ccV c1023040ccV = new C1023040ccV("detail_swipe_back");
        c1023040ccV.LJFF = this;
        this.LIZIZ = c1023040ccV;
    }

    @Override // X.InterfaceC1023030ccU
    public final void LIZ() {
        if (!ProfileListSwipeBackMonitorSwitch.LIZ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new DetailFeedAnimUtils$SwipeMonitor$report$1(this, null), 3, null);
    }

    public static long LIZIZ(Long l, Long l2) {
        if (l != null && l2 != null && l.longValue() > 0 && l2.longValue() > 0 && l.longValue() >= l2.longValue()) {
            return l.longValue() - l2.longValue();
        }
        return -1L;
    }
}
