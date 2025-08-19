package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13q3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20174813q3 extends ViewModel implements C1B8C {
    public final EntranceParam a;
    public final ListenAwemeNewPlayer b;
    public ItemTouchHelper c;
    public boolean d;
    public long e;
    public final ListenAwemeFragmentVM f;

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

    @Override // X.C1B8C
    public final boolean Jh1() {
        BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet;
        MutableLiveData<Boolean> mutableLiveData;
        AbstractC20195513tO abstractC20195513tO = this.f.c;
        if (abstractC20195513tO != null && (enableReserveStatusSet = abstractC20195513tO.w) != null && (mutableLiveData = enableReserveStatusSet.LIZIZ) != null) {
            return Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean Sp() {
        BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet;
        AbstractC20195513tO abstractC20195513tO = this.f.c;
        if (abstractC20195513tO != null && (enableReserveStatusSet = abstractC20195513tO.w) != null && enableReserveStatusSet.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean Z60() {
        BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet;
        MutableLiveData<Boolean> mutableLiveData;
        AbstractC20195513tO abstractC20195513tO = this.f.c;
        if (abstractC20195513tO != null && (enableReserveStatusSet = abstractC20195513tO.w) != null && (mutableLiveData = enableReserveStatusSet.LIZJ) != null) {
            return Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean z01() {
        BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet;
        AbstractC20195513tO abstractC20195513tO = this.f.c;
        if (abstractC20195513tO != null && (enableReserveStatusSet = abstractC20195513tO.w) != null && enableReserveStatusSet.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C1B8C
    public final void Uk1() {
        String str;
        AbstractC20195513tO abstractC20195513tO = this.f.c;
        if (abstractC20195513tO != null) {
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("enter_from", "listen_video");
            pairArr[1] = TuplesKt.to("listen_biz_type", "listen_list");
            pairArr[2] = TuplesKt.to("is_preload", ProfileManager.VERSION);
            EntranceParam entranceParam = this.a;
            if (entranceParam == null || (str = entranceParam.s) == null) {
                str = "";
            }
            pairArr[3] = TuplesKt.to("previous_page", str);
            abstractC20195513tO.sl1(MapsKt__MapsKt.hashMapOf(pairArr));
        }
    }

    @Override // X.C1B8C
    public final void Wq0() {
        String str;
        AbstractC20195513tO abstractC20195513tO = this.f.c;
        if (abstractC20195513tO != null) {
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("enter_from", "listen_video");
            pairArr[1] = TuplesKt.to("listen_biz_type", "listen_list");
            pairArr[2] = TuplesKt.to("is_preload", ProfileManager.VERSION);
            EntranceParam entranceParam = this.a;
            if (entranceParam == null || (str = entranceParam.s) == null) {
                str = "";
            }
            pairArr[3] = TuplesKt.to("previous_page", str);
            abstractC20195513tO.rl1(MapsKt__MapsKt.hashMapOf(pairArr));
        }
    }

    public C20174813q3(EntranceParam entranceParam, ListenAwemeNewPlayer player) {
        Intrinsics.checkNotNullParameter(entranceParam, "entranceParam");
        Intrinsics.checkNotNullParameter(player, "player");
        this.a = entranceParam;
        this.b = player;
        this.f = (ListenAwemeFragmentVM) new ViewModelProvider(player.LIZ).get(ListenAwemeFragmentVM.class);
    }
}
