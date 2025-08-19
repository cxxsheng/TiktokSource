package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.SwitchFeedStyleEvent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bhs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987930bhs extends ViewModel {
    public final MutableLiveData<NearbyFeedStyleAnimEvent> a;
    public final MutableLiveData b;
    public InterfaceC973680bKt c;
    public C988020bi1 d;
    public C987950bhu e;
    public int f;
    public boolean g;

    public C987930bhs() {
        MutableLiveData<NearbyFeedStyleAnimEvent> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
    }

    public final void Yk1() {
        NearbyFeedStyleAnimEvent.Action action;
        NearbyFeedStyleAnimEvent value = this.a.getValue();
        if (value != null) {
            action = value.LIZIZ;
        } else {
            action = null;
        }
        if (action != NearbyFeedStyleAnimEvent.Action.SHOW) {
            return;
        }
        this.a.setValue(new NearbyFeedStyleAnimEvent(NearbyFeedStyleAnimEvent.AnimStyle.NORMAL, NearbyFeedStyleAnimEvent.Action.HIDE, false, false, 12));
    }

    public final void Zk1() {
        C988020bi1 c988020bi1 = this.d;
        C987950bhu c987950bhu = null;
        if (c988020bi1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideManager");
            c988020bi1 = null;
        }
        c988020bi1.LIZ(NearbyFeedStyle.DUAL);
        this.a.setValue(new NearbyFeedStyleAnimEvent(NearbyFeedStyleAnimEvent.AnimStyle.NORMAL, NearbyFeedStyleAnimEvent.Action.HIDE, false, false, 12));
        C987950bhu c987950bhu2 = this.e;
        if (c987950bhu2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedStyleMob");
        } else {
            c987950bhu = c987950bhu2;
        }
        c987950bhu.LIZ(false);
    }

    public final void al1(SwitchFeedStyleEvent.ClickArea clickArea, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        C988020bi1 c988020bi1 = this.d;
        C987950bhu c987950bhu = null;
        if (c988020bi1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideManager");
            c988020bi1 = null;
        }
        c988020bi1.LIZ(NearbyFeedStyle.DUAL);
        this.a.setValue(new NearbyFeedStyleAnimEvent(NearbyFeedStyleAnimEvent.AnimStyle.NORMAL, NearbyFeedStyleAnimEvent.Action.HIDE, false, false, 12));
        int i = C990640bmF.LIZIZ[clickArea.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C987950bhu c987950bhu2 = this.e;
                    if (c987950bhu2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedStyleMob");
                    } else {
                        c987950bhu = c987950bhu2;
                    }
                    c987950bhu.LIZ(true);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            C987950bhu c987950bhu3 = this.e;
            if (c987950bhu3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedStyleMob");
            } else {
                c987950bhu = c987950bhu3;
            }
            c987950bhu.LIZ(false);
            return;
        }
        C987950bhu c987950bhu4 = this.e;
        if (c987950bhu4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedStyleMob");
        } else {
            c987950bhu = c987950bhu4;
        }
        c987950bhu.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", C997300bwz.LIZIZ(c987950bhu.LIZ));
        eventMapBuilderNewBuilder.appendParam("to_type", "full");
        eventMapBuilderNewBuilder.appendParam("current_location_city", NearbyC2CardMobUtils.LJI());
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("fresh_type_switch_click", mapBuilder);
    }
}
