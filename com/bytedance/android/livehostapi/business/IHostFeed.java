package com.bytedance.android.livehostapi.business;

import X.C2284211EMe;
import X.InterfaceC2283991ELi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.List;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.feed.tab.FeedUrlService")
/* loaded from: classes52.dex */
public interface IHostFeed extends IService {
    Fragment createDrawerFeedFragment(InterfaceC2283991ELi interfaceC2283991ELi, boolean z);

    Fragment createSingleDrawerFeedFragment();

    Fragment createVsDrawerFeedFragment(InterfaceC2283991ELi interfaceC2283991ELi);

    Map<String, Object> getFeedTab(long j);

    List<C2284211EMe> getNewDrawerTabList();

    List<C2284211EMe> getTabList();

    void preloadDrawerFeed(FragmentActivity fragmentActivity, boolean z);

    void requestTabApi();

    boolean shouldDrawerMultiTab();
}
