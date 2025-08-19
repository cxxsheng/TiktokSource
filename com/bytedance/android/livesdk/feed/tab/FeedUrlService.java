package com.bytedance.android.livesdk.feed.tab;

import X.AbstractC212611182c;
import X.C0B4J;
import X.C1606010rmm;
import X.C1EMY;
import X.C1EMZ;
import X.C1ENO;
import X.C2284211EMe;
import X.C2284831EOo;
import X.C289490BGe;
import X.InterfaceC2283991ELi;
import Y.AConsumerS196S0000000_49;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.feed.LiveDrawerFeedPageFragment;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.drawerfeed.singledraw.SingleListDrawFragment;
import com.bytedance.android.livesdk.feed.tab.monitor.FeedTabMonitor;
import com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.common.utility.Lists;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes46.dex */
public class FeedUrlService implements IHostFeed {
    public C1ENO fragmentProvider = new C1ENO() { // from class: X.1ENI
    };

    public static /* synthetic */ void lambda$requestTabApi$0(List list) {
    }

    public FeedUrlService() {
        ServiceManager.registerService(IHostFeed.class, this);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    public Fragment createSingleDrawerFeedFragment() {
        this.fragmentProvider.getClass();
        return new SingleListDrawFragment();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    public List<C2284211EMe> getNewDrawerTabList() {
        boolean z = C289490BGe.LIZLLL;
        return C0B4J.LIZ().LIZJ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    public List<C2284211EMe> getTabList() {
        LiveFeedContext.init(C1606010rmm.LIZIZ);
        return NewTabRepository.LJ.getValue().LIZJ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    public boolean shouldDrawerMultiTab() {
        LiveFeedContext.init(C1606010rmm.LIZIZ);
        boolean z = C289490BGe.LIZLLL;
        if (C0B4J.LIZ().LIZJ().size() > 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    public void requestTabApi() {
        if (LiveFeedContext.hostService() != null && LiveFeedContext.hostService().appContext() != null && LiveFeedContext.appContext() != null) {
            NewTabRepository.LIZLLL.getValue().LIZIZ(FeedTabMonitor.Action.TRIGGER_ACTION_ENTER_ROOM).subscribe(new AConsumerS196S0000000_49(2), new AConsumerS196S0000000_49(3));
        } else {
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZLLL("FeedUrlService", "LiveFeedContext not init");
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    public Fragment createVsDrawerFeedFragment(InterfaceC2283991ELi interfaceC2283991ELi) {
        this.fragmentProvider.getClass();
        C1EMZ c1emz = new C1EMZ();
        c1emz.H = interfaceC2283991ELi;
        return c1emz;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    public Map<String, Object> getFeedTab(long j) {
        C2284211EMe next;
        List<C2284211EMe> listLIZJ = C2284831EOo.LJFF().LIZJ();
        HashMap map = new HashMap();
        if (Lists.isEmpty(listLIZJ)) {
            return map;
        }
        Iterator<C2284211EMe> it = listLIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next != null && next.LJFF() == j) {
                    break;
                }
            } else {
                next = listLIZJ.get(0);
                if (next != null) {
                    break;
                }
            }
        }
        map.put("feed_url", next.LJII());
        map.put("feed_style", Integer.valueOf(next.LJIIL()));
        return map;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    public Fragment createDrawerFeedFragment(InterfaceC2283991ELi interfaceC2283991ELi, boolean z) {
        this.fragmentProvider.getClass();
        RoomContext roomContextVo1 = RoomContext.vo1();
        if (roomContextVo1 != null && roomContextVo1.LLFZ() && roomContextVo1.Tn1()) {
            C1EMY c1emy = new C1EMY();
            c1emy.G = interfaceC2283991ELi;
            return c1emy;
        }
        if (z) {
            LiveDrawerFeedPageFragment liveDrawerFeedPageFragment = new LiveDrawerFeedPageFragment();
            liveDrawerFeedPageFragment.x = interfaceC2283991ELi;
            return liveDrawerFeedPageFragment;
        }
        C1EMY c1emy2 = new C1EMY();
        c1emy2.G = interfaceC2283991ELi;
        return c1emy2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x027d  */
    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void preloadDrawerFeed(androidx.fragment.app.FragmentActivity r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.tab.FeedUrlService.preloadDrawerFeed(androidx.fragment.app.FragmentActivity, boolean):void");
    }
}
