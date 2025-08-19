package X;

import Y.ACListenerS546S0100000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.mobile.EditProfileActivityV3;
import com.ss.android.ugc.aweme.mobile.v3.ui.EditGenderAndAgeAfterLoginFragment;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC819390VyQ extends Fragment implements WeakHandler.IHandler, C108Q, InterfaceC539680KzL, SceneInterface {
    public boolean c;
    public boolean d;
    public AlertDialog e;
    public WeakHandler f;
    public UserPresenter g;
    public C1516005pr h;

    public abstract void AV(Bundle bundle);

    public abstract int getLayoutId();

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mobile/v3/ui/BaseEditFragment";
    }

    public String getSceneSimpleName() {
        return "BaseEditFragment";
    }

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
    }

    public void saveNickname() {
    }

    public void vV(String str) {
    }

    public final EditProfileActivityV3 zV() {
        FragmentActivity activity = getActivity();
        if (activity instanceof EditProfileActivityV3) {
            return (EditProfileActivityV3) activity;
        }
        return null;
    }

    public void uV() {
        this.c = true;
        DmtToast.makePositiveToast(getActivity(), R.string.__res_0x7f1101c2).show();
    }

    public final boolean BV() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            int iPx2dip = UIUtils.px2dip(appContextManager.getApplicationContext(), displayMetrics.widthPixels);
            int iPx2dip2 = UIUtils.px2dip(appContextManager.getApplicationContext(), displayMetrics.heightPixels);
            if (iPx2dip <= 360 && iPx2dip2 <= 812) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void saveProfile() {
        EditProfileActivityV3 editProfileActivityV3ZV = zV();
        if (editProfileActivityV3ZV != null) {
            editProfileActivityV3ZV.X3(null, false);
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            return;
        }
        C819580Vyj c819580VyjLIZ = C819330VyK.LIZ(getActivity());
        EditProfileActivityV3 editProfileActivityV3ZV2 = zV();
        if (editProfileActivityV3ZV2 != null) {
            editProfileActivityV3ZV2.Z3(getString(R.string.__res_0x7f115dd2), true);
        }
        saveNickname();
        C1516005pr c1516005pr = this.h;
        if (c1516005pr != null && this.d) {
            c1516005pr.LIZ.uploadAvatar();
        } else {
            c819580VyjLIZ.LIZIZ(null);
            UserPresenter userPresenter = this.g;
            if (userPresenter != null) {
                userPresenter.updateUserInfo(c819580VyjLIZ.LIZ());
            }
        }
        EventBusWrapper.post(new C819420VyT());
    }

    public void wV() {
        EditProfileActivityV3 editProfileActivityV3ZV = zV();
        if (editProfileActivityV3ZV != null) {
            editProfileActivityV3ZV.Z3(null, false);
        }
        EditProfileActivityV3 editProfileActivityV3ZV2 = zV();
        if (editProfileActivityV3ZV2 != null) {
            if (Intrinsics.areEqual(editProfileActivityV3ZV2.b, "EditProfileWithStoryFragment")) {
                editProfileActivityV3ZV2.X3(null, false);
                FragmentTransaction fragmentTransactionBeginTransaction = editProfileActivityV3ZV2.getSupportFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.replace(R.id.kok, new EditGenderAndAgeAfterLoginFragment());
                editProfileActivityV3ZV2.b = "EditGenderAndAgeAfterLoginFragment";
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                editProfileActivityV3ZV2.a4(2);
                return;
            }
            editProfileActivityV3ZV2.finish();
        }
    }

    public final void xV() {
        if (!AccountProxyService.userService().isNullUid(AccountProxyService.userService().getCurUserId())) {
            saveProfile();
            return;
        }
        EditProfileActivityV3 editProfileActivityV3ZV = zV();
        if (editProfileActivityV3ZV == null || !editProfileActivityV3ZV.isActive()) {
            return;
        }
        if (this.e == null) {
            EditProfileActivityV3 editProfileActivityV3ZV2 = zV();
            Intrinsics.checkNotNull(editProfileActivityV3ZV2);
            AlertDialog.Builder builder = new AlertDialog.Builder(editProfileActivityV3ZV2);
            builder.setTitle(R.string.__res_0x7f11541b);
            builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0VyR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.setPositiveButton(R.string.__res_0x7f111e82, new ACListenerS546S0100000_19(this, 37));
            this.e = builder.create();
        }
        AlertDialog alertDialog = this.e;
        if (alertDialog == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
    }

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(String str) {
        this.d = true;
        vV(str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean("avatar_set", this.c);
        super.onSaveInstanceState(outState);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        EditProfileActivityV3 editProfileActivityV3ZV;
        if (message == null) {
            return;
        }
        Object obj = message.obj;
        if (obj instanceof Exception) {
            return;
        }
        if (obj instanceof User) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            User user = (User) obj;
            AccountProxyService.userService().updateCurUser(user, user.getUpdateUserFrom());
        }
        EditProfileActivityV3 editProfileActivityV3ZV2 = zV();
        if (editProfileActivityV3ZV2 != null && editProfileActivityV3ZV2.isActive() && (editProfileActivityV3ZV = zV()) != null) {
            editProfileActivityV3ZV.Z3(null, false);
        }
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception exc) {
        EditProfileActivityV3 editProfileActivityV3ZV = zV();
        if (editProfileActivityV3ZV != null && editProfileActivityV3ZV.isActive() && this.h != null) {
            if ((exc instanceof ApiServerException) && ((ApiException) exc).getErrorCode() == 20022) {
                MobClickCombiner.onEvent(getActivity(), "profile_image_setting", "review_failure");
            }
            C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f1101c1);
        }
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
        EditProfileActivityV3 editProfileActivityV3ZV = zV();
        if (editProfileActivityV3ZV != null && editProfileActivityV3ZV.isActive()) {
            if (avatarUri != null && this.h != null) {
                C819330VyK.LIZ(getActivity()).LIZIZ(avatarUri);
                UserPresenter userPresenter = this.g;
                if (userPresenter != null) {
                    userPresenter.updateUserInfo(C819330VyK.LIZ(getActivity()).LIZ());
                    return;
                }
                return;
            }
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f1101c1).show();
        }
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
        EditProfileActivityV3 editProfileActivityV3ZV = zV();
        if (editProfileActivityV3ZV != null && editProfileActivityV3ZV.isActive()) {
            EditProfileActivityV3 editProfileActivityV3ZV2 = zV();
            if (editProfileActivityV3ZV2 != null) {
                editProfileActivityV3ZV2.Z3(null, false);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
        }
    }

    public void onUserUpdateFailed(Exception exc, int i) {
        EditProfileActivityV3 editProfileActivityV3ZV = zV();
        if (editProfileActivityV3ZV != null && editProfileActivityV3ZV.isActive() && this.g != null) {
            EditProfileActivityV3 editProfileActivityV3ZV2 = zV();
            if (editProfileActivityV3ZV2 != null) {
                editProfileActivityV3ZV2.Z3(null, false);
            }
            if (this.h != null && (exc instanceof ApiServerException) && ((ApiException) exc).getErrorCode() == 20022) {
                MobClickCombiner.onEvent(getActivity(), "profile_image_setting", "review_failure");
            }
            C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f1170f7);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            z = bundle.getBoolean("avatar_set");
        } else {
            z = false;
        }
        this.c = z;
        UserPresenter userPresenter = new UserPresenter();
        this.g = userPresenter;
        userPresenter.bindView(this);
        C1516005pr c1516005pr = new C1516005pr();
        this.h = c1516005pr;
        c1516005pr.LIZ.bindView(this);
        C1516005pr c1516005pr2 = this.h;
        if (c1516005pr2 != null) {
            c1516005pr2.LIZ.initHeadUploadHelper(getActivity(), this);
        }
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BaseEditFragment_onViewCreated_weakHandler");
        this.f = weakHandler;
        if (!(!AccountProxyService.userService().isNullUid(AccountProxyService.userService().getCurUserId()))) {
            AccountProxyService.userService().checkIn();
            AccountProxyService.userService().queryUser(this.f, "BaseEditFragment_onViewCreated");
            EditProfileActivityV3 editProfileActivityV3ZV = zV();
            if (editProfileActivityV3ZV != null) {
                editProfileActivityV3ZV.Z3(getString(R.string.__res_0x7f11541a), true);
            }
        }
        AV(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(getLayoutId(), (ViewGroup) null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        C1516005pr c1516005pr = this.h;
        if (c1516005pr == null || c1516005pr.LIZ.onActivityResult(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    public void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        C819350VyM c819350VyM;
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 2) {
            onHitIllegalMsg(toast, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(toast, z);
        }
        EditProfileActivityV3 editProfileActivityV3ZV = zV();
        if (editProfileActivityV3ZV != null && editProfileActivityV3ZV.isActive()) {
            EditProfileActivityV3 editProfileActivityV3ZV2 = zV();
            if (editProfileActivityV3ZV2 != null) {
                editProfileActivityV3ZV2.Z3(null, false);
            }
            if (i2 != 0) {
                if (i2 != 4) {
                    if (i2 != 112) {
                        if (i == 0) {
                            DmtToast.makePositiveToast(getActivity(), R.string.__res_0x7f1101c0).show();
                            return;
                        }
                        return;
                    }
                    wV();
                    return;
                }
                uV();
                return;
            }
            EditProfileActivityV3 editProfileActivityV3ZV3 = zV();
            if (editProfileActivityV3ZV3 != null && (c819350VyM = editProfileActivityV3ZV3.c) != null) {
                c819350VyM.onEvent(getActivity(), "register_finish");
            }
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            activity.setResult(-1);
        }
    }
}
