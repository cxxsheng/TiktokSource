package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13q0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20174513q0 extends ViewModel implements C1B8C, IAccountUserService.IAccountUserChangeListener {
    public final EntranceParam a;
    public final ListenAwemeFragmentVM b;

    @Override // X.C1B8C
    public final int E10() {
        return 6;
    }

    @Override // X.C1B8C
    public final void HG() {
    }

    @Override // X.C1B8C
    public final int HP0() {
        return 6;
    }

    public abstract AbstractC20195513tO Yk1();

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "listen_aweme_favourite_list";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        AccountProxyService.userService().removeUserChangeListener(this);
    }

    @Override // X.C1B8C
    public final boolean Jh1() {
        BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet;
        MutableLiveData<Boolean> mutableLiveData;
        AbstractC20195513tO abstractC20195513tOYk1 = Yk1();
        if (abstractC20195513tOYk1 != null && (enableReserveStatusSet = abstractC20195513tOYk1.w) != null && (mutableLiveData = enableReserveStatusSet.LIZIZ) != null) {
            return Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean Sp() {
        BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet;
        AbstractC20195513tO abstractC20195513tOYk1 = Yk1();
        if (abstractC20195513tOYk1 != null && (enableReserveStatusSet = abstractC20195513tOYk1.w) != null && enableReserveStatusSet.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean Z60() {
        BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet;
        MutableLiveData<Boolean> mutableLiveData;
        AbstractC20195513tO abstractC20195513tOYk1 = Yk1();
        if (abstractC20195513tOYk1 != null && (enableReserveStatusSet = abstractC20195513tOYk1.w) != null && (mutableLiveData = enableReserveStatusSet.LIZJ) != null) {
            return Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean z01() {
        BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet;
        AbstractC20195513tO abstractC20195513tOYk1 = Yk1();
        if (abstractC20195513tOYk1 != null && (enableReserveStatusSet = abstractC20195513tOYk1.w) != null && enableReserveStatusSet.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C1B8C
    public final void Uk1() {
        String str;
        AbstractC20195513tO abstractC20195513tOYk1 = Yk1();
        if (abstractC20195513tOYk1 != null) {
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("enter_from", "listen_video");
            pairArr[1] = TuplesKt.to("listen_biz_type", "listen_list");
            pairArr[2] = TuplesKt.to("is_preload", ProfileManager.VERSION);
            EntranceParam entranceParam = this.a;
            if (entranceParam == null || (str = entranceParam.s) == null) {
                str = "";
            }
            pairArr[3] = TuplesKt.to("previous_page", str);
            abstractC20195513tOYk1.sl1(MapsKt__MapsKt.hashMapOf(pairArr));
        }
    }

    @Override // X.C1B8C
    public final void Wq0() {
        String str;
        AbstractC20195513tO abstractC20195513tOYk1 = Yk1();
        if (abstractC20195513tOYk1 != null) {
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("enter_from", "listen_video");
            pairArr[1] = TuplesKt.to("listen_biz_type", "listen_list");
            pairArr[2] = TuplesKt.to("is_preload", ProfileManager.VERSION);
            EntranceParam entranceParam = this.a;
            if (entranceParam == null || (str = entranceParam.s) == null) {
                str = "";
            }
            pairArr[3] = TuplesKt.to("previous_page", str);
            abstractC20195513tOYk1.rl1(MapsKt__MapsKt.hashMapOf(pairArr));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        String str;
        EntranceParam entranceParam;
        AbstractC20195513tO abstractC20195513tOYk1 = Yk1();
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", "listen_video");
        pairArr[1] = TuplesKt.to("listen_biz_type", "listen_list");
        ListenAwemeFragmentVM listenAwemeFragmentVM = this.b;
        if (listenAwemeFragmentVM == null || (entranceParam = listenAwemeFragmentVM.a) == null || (str = entranceParam.s) == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("previous_page", str);
        abstractC20195513tOYk1.qU(MapsKt__MapsKt.hashMapOf(pairArr));
    }

    public AbstractC20174513q0(EntranceParam entranceParam, ListenAwemeNewPlayer player) {
        Intrinsics.checkNotNullParameter(entranceParam, "entranceParam");
        Intrinsics.checkNotNullParameter(player, "player");
        this.a = entranceParam;
        this.b = (ListenAwemeFragmentVM) new ViewModelProvider(player.LIZ).get(ListenAwemeFragmentVM.class);
        AccountProxyService.userService().addUserChangeListener(this);
    }
}
