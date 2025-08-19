package X;

import Y.AConsumerS97S0100000_9;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.screen.api.IFeedLiveShareProfileApi;
import com.ss.android.ugc.aweme.feedliveshare.screen.bean.FlsSearchVideoMix;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414190G5u extends C0G64<Aweme, FlsSearchVideoMix> {
    public final FlsFragmentTab d;
    public String e;
    public long f;
    public boolean g;
    public List<Aweme> h;

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.h;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.g;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    public C414190G5u(FlsFragmentTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.d = tab;
        this.e = "";
        this.g = true;
        this.h = new ArrayList();
    }

    public final boolean LJIIZILJ(Aweme aweme) {
        PaidLiveData paidLiveData;
        User owner;
        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
        if (roomLIZ == null || (((paidLiveData = roomLIZ.paidLiveData) != null && paidLiveData.paidType == 1) || roomLIZ.isPaidSubscribeRoom() || roomLIZ.isOfficialChannelRoom || roomLIZ.getLiveRoomMode() == 5 || (((owner = roomLIZ.getOwner()) != null && owner.getSecret() == 1) || roomLIZ.isMediaRoom()))) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.g) {
            return;
        }
        int i = C0G6U.LIZ[this.d.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LJIL(this.f, false);
                return;
            }
            return;
        }
        LJIJJ(this.f, false);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.clear();
        this.f = 0L;
        int i = C0G6U.LIZ[this.d.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LJIL(this.f, true);
                return;
            }
            return;
        }
        LJIJJ(this.f, true);
    }

    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!checkParams(params)) {
            return false;
        }
        Object obj = params[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        this.mListQueryType = iIntValue;
        if (iIntValue != 1) {
            if (iIntValue == 4) {
                loadMoreList(params);
            }
            return true;
        }
        refreshList(params);
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItem(Object obj, int i) {
        boolean zInsertItem = super.insertItem(obj, i);
        this.mListQueryType = 1;
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        LJIIJJI(Boolean.FALSE, this.h);
        return zInsertItem;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItemList(List<Aweme> list, int i) {
        boolean zInsertItemList = super.insertItemList(list, i);
        this.mListQueryType = 1;
        List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        LJIIJJI(Boolean.FALSE, this.h);
        return zInsertItemList;
    }

    @Override // X.C0G64
    public final void LJIILIIL(int i, Aweme newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        List<Aweme> arrayList = this.h;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() > i - 1) {
            arrayList.set(i, newData);
        } else {
            arrayList.add(newData);
        }
        this.h = arrayList;
        this.mListQueryType = 6;
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        LJIIJJI(Boolean.FALSE, this.h);
    }

    public final void LJIJJ(long j, boolean z) {
        IFeedLiveShareProfileApi iFeedLiveShareProfileApi = C414110G5m.LIZ;
        String keyword = this.e;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.a.add(C414110G5m.LIZ.getAwemeSearchLiveList(keyword, j, 12, "aweme_together_feed", "aweme_together_feed").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS80S0110000_9(this, z, 7), 24), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 191), 24)));
    }

    public final void LJIL(long j, boolean z) {
        IFeedLiveShareProfileApi iFeedLiveShareProfileApi = C414110G5m.LIZ;
        String keyword = this.e;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.a.add(C414110G5m.LIZ.getAwemeSearchVideoList(keyword, j, 12, "friend_room_search", "friend_room_search").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS80S0110000_9(this, z, 8), 24), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 192), 24)));
    }
}
