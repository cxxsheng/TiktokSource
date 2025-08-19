package X;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import kotlin.Deprecated;

/* renamed from: X.1DZD, reason: invalid class name */
/* loaded from: classes44.dex */
public interface C1DZD extends IAbility {
    void B5();

    Aweme G4();

    boolean II0();

    InterfaceC2262711Dac IM0();

    RecyclerView LJIJI();

    int LJJJ();

    C1332540kfh LJJJJ();

    C10UV LLLI();

    C1296850jk8 Ld();

    Boolean Le1();

    ProfileViewModel Mh();

    Boolean P0();

    InterfaceC2262811Dam QK0();

    boolean SM0(boolean z);

    C2262931Day TK0();

    AbsPostAwemeModel Va1();

    Boolean cK();

    @Deprecated(message = "实验中；新方法用[IPostTabLocateAwemeAbility-getPostTabLocateAwemePresenter()]")
    PostLocateAwemePresenter ce1();

    PostAwemeAdapter getAwemeAdapter();

    String getEnterFrom();

    Integer getFollowStatus();

    String getPreviousPage();

    String getSecUserId();

    DmtStatusView getStatusView();

    String getTabName();

    User getUser();

    String getUserId();

    LiveData<LifecycleOwner> getViewLifecycleOwnerLiveData();

    C565660M0j gw();

    String hc();

    InterfaceC19288210Rh iZ0();

    Boolean isMyProfile();

    Boolean isViewValid();

    void kc1();

    void m4(boolean z);

    ViewGroup o3();

    AbsPostAwemeModel oT();

    ViewGroup rd();

    void setTabName(String str);

    Integer tA();

    Boolean tT();

    @Deprecated(message = "实验中；新方法用[IPostTabLocateAwemeAbility-getPostTabLocateAwemePresenter()]")
    PostLocateAwemePresenter v00();

    InterfaceC2262901Dav yb();

    C10NH z8();
}
