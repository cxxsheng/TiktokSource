package X;

import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.widgets.ListenAwemeFollowUserBtn;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184841AVz extends ListenAwemeBasePresenter {
    public ListenAwemeFollowUserBtn i;
    public C19442610vF j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2184841AVz(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(final C20140813kZ c20140813kZ) throws Resources.NotFoundException {
        ListenAwemeFollowUserBtn listenAwemeFollowUserBtn;
        String uid;
        Aweme aweme;
        User author;
        Aweme aweme2;
        Aweme aweme3;
        User author2;
        View view = getView();
        User author3 = null;
        if (view instanceof ListenAwemeFollowUserBtn) {
            listenAwemeFollowUserBtn = (ListenAwemeFollowUserBtn) view;
        } else {
            listenAwemeFollowUserBtn = null;
        }
        this.i = listenAwemeFollowUserBtn;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
        if (c20140813kZ != null && (aweme3 = c20140813kZ.getAweme()) != null && (author2 = aweme3.getAuthor()) != null) {
            uid = author2.getUid();
        } else {
            uid = null;
        }
        if (iAccountUserServiceUserService.isMe(uid)) {
            ListenAwemeFollowUserBtn listenAwemeFollowUserBtn2 = this.i;
            if (listenAwemeFollowUserBtn2 != null) {
                listenAwemeFollowUserBtn2.setVisibility(8);
                return;
            }
            return;
        }
        ListenAwemeFollowUserBtn listenAwemeFollowUserBtn3 = this.i;
        boolean z = false;
        if (listenAwemeFollowUserBtn3 != null) {
            listenAwemeFollowUserBtn3.setVisibility(0);
        }
        final ListenAwemeFollowUserBtn listenAwemeFollowUserBtn4 = this.i;
        if (listenAwemeFollowUserBtn4 != null) {
            C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) listenAwemeFollowUserBtn4, (InterfaceC19442910vI) new C19321610bj() { // from class: X.0l9h
                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int LIZ() {
                    return 596;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getEnterFrom() {
                    return "listen_video";
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getEnterMethod() {
                    return "click_follow";
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String LIZJ() {
                    Aweme aweme4;
                    String groupIdForMob;
                    C20140813kZ c20140813kZ2 = c20140813kZ;
                    if (c20140813kZ2 == null || (aweme4 = c20140813kZ2.getAweme()) == null || (groupIdForMob = aweme4.getGroupIdForMob()) == null) {
                        return "";
                    }
                    return groupIdForMob;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getPreviousPage() {
                    EntranceParam entranceParam;
                    String str;
                    ListenAwemeFragmentVM listenAwemeFragmentVMU = this.U();
                    if (listenAwemeFragmentVMU == null || (entranceParam = listenAwemeFragmentVMU.a) == null || (str = entranceParam.a) == null) {
                        return "";
                    }
                    return str;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getTabName() {
                    EntranceParam entranceParam;
                    String str;
                    ListenAwemeFragmentVM listenAwemeFragmentVMU = this.U();
                    if (listenAwemeFragmentVMU == null || (entranceParam = listenAwemeFragmentVMU.a) == null || (str = entranceParam.p) == null) {
                        return "";
                    }
                    return str;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int LIZIZ() {
                    EntranceParam entranceParam;
                    String str;
                    ListenAwemeFragmentVM listenAwemeFragmentVMU = this.U();
                    if (listenAwemeFragmentVMU == null || (entranceParam = listenAwemeFragmentVMU.a) == null || (str = entranceParam.a) == null) {
                        return -1;
                    }
                    switch (str.hashCode()) {
                        case -1289597002:
                            if (!str.equals("homepage_familiar")) {
                                return -1;
                            }
                            return 24;
                        case -1271119582:
                            if (!str.equals("homepage_follow")) {
                                return -1;
                            }
                            return 25;
                        case -562830579:
                            if (!str.equals("personal_homepage")) {
                                return -1;
                            }
                            return 31;
                        case 3052376:
                            if (!str.equals("chat")) {
                                return -1;
                            }
                            return 27;
                        case 809483594:
                            if (!str.equals("others_homepage")) {
                                return -1;
                            }
                            return 19;
                        case 1691937916:
                            if (!str.equals("homepage_hot")) {
                                return -1;
                            }
                            return 13;
                        default:
                            return -1;
                    }
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final void LJ(int i, User user) {
                    String groupIdForMob;
                    String str;
                    EntranceParam entranceParam;
                    EntranceParam entranceParam2;
                    Aweme aweme4;
                    Intrinsics.checkNotNullParameter(user, "user");
                    if (i != 0) {
                        FollowUserEvent followUserEvent = new FollowUserEvent("follow");
                        followUserEvent.LIZJ = "listen_video";
                        followUserEvent.LJJJJZI = getPreviousPage();
                        followUserEvent.LJJLI = "click_follow";
                        String uid2 = user.getUid();
                        followUserEvent.LJJJLL = uid2;
                        followUserEvent.LLFII = uid2;
                        C20140813kZ c20140813kZ2 = c20140813kZ;
                        if (c20140813kZ2 != null && (aweme4 = c20140813kZ2.getAweme()) != null) {
                            groupIdForMob = aweme4.getGroupIdForMob();
                        } else {
                            groupIdForMob = null;
                        }
                        followUserEvent.LJJIIJZLJL = groupIdForMob;
                        HashMap map = new HashMap();
                        C2184841AVz c2184841AVz = this;
                        ListenAwemeFragmentVM listenAwemeFragmentVMU = c2184841AVz.U();
                        if (listenAwemeFragmentVMU == null || (entranceParam2 = listenAwemeFragmentVMU.a) == null || (str = entranceParam2.b) == null) {
                            str = "";
                        }
                        map.put("previous_method", str);
                        ListenAwemeFragmentVM listenAwemeFragmentVMU2 = c2184841AVz.U();
                        if (listenAwemeFragmentVMU2 != null && (entranceParam = listenAwemeFragmentVMU2.a) != null) {
                            map.putAll(C8357038e.LIZ(entranceParam));
                        }
                        followUserEvent.appendExtraParams(map);
                        followUserEvent.post();
                    }
                }
            }, false);
            this.j = c19442610vF;
            if (c20140813kZ != null && (aweme2 = c20140813kZ.getAweme()) != null) {
                author3 = aweme2.getAuthor();
            }
            c19442610vF.LJ(author3);
            C19442610vF c19442610vF2 = this.j;
            if (c19442610vF2 != null) {
                c19442610vF2.e = new InterfaceC19443510vO() { // from class: X.1AW0
                    @Override // X.InterfaceC19443510vO
                    public final void LIZ(FollowStatus followStatus) {
                        boolean z2;
                        ListenAwemeFollowUserBtn listenAwemeFollowUserBtn5 = listenAwemeFollowUserBtn4;
                        if (followStatus.getFollowStatus() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        listenAwemeFollowUserBtn5.setClickable(z2);
                    }
                };
            }
            if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null && (author = aweme.getAuthor()) != null) {
                listenAwemeFollowUserBtn4.LJIIIZ(author.getFollowStatus(), author.getFollowerStatus());
                if (author.getFollowStatus() == 0) {
                    z = true;
                }
                listenAwemeFollowUserBtn4.setClickable(z);
            }
        }
    }
}
