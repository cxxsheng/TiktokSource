package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.following.model.FollowingListFilter;
import com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WP5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WP5 extends BaseAdapter<FollowingListFilter> implements C0WEV {
    public final MutableLiveData<Integer> x;
    public final Function0<Boolean> y;
    public final LifecycleOwner z;

    @Override // X.C0WEV
    public final void LJZL(FollowingListFilter filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        if (!this.y.invoke().booleanValue()) {
            return;
        }
        int filterType = filter.getFilterType();
        Integer value = this.x.getValue();
        if (value == null || filterType != value.intValue()) {
            this.x.setValue(Integer.valueOf(filterType));
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        int filterType;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C0WEY) {
            FollowingListFilter followingListFilter = ((C0WEY) holder).e;
            if (followingListFilter != null) {
                filterType = followingListFilter.getFilterType();
            } else {
                filterType = 0;
            }
            Map<Integer, String> map = C19460310y6.LIZ;
            String strLJJIIZI = C19460310y6.LJJIIZI(Integer.valueOf(filterType));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
            eventMapBuilderNewBuilder.appendParam("tab_name", strLJJIIZI);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_list_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobFollowListTabShowEvent", "(Ljava/lang/Integer;)V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof InterfaceC824010WEa) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((InterfaceC824010WEa) viewHolder).i1(i, (FollowingListFilter) obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11f1, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0WEY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, this.x, this.z);
    }

    public C0WP5(MutableLiveData curFilterType, Function0 filterCanChangeChecker, SelfFollowingRelationFragment lifecycleOwner) {
        Intrinsics.checkNotNullParameter(curFilterType, "curFilterType");
        Intrinsics.checkNotNullParameter(filterCanChangeChecker, "filterCanChangeChecker");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.x = curFilterType;
        this.y = filterCanChangeChecker;
        this.z = lifecycleOwner;
        setShowFooter(false);
    }
}
