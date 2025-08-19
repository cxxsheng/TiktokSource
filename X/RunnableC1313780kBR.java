package X;

import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.IntervenedItemInfo;
import com.ss.android.ugc.aweme.hotspot.HotSpotTextSwitcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0kBR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1313780kBR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HotSpotTextSwitcher a;

    public RunnableC1313780kBR(HotSpotTextSwitcher hotSpotTextSwitcher) {
        this.a = hotSpotTextSwitcher;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        if ((!this.a.getMList().isEmpty() || !this.a.getMDetailTextList().isEmpty() || !this.a.getMAwemeList().isEmpty()) && (lifecycle = this.a.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            if (!this.a.k) {
                if (!r1.getMDetailTextList().isEmpty()) {
                    HotSpotTextSwitcher hotSpotTextSwitcher = this.a;
                    int i = hotSpotTextSwitcher.j;
                    hotSpotTextSwitcher.j = i + 1;
                    int size = i % hotSpotTextSwitcher.i.size();
                    hotSpotTextSwitcher.f = size;
                    hotSpotTextSwitcher.setText(hotSpotTextSwitcher.i.get(size));
                    return;
                }
                String title = null;
                if (!this.a.getMList().isEmpty()) {
                    HotSpotTextSwitcher hotSpotTextSwitcher2 = this.a;
                    int i2 = hotSpotTextSwitcher2.j;
                    hotSpotTextSwitcher2.j = i2 + 1;
                    int size2 = i2 % hotSpotTextSwitcher2.g.size();
                    hotSpotTextSwitcher2.f = size2;
                    HotSearchItem hotSearchItem = hotSpotTextSwitcher2.g.get(size2);
                    hotSpotTextSwitcher2.e = hotSearchItem;
                    if (hotSearchItem != null && !hotSearchItem.isFromNearby()) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
                        eventMapBuilderNewBuilder.appendParam("words_position", hotSpotTextSwitcher2.f);
                        eventMapBuilderNewBuilder.appendParam("words_source", "trending_page_click_more");
                        eventMapBuilderNewBuilder.appendParam("words_content", hotSearchItem.getWord());
                        eventMapBuilderNewBuilder.appendParam("group_id", hotSearchItem.getId());
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.HotSpotTextSwitcher", "com.ss.android.ugc.aweme.hotspot.HotSpotTextSwitcher", "mobShowOrClick", "(Z)V", "0");
                    }
                    HotSearchItem hotSearchItem2 = hotSpotTextSwitcher2.e;
                    if (hotSearchItem2 != null) {
                        title = hotSearchItem2.getWord();
                    }
                    hotSpotTextSwitcher2.setText(title);
                    return;
                }
                if (!(!this.a.getMAwemeList().isEmpty())) {
                    return;
                }
                HotSpotTextSwitcher hotSpotTextSwitcher3 = this.a;
                int i3 = hotSpotTextSwitcher3.j;
                hotSpotTextSwitcher3.j = i3 + 1;
                int size3 = i3 % hotSpotTextSwitcher3.h.size();
                hotSpotTextSwitcher3.f = size3;
                IntervenedItemInfo spotIntervenedItemInfo = hotSpotTextSwitcher3.h.get(size3).getSpotIntervenedItemInfo();
                if (spotIntervenedItemInfo != null) {
                    title = spotIntervenedItemInfo.getTitle();
                }
                hotSpotTextSwitcher3.setText(title);
            }
        }
    }
}
