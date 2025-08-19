package Y;

import X.C10WM;
import X.C10WN;
import X.C10X9;
import X.C10ZV;
import X.C19297910Va;
import X.C19300810Wd;
import X.C19302610Wv;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.ui.CancelDoubleFollowDialogFragment;
import com.ss.android.ugc.aweme.friends.utils.UnDoubleFollowWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.api.BlockApi;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionFollowOther;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment;
import com.ss.android.ugc.aweme.setting.adapter.BlackHolder;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ACListenerS560S0100000_38 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$15(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        ((BlackHolder) aCListenerS560S0100000_38.l0).lambda$showBlockDialog$2(dialogInterface, i);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                onClick$20(this, dialogInterface, i);
                break;
            case 21:
                onClick$21(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS560S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACListenerS560S0100000_38(C10WN c10wn, int i) {
        this.$t = i;
        switch (i) {
            case 18:
            case 19:
                this.l0 = c10wn;
                break;
            default:
                this.l0 = c10wn;
                break;
        }
    }

    public static final void onClick$3(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        ((ProfileGuideFillUniqueIdDialogFragment) aCListenerS560S0100000_38.l0).actionSave();
    }

    public static final void onClick$7(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        ((ProfileSetSchoolFragment) aCListenerS560S0100000_38.l0).isClearEnabled = false;
    }

    public static final void onClick$1(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        C19302610Wv c19302610Wv = (C19302610Wv) aCListenerS560S0100000_38.l0;
        if (c19302610Wv != null) {
            UnDoubleFollowWrapper.INSTANCE.mobQuiteFollowCancel(c19302610Wv);
        }
    }

    public static final void onClick$11(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        ((C19300810Wd) aCListenerS560S0100000_38.l0).LIZJ(true);
    }

    public static final void onClick$12(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        ((C10ZV) aCListenerS560S0100000_38.l0).LJIIIZ(true);
    }

    public static final void onClick$14(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS560S0100000_38.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$18(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS560S0100000_38.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -1);
        }
    }

    public static final void onClick$19(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS560S0100000_38.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -2);
        }
    }

    public static final void onClick$2(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        ((ProfileGuideFillNicknameDialogFragment) aCListenerS560S0100000_38.l0).mobSave();
        ((ProfileGuideFillNicknameDialogFragment) aCListenerS560S0100000_38.l0).saveNickname();
    }

    public static final void onClick$20(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS560S0100000_38.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -2);
        }
    }

    public static final void onClick$21(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS560S0100000_38.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -1);
        }
    }

    public static final void onClick$4(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        ((PandaHeaderFunctionFollowOther) aCListenerS560S0100000_38.l0).LJLJI(true);
    }

    public static final void onClick$8(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        ProfileSetSchoolFragment profileSetSchoolFragment = (ProfileSetSchoolFragment) aCListenerS560S0100000_38.l0;
        profileSetSchoolFragment.isShowingAlertDialog = false;
        profileSetSchoolFragment.saveSchoolInfo();
    }

    public static final void onClick$13(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        C10X9 c10x9 = (C10X9) aCListenerS560S0100000_38.l0;
        c10x9.j = true;
        c10x9.getUserFollowBlock().LJIIIIZZ(((C10X9) aCListenerS560S0100000_38.l0).h);
    }

    public static final void onClick$16(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "长按面板", "点击取消按钮:不看Ta二次确认", ((User) aCListenerS560S0100000_38.l0).getUid());
    }

    public static final void onClick$17(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        PrivacyPermissionService.LIZIZ.LJJJLIIL(0, "长按面板", "点击取消按钮:不看Ta二次确认", ((User) aCListenerS560S0100000_38.l0).getUid());
    }

    public static final void onClick$5(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        int i2 = 3;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        i2 = 0;
                    } else {
                        i2 = 5;
                    }
                } else {
                    i2 = 2;
                }
            } else {
                i2 = 4;
            }
        }
        ProfileSetSchoolFragment profileSetSchoolFragment = (ProfileSetSchoolFragment) aCListenerS560S0100000_38.l0;
        if (i2 == profileSetSchoolFragment.mNewDegree) {
            return;
        }
        profileSetSchoolFragment.mNewDegree = i2;
        profileSetSchoolFragment.setText(profileSetSchoolFragment.mDegreeText, profileSetSchoolFragment.getDegreeString(i2));
        ((ProfileSetSchoolFragment) aCListenerS560S0100000_38.l0).updateSaveState();
    }

    public static final void onClick$6(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        ProfileSetSchoolFragment profileSetSchoolFragment = (ProfileSetSchoolFragment) aCListenerS560S0100000_38.l0;
        profileSetSchoolFragment.isClearEnabled = true;
        UserPresenter userPresenter = profileSetSchoolFragment.mUserPresenter;
        if (userPresenter != null) {
            userPresenter.updateSchoolClearInfo();
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("school_information_clear", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment$2", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
    }

    public static final void onClick$0(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        String uid;
        CancelDoubleFollowDialogFragment cancelDoubleFollowDialogFragment = (CancelDoubleFollowDialogFragment) aCListenerS560S0100000_38.l0;
        cancelDoubleFollowDialogFragment.mNotSeeHimPresenter.LJ(1, cancelDoubleFollowDialogFragment.getUser());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((CancelDoubleFollowDialogFragment) aCListenerS560S0100000_38.l0).getEnterFrom());
        User user = ((CancelDoubleFollowDialogFragment) aCListenerS560S0100000_38.l0).getUser();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_method", ((CancelDoubleFollowDialogFragment) aCListenerS560S0100000_38.l0).getEnterMethod());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_mute", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.CancelDoubleFollowDialogFragment", "com.ss.android.ugc.aweme.friends.ui.CancelDoubleFollowDialogFragment$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
    }

    public static final void onClick$9(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (i == 0) {
            C19297910Va c19297910Va = (C19297910Va) aCListenerS560S0100000_38.l0;
            c19297910Va.getClass();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.network_unavailable).show();
            } else {
                c19297910Va.b.ul1().setValue(Boolean.TRUE);
            }
            ((C19297910Va) aCListenerS560S0100000_38.l0).LIZJ("confirm");
        }
        dialog.dismiss();
        ((C19297910Va) aCListenerS560S0100000_38.l0).a.onClickCallBack();
    }

    public static final void onClick$10(ACListenerS560S0100000_38 aCListenerS560S0100000_38, DialogInterface dialogInterface, int i) {
        String uid;
        String uid2;
        String uid3;
        dialogInterface.dismiss();
        if (i == -1) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", ((C10WM) aCListenerS560S0100000_38.l0).a.getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("previous_page", ((C10WM) aCListenerS560S0100000_38.l0).b.getPreviousPage());
            User user = ((C10WM) aCListenerS560S0100000_38.l0).c;
            String secUid = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_block", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockUserAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockUserAction$doBlock$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
            C10WM c10wm = (C10WM) aCListenerS560S0100000_38.l0;
            User user2 = c10wm.c;
            if (user2 != null) {
                uid2 = user2.getUid();
            } else {
                uid2 = null;
            }
            c10wm.e = uid2;
            C10WM c10wm2 = (C10WM) aCListenerS560S0100000_38.l0;
            WeakHandler weakHandler = c10wm2.d;
            User user3 = c10wm2.c;
            if (user3 != null) {
                uid3 = user3.getUid();
            } else {
                uid3 = null;
            }
            User user4 = ((C10WM) aCListenerS560S0100000_38.l0).c;
            if (user4 != null) {
                secUid = user4.getSecUid();
            }
            BlockApi.LIZJ(weakHandler, uid3, secUid, 1, 0);
        }
    }
}
