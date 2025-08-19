package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.collection.WeakHandler;
import com.im.platform.aweme.account.AccountAbilityImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.service.XTabMallDotService;
import com.ss.android.ugc.aweme.experiment.ProfileUrgeLiveExperiment;
import com.ss.android.ugc.aweme.favorites.impl.FavoritesServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarEditBottomDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.IOrderNoticeXTabService;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.favorites.IFavoritesService;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.BlockStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import io.reactivex.Single;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Ayi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201211Ayi implements InterfaceC1850430y90 {
    public static final C2201211Ayi LIZ = new C2201211Ayi();
    public static final IProfileService LIZIZ = ProfileServiceImpl.LIZ();

    @Override // X.InterfaceC1850430y90
    public final void LJ() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJII() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJIJ() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJIJJLI() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJ() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJIFFI() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJII() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJIIJ() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJIIJZLJL() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJIIZ() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJIJIL() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJIL() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJIZ() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJJJ() {
    }

    @Override // X.InterfaceC1850430y90
    public final void LJIIZILJ() {
        int i = C471110ISs.LIZ;
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJIII() {
    }

    @Override // X.InterfaceC1850430y90
    public final boolean LIZ() {
        return C1AVY.b.LIZ();
    }

    @Override // X.InterfaceC1850430y90
    public final boolean LJIIJ() {
        return ProfileUrgeLiveExperiment.LIZ();
    }

    @Override // X.InterfaceC1850430y90
    public final void LJIILJJIL() {
        ProfileServiceImpl.LIZ().refreshUserProfile(null);
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJIIZI() {
        EventBusWrapper.post(new Object() { // from class: X.1Ayn
        });
    }

    @Override // X.InterfaceC1850430y90
    public final long LJJIJ() {
        UserVirtualCharacterStruct userVirtualCharacterStruct = C1AVY.b.LJIIIZ().LIZ;
        if (userVirtualCharacterStruct != null) {
            return userVirtualCharacterStruct.avatarVersion;
        }
        return 0L;
    }

    @Override // X.InterfaceC1850430y90
    public final boolean LJJIJIIJIL() {
        return C1AVY.b.LJIIIZ().LJFF();
    }

    @Override // X.InterfaceC1850430y90
    public final Single LJJJ() {
        return C19270310Kk.LIZIZ.LIZJ().LIZIZ(1, "im_read_status_show");
    }

    @Override // X.InterfaceC1850430y90
    public final boolean LJJJI() {
        return C1AVY.b.LJIIIZ().LJ();
    }

    @Override // X.InterfaceC1850430y90
    public final C1854540yFd LIZJ() {
        InterfaceC414170G5s profilePushSettingManager = LIZIZ.getProfilePushSettingManager();
        Intrinsics.checkNotNullParameter(profilePushSettingManager, "<this>");
        return new C1854540yFd(profilePushSettingManager);
    }

    @Override // X.InterfaceC1850430y90
    public final void LIZLLL() {
        IOrderNoticeXTabService iOrderNoticeXTabServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IOrderNoticeXTabService.class, false);
        if (serviceFromMap != null) {
            iOrderNoticeXTabServiceLIZ = (IOrderNoticeXTabService) serviceFromMap;
        } else {
            iOrderNoticeXTabServiceLIZ = XTabMallDotService.LIZ();
        }
        iOrderNoticeXTabServiceLIZ.LIZLLL();
    }

    @Override // X.InterfaceC1850430y90
    public final User LJI(Object obj) {
        UserResponse userResponse;
        if (!(obj instanceof UserResponse) || (userResponse = (UserResponse) obj) == null) {
            return null;
        }
        return userResponse.getUser();
    }

    @Override // X.InterfaceC1850430y90
    public final boolean LJIIIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return ProfileServiceImpl.LIZ().isInstalledCardEntry(2, user);
    }

    @Override // X.InterfaceC1850430y90
    public final boolean LJJIJLIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return C1AVY.b.LJIILL(user).LJ();
    }

    @Override // X.InterfaceC1850430y90
    public final Integer LJIILIIL(Object obj) {
        BlockStruct blockStruct;
        if (!(obj instanceof BlockStruct) || (blockStruct = (BlockStruct) obj) == null) {
            return null;
        }
        return Integer.valueOf(blockStruct.getBlockStatus());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    @Override // X.InterfaceC1850430y90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC1023460cdB<com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.FeedItemList> LJJI(com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub r4) {
        /*
            r3 = this;
            X.11Fk r2 = X.C19512111Fk.LIZIZ
            if (r4 == 0) goto L28
            int[] r1 = X.C1326110kVK.LIZ
            int r0 = r4.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L24;
                case 2: goto L21;
                case 3: goto L1e;
                case 4: goto L1b;
                case 5: goto L18;
                case 6: goto L15;
                default: goto Lf;
            }
        Lf:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L15:
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r0 = com.ss.android.ugc.aweme.profile.ui.AwemeListFragment.AwemeListCategory.Collection
            goto L26
        L18:
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r0 = com.ss.android.ugc.aweme.profile.ui.AwemeListFragment.AwemeListCategory.PrivateAweme
            goto L26
        L1b:
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r0 = com.ss.android.ugc.aweme.profile.ui.AwemeListFragment.AwemeListCategory.FavoriteMy
            goto L26
        L1e:
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r0 = com.ss.android.ugc.aweme.profile.ui.AwemeListFragment.AwemeListCategory.FavoriteOther
            goto L26
        L21:
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r0 = com.ss.android.ugc.aweme.profile.ui.AwemeListFragment.AwemeListCategory.PublishMine
            goto L26
        L24:
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r0 = com.ss.android.ugc.aweme.profile.ui.AwemeListFragment.AwemeListCategory.PublishOther
        L26:
            if (r0 != 0) goto L2a
        L28:
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r0 = com.ss.android.ugc.aweme.profile.ui.AwemeListFragment.AwemeListCategory.FavoriteMy
        L2a:
            X.0cdB r0 = r2.getAwemeModel(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2201211Ayi.LJJI(com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub):X.0cdB");
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJJIL(Map<String, String> map, JSONObject jSONObject) {
        ProfileMobEvent.LIZJ(ProfileMobEvent.Name.enter_chat, map, jSONObject);
    }

    @Override // X.InterfaceC1850430y90
    public final AbstractC1023460cdB<User, FollowerItemList> createFollowerFetchModel(String str, String str2) {
        return C19512111Fk.LIZIZ.createFollowerFetchModel(str, str2);
    }

    @Override // X.InterfaceC1850430y90
    public final void LIZIZ(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        IFavoritesService iFavoritesServiceLIZ = FavoritesServiceImpl.LIZ();
        if (iFavoritesServiceLIZ != null) {
            iFavoritesServiceLIZ.LIZIZ(context, bundle);
        }
    }

    @Override // X.InterfaceC1850430y90
    public final String LJIIIIZZ(IMUser iMUser, Context context) {
        return C19512111Fk.LIZIZ.getBlockService().LJFF(context);
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJIJL(TransmitHandler transmitHandler, String str, String str2, int i) {
        C19512111Fk.LIZIZ.queryProfileResponseWithDoubleId(transmitHandler, str, str2, null, i, -1);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0KzK] */
    @Override // X.InterfaceC1850430y90
    public final C539670KzK LJFF(Activity activity, Fragment fragment, WeakHandler weakHandler, InterfaceC2201251Aym interfaceC2201251Aym) {
        C2201241Ayl c2201241Ayl;
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        if (interfaceC2201251Aym != null) {
            c2201241Ayl = new C2201241Ayl(interfaceC2201251Aym);
        } else {
            c2201241Ayl = null;
        }
        final InterfaceC539640KzH interfaceC539640KzHCreateHeadUploadHelper = c19512111Fk.createHeadUploadHelper(activity, fragment, weakHandler, c2201241Ayl);
        Intrinsics.checkNotNullParameter(interfaceC539640KzHCreateHeadUploadHelper, "<this>");
        return new InterfaceC1833140xh7() { // from class: X.0KzK
            public final InterfaceC539640KzH LIZ;

            @Override // X.C15EJ
            public final Object LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1833140xh7
            public final void LJJIJ() {
                this.LIZIZ.LJJIJ();
            }

            @Override // X.InterfaceC1833140xh7
            public final void dismissProgressDialog() {
                this.LIZIZ.dismissProgressDialog();
            }

            {
                this.LIZ = this.LIZIZ;
            }

            @Override // X.InterfaceC1833140xh7
            public final void LJIIJ(int i) {
                this.LIZIZ.LJIIJ(i);
            }

            @Override // X.InterfaceC1833140xh7
            public final void LJJIII(String str) {
                this.LIZIZ.LJIILJJIL(str, null);
            }

            @Override // X.InterfaceC1833140xh7
            public final boolean onActivityResult(int i, int i2, Intent intent) {
                return this.LIZIZ.onActivityResult(i, i2, intent);
            }
        };
    }

    @Override // X.InterfaceC1850430y90
    public final void LJIJI(FragmentActivity context, User user, WeakHandler weakHandler, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(weakHandler, "weakHandler");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ProfileServiceImpl.LIZ().showBlockSeeMeDialog(context, user, weakHandler, null, null, enterFrom, 3);
    }

    @Override // X.InterfaceC1850430y90
    public final void LJJIJIIJI(Activity activity, GroupAvatarEditBottomDialog groupAvatarEditBottomDialog, View view, final InterfaceC2201231Ayk hooker) {
        FragmentActivity activity2;
        Intrinsics.checkNotNullParameter(hooker, "hooker");
        InterfaceC539680KzL interfaceC539680KzL = new InterfaceC539680KzL() { // from class: X.1Ayj
            @Override // X.InterfaceC539680KzL
            public final void onAvatarUploadFailed(Exception exc) {
                hooker.onAvatarUploadFailed(exc);
            }

            @Override // X.InterfaceC539680KzL
            public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
                hooker.LIZ();
            }

            @Override // X.InterfaceC539680KzL
            public final void onChooseAvatarSuccess(String str) {
                hooker.onChooseAvatarSuccess(str);
            }
        };
        InterfaceC2201201Ayh interfaceC2201201AyhNewAvatarPresenter = C19512111Fk.LIZIZ.newAvatarPresenter();
        interfaceC2201201AyhNewAvatarPresenter.bindView(interfaceC539680KzL);
        if (groupAvatarEditBottomDialog != null && (activity2 = groupAvatarEditBottomDialog.getActivity()) != null) {
            activity = activity2;
        }
        C539650KzI c539650KzI = new C539650KzI(11, activity, view, AccountAbilityImpl.LIZ.getCurUser());
        c539650KzI.LJI = true;
        c539650KzI.LJII = groupAvatarEditBottomDialog;
        c539650KzI.LJ = "profile_edit";
        c539650KzI.LJFF = "click_head";
        interfaceC2201201AyhNewAvatarPresenter.enableGalleryActivityAnimation(true);
        interfaceC2201201AyhNewAvatarPresenter.onClickAvatarImage(c539650KzI);
    }

    @Override // X.InterfaceC1850430y90
    public final void LJIL(String str, Activity activity, Video video, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C19512111Fk.LIZIZ.downloadVideo(str, activity, "", video, function1, function0);
    }
}
