package X;

import Y.AObjectS165S0100000_28;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import com.ss.android.ugc.aweme.teen.profile.awemelist.work.TeenWorkAwemeListViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0jxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305000jxH extends TeenAwemeListFragment {
    public static final /* synthetic */ int z = 0;
    public InterfaceC1305010jxI v;
    public final String w;
    public final int x;
    public final AObjectS165S0100000_28 y;

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/awemelist/work/TeenWorkAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenWorkAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final int AV() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final String BV() {
        return this.w;
    }

    public final TeenWorkAwemeListViewModel OV() {
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK instanceof TeenWorkAwemeListViewModel) {
            return (TeenWorkAwemeListViewModel) abstractC1304410jwK;
        }
        return null;
    }

    public C1305000jxH() {
        super(0);
        this.w = "TeenWorkAwemeListFragment";
        this.x = 5;
        this.y = new AObjectS165S0100000_28(this, 207);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void GV() {
        super.GV();
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d36a7, (ViewGroup) null);
        DmtStatusView.Builder builder = this.n;
        if (builder != null) {
            builder.LJFF(viewInflate);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        MutableLiveData<C1305130jxU<Aweme>> mutableLiveData;
        super.onDestroyView();
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null && (mutableLiveData = abstractC1304410jwK.w) != null) {
            mutableLiveData.removeObserver(this.y);
        }
    }

    @Subscribe
    public final void onChangeCollectEvent(C1305070jxO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TeenWorkAwemeListViewModel teenWorkAwemeListViewModelOV = OV();
        if (teenWorkAwemeListViewModelOV != null) {
            teenWorkAwemeListViewModelOV.onChangeCollectEvent(event);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeAndBlockEvent(SubscribeAndBlockEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TeenWorkAwemeListViewModel teenWorkAwemeListViewModelOV = OV();
        if (teenWorkAwemeListViewModelOV != null) {
            teenWorkAwemeListViewModelOV.onSubscribeAndBlockEvent(event);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoDiggEvent(DiggChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TeenWorkAwemeListViewModel teenWorkAwemeListViewModelOV = OV();
        if (teenWorkAwemeListViewModelOV != null) {
            teenWorkAwemeListViewModelOV.onVideoDiggEvent(event);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void HV(Bundle bundle) {
        MutableLiveData<C1305130jxU<Aweme>> mutableLiveData;
        this.o = (AbstractC1304410jwK) ViewModelProviders.of(this).get(TeenWorkAwemeListViewModel.class);
        super.HV(bundle);
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null && (mutableLiveData = abstractC1304410jwK.w) != null) {
            mutableLiveData.observeForever(this.y);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void IV(Integer num) {
        User user;
        User user2;
        super.IV(num);
        if (num != null) {
            if (num.intValue() == 0) {
                InterfaceC1305010jxI interfaceC1305010jxI = this.v;
                if (interfaceC1305010jxI != null) {
                    interfaceC1305010jxI.LIZ();
                }
                TeenWorkAwemeListViewModel teenWorkAwemeListViewModelOV = OV();
                if (teenWorkAwemeListViewModelOV != null && (user2 = teenWorkAwemeListViewModelOV.z) != null && ModelExtKt.LJII(user2)) {
                    DmtStatusView statusView = getStatusView();
                    if (statusView != null) {
                        statusView.showError2();
                        return;
                    }
                    return;
                }
                DmtStatusView statusView2 = getStatusView();
                if (statusView2 == null) {
                    return;
                }
                statusView2.reset(true);
                return;
            }
            if (num.intValue() == -2) {
                InterfaceC1305010jxI interfaceC1305010jxI2 = this.v;
                if (interfaceC1305010jxI2 != null) {
                    interfaceC1305010jxI2.LIZIZ(this.g);
                }
                DmtStatusView statusView3 = getStatusView();
                if (statusView3 == null) {
                    return;
                }
                statusView3.showError();
                return;
            }
        }
        InterfaceC1305010jxI interfaceC1305010jxI3 = this.v;
        if (interfaceC1305010jxI3 != null) {
            interfaceC1305010jxI3.LIZIZ(this.g);
        }
        TeenWorkAwemeListViewModel teenWorkAwemeListViewModelOV2 = OV();
        if (teenWorkAwemeListViewModelOV2 != null && (user = teenWorkAwemeListViewModelOV2.z) != null && ModelExtKt.LJII(user)) {
            DmtStatusView statusView4 = getStatusView();
            if (statusView4 == null) {
                return;
            }
            statusView4.showError2();
            return;
        }
        DmtStatusView statusView5 = getStatusView();
        if (statusView5 == null) {
            return;
        }
        statusView5.showEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void NV(List<? extends Aweme> list, boolean z2) {
        String aid;
        Aweme aweme;
        List<T> list2;
        Aweme aweme2;
        User user;
        TeenWorkAwemeListViewModel teenWorkAwemeListViewModelOV = OV();
        if (teenWorkAwemeListViewModelOV != null && (user = teenWorkAwemeListViewModelOV.z) != null && ModelExtKt.LJII(user)) {
            C874390YBu c874390YBu = this.l;
            if (c874390YBu != null) {
                c874390YBu.setData(CollectionsKt__CollectionsKt.emptyList());
            }
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                statusView.showError2();
                return;
            }
            return;
        }
        if (z2) {
            C874390YBu c874390YBu2 = this.l;
            String aid2 = null;
            if (c874390YBu2 != null && (list2 = c874390YBu2.mItems) != 0 && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (list != 0 && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                aid2 = aweme.getAid();
            }
            if (aid != null && Intrinsics.areEqual(aid, aid2)) {
                C874390YBu c874390YBu3 = this.l;
                if (c874390YBu3 == null) {
                    return;
                }
                c874390YBu3.LLLLZI(list);
                return;
            }
            C874390YBu c874390YBu4 = this.l;
            if (c874390YBu4 == null) {
                return;
            }
            c874390YBu4.setData(list);
            return;
        }
        C874390YBu c874390YBu5 = this.l;
        if (c874390YBu5 == null) {
            return;
        }
        c874390YBu5.mItems = list;
    }
}
