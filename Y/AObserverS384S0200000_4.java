package Y;

import X.InterfaceC2223508gg;
import X.InterfaceC831630Wd4;
import android.view.View;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.detail.ui.PoiFlippedRestaurantVideoViewHolder;
import com.ss.android.ugc.aweme.detail.ui.PoiRankDetailFeedVideoViewHolder;
import com.ss.android.ugc.aweme.detail.ui.PoiRoomBookVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanFeedPlayerModeViewPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.videodetail.MixVideoListFragmentPanel;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AObserverS384S0200000_4 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS384S0200000_4 aObserverS384S0200000_4, Object obj) {
        ((InterfaceC2223508gg) ((View) aObserverS384S0200000_4.l0)).setupContent(((PoiFlippedRestaurantVideoViewHolder) aObserverS384S0200000_4.l1).mAweme);
    }

    public static final void onChanged$1(AObserverS384S0200000_4 aObserverS384S0200000_4, Object obj) {
        ((InterfaceC2223508gg) ((View) aObserverS384S0200000_4.l0)).setupContent(((PoiRankDetailFeedVideoViewHolder) aObserverS384S0200000_4.l1).mAweme);
    }

    public static final void onChanged$2(AObserverS384S0200000_4 aObserverS384S0200000_4, Object obj) {
        ((InterfaceC2223508gg) ((View) aObserverS384S0200000_4.l0)).setupContent(((PoiRoomBookVideoViewHolder) aObserverS384S0200000_4.l1).mAweme);
    }

    public static final void onChanged$6(AObserverS384S0200000_4 aObserverS384S0200000_4, Object obj) {
        if (((Boolean) ((Function1) aObserverS384S0200000_4.l0).invoke(obj)).booleanValue()) {
            ((MediatorLiveData) aObserverS384S0200000_4.l1).setValue(obj);
        }
    }

    public static final void onChanged$3(AObserverS384S0200000_4 aObserverS384S0200000_4, Object it) {
        String aid;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC831630Wd4 interfaceC831630Wd4 = (InterfaceC831630Wd4) aObserverS384S0200000_4.l0;
        Aweme aweme = ((DanFeedPlayerModeViewPresenter) aObserverS384S0200000_4.l1).c;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        ((DanFeedPlayerModeViewPresenter) aObserverS384S0200000_4.l1).U(interfaceC831630Wd4.LJFF(aid));
    }

    public static final void onChanged$4(AObserverS384S0200000_4 aObserverS384S0200000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MixVideoListFragmentPanel mixVideoListFragmentPanel = (MixVideoListFragmentPanel) aObserverS384S0200000_4.l0;
        mixVideoListFragmentPanel.P3 = true;
        mixVideoListFragmentPanel.w(((IFeedViewHolder) aObserverS384S0200000_4.l1).getAweme(), ((IFeedViewHolder) aObserverS384S0200000_4.l1).getVideoItemParams().getEventType(), 1, null);
    }

    public static final void onChanged$5(AObserverS384S0200000_4 aObserverS384S0200000_4, Object obj) {
        ArrayList arrayList = new ArrayList();
        String[] strArr = ((HeaderDetailActivity) aObserverS384S0200000_4.l1).a;
        if (strArr != null) {
            for (String str : strArr) {
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
                if (awemeById != null) {
                    arrayList.add(awemeById);
                }
            }
        }
        HashMap map = new HashMap();
        map.put("enter_method", "click_avatar_share_button");
        map.put("enter_from", "others_homepage");
        map.put("user_id", AccountProxyService.get().userService().getCurUserId());
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aObserverS384S0200000_4.l1;
        iShareUtilServiceLJJJLIIL.LJJJJI(headerDetailActivity, headerDetailActivity.w, arrayList, map);
        ((MutableLiveData) aObserverS384S0200000_4.l0).removeObserver(aObserverS384S0200000_4);
    }

    public AObserverS384S0200000_4(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
