package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.SwitchFeedStyleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.FeedStyleSwitchAnimParams;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleGuideKeva;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990610bmC extends ViewModel {
    public C988020bi1 a;
    public final MutableLiveData<C990690bmK> b;
    public final MutableLiveData c;
    public final MutableLiveData<NearbyFeedStyleAnimEvent> d;
    public final MutableLiveData e;
    public final MutableLiveData<FeedStyleSwitchAnimParams> f;
    public final MutableLiveData g;
    public SwitchFeedStyleEvent.ClickArea h;
    public boolean i;

    public C990610bmC() {
        MutableLiveData<C990690bmK> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        MutableLiveData<NearbyFeedStyleAnimEvent> mutableLiveData2 = new MutableLiveData<>();
        this.d = mutableLiveData2;
        this.e = mutableLiveData2;
        MutableLiveData<FeedStyleSwitchAnimParams> mutableLiveData3 = new MutableLiveData<>();
        this.f = mutableLiveData3;
        this.g = mutableLiveData3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Yk1() {
        NearbyFeedStyleAnimEvent.Action action;
        NearbyFeedStyleAnimEvent nearbyFeedStyleAnimEvent = (NearbyFeedStyleAnimEvent) this.e.getValue();
        if (nearbyFeedStyleAnimEvent != null) {
            action = nearbyFeedStyleAnimEvent.LIZIZ;
        } else {
            action = null;
        }
        if (action != NearbyFeedStyleAnimEvent.Action.SHOW) {
            return;
        }
        C635702Tg.LIZ(this.d, new NearbyFeedStyleAnimEvent(NearbyFeedStyleAnimEvent.AnimStyle.NORMAL, NearbyFeedStyleAnimEvent.Action.HIDE, false, false, 12));
    }

    public final void Zk1(NearbyFeedStyleAnimEvent.AnimStyle animStyle) {
        Intrinsics.checkNotNullParameter(animStyle, "animStyle");
        this.i = true;
        int i = C990650bmG.LIZ[animStyle.ordinal()];
        C988020bi1 c988020bi1 = null;
        if (i != 1 && i != 2) {
            if (i == 3) {
                C988020bi1 c988020bi12 = this.a;
                if (c988020bi12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guideManager");
                } else {
                    c988020bi1 = c988020bi12;
                }
                c988020bi1.LIZIZ.LJFF(NearbyFeedStyle.FULL, NearbyFeedStyleAnimEvent.AnimStyle.NORMAL);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        C988020bi1 c988020bi13 = this.a;
        if (c988020bi13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideManager");
        } else {
            c988020bi1 = c988020bi13;
        }
        NearbyFeedStyleGuideKeva nearbyFeedStyleGuideKeva = c988020bi1.LIZIZ;
        NearbyFeedStyle feedStyle = NearbyFeedStyle.FULL;
        nearbyFeedStyleGuideKeva.getClass();
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Keva keva = nearbyFeedStyleGuideKeva.LIZ;
        String strName = feedStyle.name();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nearbyFeedStyleGuideKeva.LIZLLL());
        sb.append("_has_done_first_guide_");
        sb.append(strName);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }
}
