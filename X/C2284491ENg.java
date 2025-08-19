package X;

import Y.AObjectS184S0100000_49;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.paging.PagedList;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.utility.Lists;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1ENg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284491ENg extends AbstractC272200Aet implements InterfaceC273830AhW, InterfaceC275820Akj<Integer> {
    public final InterfaceC2284521ENj<FeedItem> c;
    public InterfaceC278950Apm f;
    public final AObjectS184S0100000_49 i;
    public final AObjectS184S0100000_49 j;
    public final List<Bundle> d = new ArrayList();
    public final List<Room> e = new ArrayList();
    public PagedList<FeedItem> g = null;
    public final C2284541ENl h = new C1AJX() { // from class: X.1ENl
        @Override // X.C1AJX
        public final void LIZ(int i, int i2) {
            this.LIZ.LJJJIL();
            this.LIZ.LJJI();
        }

        @Override // X.C1AJX
        public final void LIZIZ(int i, int i2) {
            this.LIZ.LJJJIL();
            this.LIZ.LJJI();
        }
    };

    @Override // X.AbstractC272200Aet
    public final String LJJIJL() {
        return "FeedRoomListProvider";
    }

    @Override // X.AbstractC272200Aet
    public final List<Room> LJJIIJ() {
        return this.e;
    }

    @Override // X.InterfaceC272740Afl
    public final int size() {
        return ((ArrayList) this.d).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJIL() {
        this.d.clear();
        this.e.clear();
        InterfaceC2284521ENj<FeedItem> interfaceC2284521ENj = this.c;
        if (interfaceC2284521ENj != null && !Lists.isEmpty(interfaceC2284521ENj.B2())) {
            for (T t2 : this.c.B2()) {
                C0B2E c0b2e = t2.item;
                if (c0b2e instanceof Room) {
                    Bundle bundleLIZJ = ArgumentsBuilder.LIZJ((Room) c0b2e);
                    if (t2.isPseudoLiving) {
                        bundleLIZJ.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", true);
                    }
                    this.d.add(bundleLIZJ);
                    this.e.add(t2.item);
                }
            }
        }
    }

    @Override // X.AbstractC272200Aet
    public final void release() {
        InterfaceC2284521ENj<FeedItem> interfaceC2284521ENj = this.c;
        if (interfaceC2284521ENj != null && interfaceC2284521ENj.Mk() != null) {
            this.c.Mk().getPageList().removeObserver(this.i);
            this.c.Mk().LJ().removeObserver(this.j);
            this.c.Mk().Sf(null, null);
        }
        PagedList<FeedItem> pagedList = this.g;
        if (pagedList != null) {
            pagedList.LJIJ(this.h);
            this.g = null;
        }
        ((ArrayList) this.d).clear();
        ((ArrayList) this.e).clear();
    }

    @Override // X.InterfaceC272740Afl
    public final Bundle LJIIJJI(int i) {
        return (Bundle) ((ArrayList) this.d).get(i);
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIZ(long j) {
        InterfaceC2284521ENj<FeedItem> interfaceC2284521ENj = this.c;
        if (interfaceC2284521ENj != null) {
            interfaceC2284521ENj.deleteItem(String.valueOf(j));
        }
    }

    @Override // X.InterfaceC272740Afl
    public final int LJIIIZ(Bundle bundle) {
        long j = bundle.getLong("live.intent.extra.ROOM_ID", -1L);
        for (int i = 0; i < ((ArrayList) this.d).size(); i++) {
            if (((BaseBundle) ((ArrayList) this.d).get(i)).getLong("live.intent.extra.ROOM_ID", 0L) == j) {
                return i;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC273830AhW
    public final void LJIILL(long j) {
        FeedItem feedItemLK0;
        int iIndexOf;
        C2284531ENk c2284531ENk;
        InterfaceC2284521ENj<FeedItem> interfaceC2284521ENj = this.c;
        if (interfaceC2284521ENj == null || (feedItemLK0 = interfaceC2284521ENj.LK0(String.valueOf(j))) == null || (iIndexOf = this.c.B2().indexOf(feedItemLK0)) < 0) {
            return;
        }
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LIZLLL("ttlive_new_feed", "FeedRoomListProvider#updatePos");
        InterfaceC2284521ENj<FeedItem> interfaceC2284521ENj2 = this.c;
        if ((interfaceC2284521ENj2 instanceof C1EO9) && (c2284531ENk = ((C1EO9) interfaceC2284521ENj2).j.LIZIZ) != null) {
            c2284531ENk.LIZ.setValue(Integer.valueOf(iIndexOf));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC272200Aet
    public final void LJJIJ(int i) {
        InterfaceC2284461ENd<T> interfaceC2284461ENdMk;
        Boolean bool;
        int size;
        InterfaceC2284521ENj<FeedItem> interfaceC2284521ENj = this.c;
        if (interfaceC2284521ENj != null && (interfaceC2284461ENdMk = interfaceC2284521ENj.Mk()) != 0 && (bool = (Boolean) interfaceC2284461ENdMk.hasMore().getValue()) != null && bool.booleanValue()) {
            interfaceC2284461ENdMk.Sf(null, "detail_loadmore");
            if (this.c.Mk() != null && this.c.Mk().getPageList().getValue() != null && !((AbstractCollection) this.c.Mk().getPageList().getValue()).isEmpty()) {
                PagedList pagedList = (PagedList) this.c.Mk().getPageList().getValue();
                PagedList<FeedItem> pagedList2 = this.g;
                if (pagedList2 != null && pagedList2.size() > 0) {
                    size = this.g.size() - 1;
                } else {
                    size = i + 6;
                }
                pagedList.LJIIL(size);
            }
        }
    }

    @Override // X.InterfaceC275820Akj
    public final void LJIJ(InterfaceC278950Apm<Integer> interfaceC278950Apm, InterfaceC277140Amr interfaceC277140Amr) {
        InterfaceC2284461ENd<T> interfaceC2284461ENdMk;
        InterfaceC2284521ENj<FeedItem> interfaceC2284521ENj = this.c;
        if (interfaceC2284521ENj != null && (interfaceC2284461ENdMk = interfaceC2284521ENj.Mk()) != 0) {
            this.f = interfaceC278950Apm;
            interfaceC2284461ENdMk.Sf("detail_pull_refresh", null);
            interfaceC2284461ENdMk.refresh();
        }
    }

    public static /* synthetic */ void LJJJI(C2284491ENg c2284491ENg, PagedList pagedList) {
        boolean z;
        if (pagedList == null) {
            c2284491ENg.getClass();
            return;
        }
        PagedList<FeedItem> pagedList2 = c2284491ENg.g;
        if (pagedList2 != null) {
            pagedList2.LJIJ(c2284491ENg.h);
            z = true;
        } else {
            z = false;
        }
        c2284491ENg.g = pagedList;
        pagedList.LIZ(null, c2284491ENg.h);
        if (!z) {
            return;
        }
        c2284491ENg.LJJJIL();
        c2284491ENg.LJJI();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1ENl] */
    public C2284491ENg(FeedDataKey feedDataKey, InterfaceC2284511ENi interfaceC2284511ENi) {
        AObjectS184S0100000_49 aObjectS184S0100000_49 = new AObjectS184S0100000_49(this, 32);
        this.i = aObjectS184S0100000_49;
        AObjectS184S0100000_49 aObjectS184S0100000_492 = new AObjectS184S0100000_49(this, 33);
        this.j = aObjectS184S0100000_492;
        InterfaceC2284521ENj<FeedItem> interfaceC2284521ENjLJFF = interfaceC2284511ENi.LJFF(feedDataKey);
        this.c = interfaceC2284521ENjLJFF;
        LJJJIL();
        if (interfaceC2284521ENjLJFF != null && interfaceC2284521ENjLJFF.Mk() != null) {
            interfaceC2284521ENjLJFF.Mk().getPageList().observeForever(aObjectS184S0100000_49);
            interfaceC2284521ENjLJFF.Mk().LJ().observeForever(aObjectS184S0100000_492);
        }
    }

    @Override // X.AbstractC272200Aet
    public final void LJIJJLI(int i, FeedItem feedItem) {
        if (feedItem != null && i < ((ArrayList) this.d).size() && i >= 0) {
            FeedItem feedItemLK0 = this.c.LK0(String.valueOf(LJIIJJI(i).getLong("live.intent.extra.ROOM_ID")));
            if (feedItemLK0 == null) {
                return;
            }
            int iLJFF = this.c.Mk().LJFF(feedItemLK0);
            feedItemLK0.banners = feedItem.banners;
            feedItemLK0.setRoomFrom(feedItem);
            feedItemLK0.item = feedItem.item;
            feedItemLK0.logPb = feedItem.logPb;
            feedItemLK0.object = feedItem.object;
            feedItemLK0.repeatDisable = feedItem.repeatDisable;
            feedItemLK0.resId = feedItem.resId;
            feedItemLK0.searchId = feedItem.searchId;
            feedItemLK0.tags = feedItem.tags;
            feedItemLK0.searchReqId = feedItem.searchReqId;
            feedItemLK0.type = feedItem.type;
            this.c.Mk().LIZJ(iLJFF);
        }
    }
}
