package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment;
import com.bytedance.android.livesdk.feed.LiveDrawerFeedPageFragment;
import com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabDataSource;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.drawer.ILiveDrawerCommonFragment;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B9X, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B9X extends FragmentPagerAdapter {
    public final InterfaceC2283991ELi a;
    public final C2284011ELk b;
    public final InterfaceC2284041ELn c;
    public final Fragment d;
    public final List<C2284211EMe> e;
    public final HashMap<Long, Fragment> f;
    public final HashMap<Integer, ILiveDrawerCommonFragment> g;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.e).size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        String strLJJIII;
        Object obj = ((ArrayList) this.e).get(i);
        C2284211EMe c2284211EMe = (C2284211EMe) obj;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if ((iHostBusiness != null && iHostBusiness.isEnablePersonalRecommend()) || c2284211EMe.LJIILIIL() != 1 || obj == null || (strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1196d5)) == null) {
            return ((C2284211EMe) ((ArrayList) this.e).get(i)).LJIIIIZZ();
        }
        return strLJJIII;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        ILiveDrawerCommonFragment liveDrawerCommonFragment;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String secUid;
        if (i >= 0 && i < ((ArrayList) this.e).size()) {
            C2284211EMe c2284211EMe = (C2284211EMe) ((ArrayList) this.e).get(i);
            if (!this.f.containsKey(Long.valueOf(c2284211EMe.LJFF()))) {
                if (c2284211EMe.LJIILIIL() == 11 && (c2284211EMe.LJIILL() || NewTabDataSource.LIZJ)) {
                    C0B2P c0b2p = new C0B2P();
                    c0b2p.LIZ = c2284211EMe;
                    Fragment fragment = this.d;
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    if (fragment instanceof LiveDrawerFeedPageFragment) {
                        c0b2p.LIZIZ = new WeakReference<>(fragment);
                    }
                    IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
                    String idString = null;
                    if (iHostCommerceServiceLive != null) {
                        liveDrawerCommonFragment = iHostCommerceServiceLive.getLiveDrawerCommonFragment(c0b2p);
                    } else {
                        liveDrawerCommonFragment = null;
                    }
                    this.g.put(Integer.valueOf(c2284211EMe.LJIILIIL()), liveDrawerCommonFragment);
                    Bundle bundle = new Bundle();
                    bundle.putAll(this.d.getArguments());
                    Bundle bundle2 = new Bundle();
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if (filter instanceof C274770Aj2) {
                        AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
                        if (abstractC1816306xC.LIZ.containsKey("enter_from_merge")) {
                            bundle2.putString("enter_from_merge", abstractC1816306xC.LIZ.get("enter_from_merge"));
                        }
                        if (abstractC1816306xC.LIZ.containsKey("enter_method")) {
                            bundle2.putString("enter_method", abstractC1816306xC.LIZ.get("enter_method"));
                        }
                    }
                    bundle.putAll(bundle2);
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                        bundle.putString("roomId", String.valueOf(value.getRoomId()));
                        IUser iUserAuthor = value.author();
                        if (iUserAuthor != null) {
                            idString = iUserAuthor.getIdString();
                        }
                        String str = "";
                        if (idString == null) {
                            idString = "";
                        }
                        bundle.putString("authorId", idString);
                        IUser iUserAuthor2 = value.author();
                        if (iUserAuthor2 != null && (secUid = iUserAuthor2.getSecUid()) != null) {
                            str = secUid;
                        }
                        bundle.putString("secAuthorId", str);
                    }
                    if (liveDrawerCommonFragment != null) {
                        Fragment fragment2 = liveDrawerCommonFragment.getFragment();
                        if (fragment2 != null) {
                            fragment2.setArguments(bundle);
                        }
                        Fragment fragment3 = liveDrawerCommonFragment.getFragment();
                        if (fragment3 != null) {
                            this.f.put(Long.valueOf(c2284211EMe.LJFF()), fragment3);
                        }
                    }
                }
                if (this.f.containsKey(Long.valueOf(c2284211EMe.LJFF()))) {
                    Fragment fragment4 = this.f.get(Long.valueOf(c2284211EMe.LJFF()));
                    Intrinsics.checkNotNull(fragment4);
                    return fragment4;
                }
                LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment = new LiveDrawerFeedCategoryFragment();
                liveDrawerFeedCategoryFragment.setArguments(this.d.getArguments());
                C2284211EMe c2284211EMe2 = (C2284211EMe) ((ArrayList) this.e).get(i);
                Intrinsics.checkNotNullParameter(c2284211EMe2, "<set-?>");
                liveDrawerFeedCategoryFragment.u = c2284211EMe2;
                liveDrawerFeedCategoryFragment.v = this.a;
                liveDrawerFeedCategoryFragment.w = this.b;
                liveDrawerFeedCategoryFragment.x = this.c;
                this.f.put(Long.valueOf(c2284211EMe.LJFF()), liveDrawerFeedCategoryFragment);
            }
            Fragment fragment5 = this.f.get(Long.valueOf(c2284211EMe.LJFF()));
            Intrinsics.checkNotNull(fragment5);
            return fragment5;
        }
        LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment2 = new LiveDrawerFeedCategoryFragment();
        C2284211EMe c2284211EMe3 = (C2284211EMe) ((ArrayList) this.e).get(i);
        Intrinsics.checkNotNullParameter(c2284211EMe3, "<set-?>");
        liveDrawerFeedCategoryFragment2.u = c2284211EMe3;
        liveDrawerFeedCategoryFragment2.v = this.a;
        liveDrawerFeedCategoryFragment2.w = this.b;
        liveDrawerFeedCategoryFragment2.x = this.c;
        liveDrawerFeedCategoryFragment2.setArguments(this.d.getArguments());
        return liveDrawerFeedCategoryFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B9X(FragmentManager fm, InterfaceC2283991ELi interfaceC2283991ELi, C2284011ELk c2284011ELk, InterfaceC2284041ELn callBack, Fragment pageFragment) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(pageFragment, "pageFragment");
        this.a = interfaceC2283991ELi;
        this.b = c2284011ELk;
        this.c = callBack;
        this.d = pageFragment;
        this.e = new ArrayList();
        this.f = new HashMap<>();
        this.g = new HashMap<>();
    }
}
