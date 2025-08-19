package Y;

import X.C0HDD;
import X.C0OP7;
import X.C15F3;
import X.C16BO;
import X.C16NW;
import X.C1754050vdY;
import X.C20529715Eu;
import X.C20530015Ex;
import X.C20549515Mk;
import X.C20579615Xz;
import X.C20728915xE;
import X.C20796316Ji;
import X.C20850216bh;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveRoomCouponListFragment;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.DeleteDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.view.ScanFragment;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog;
import com.ss.android.ugc.aweme.story.api.model.AwemeWithComment;
import com.ss.android.ugc.aweme.story.profile.view.VideoWrapperFragment;
import com.ss.android.ugc.aweme.story.repo.storydetail.UserStoryRepository;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ACListenerS562S0100000_42 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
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
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS562S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACListenerS562S0100000_42(DialogInterface.OnClickListener onClickListener, int i) {
        this.$t = i;
        switch (i) {
            case 8:
            case 9:
                this.l0 = onClickListener;
                break;
            default:
                this.l0 = onClickListener;
                break;
        }
    }

    public static final void onClick$12(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        C0HDD.LIZLLL((Context) aCListenerS562S0100000_42.l0);
    }

    public static final void onClick$15(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        ((BusinessQRShareDialog) aCListenerS562S0100000_42.l0).dismiss();
    }

    public static final void onClick$18(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        ((C20728915xE) aCListenerS562S0100000_42.l0).LJIIIIZZ();
    }

    public static final void onClick$19(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        ((C20728915xE) aCListenerS562S0100000_42.l0).LJI();
    }

    public static final void onClick$3(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS562S0100000_42.l0);
    }

    public static final void onClick$4(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        throw ((RuntimeException) aCListenerS562S0100000_42.l0);
    }

    public static final void onClick$5(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS562S0100000_42.l0);
    }

    public static final void onClick$7(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Context) aCListenerS562S0100000_42.l0);
    }

    public static final void onClick$13(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        ((C16BO) aCListenerS562S0100000_42.l0).LJ(null, 0, null);
        dialogInterface.dismiss();
    }

    public static final void onClick$14(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity(((ScanFragment) aCListenerS562S0100000_42.l0).getActivity());
    }

    public static final void onClick$16(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity(((C16NW) aCListenerS562S0100000_42.l0).LIZIZ.c);
    }

    public static final void onClick$2(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        C0OP7.LJIIIZ(4);
        ((ECAlertDialog) aCListenerS562S0100000_42.l0).dismiss();
    }

    public static final void onClick$20(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        C20796316Ji c20796316Ji = (C20796316Ji) aCListenerS562S0100000_42.l0;
        c20796316Ji.getClass();
        C20796316Ji.LJII("quit");
        c20796316Ji.u = 0;
    }

    public static final void onClick$22(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        ((C20549515Mk) aCListenerS562S0100000_42.l0).LIZLLL(null, 0);
        dialogInterface.dismiss();
    }

    public static final void onClick$6(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        ((DeleteDialog) aCListenerS562S0100000_42.l0).postAction(2);
        ((DeleteDialog) aCListenerS562S0100000_42.l0).dismiss();
    }

    public static final void onClick$8(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS562S0100000_42.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -1);
        }
    }

    public static final void onClick$9(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS562S0100000_42.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -2);
        }
    }

    public static final void onClick$0(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((LiveRoomCouponListFragment) aCListenerS562S0100000_42.l0).getViewModel().A = null;
    }

    public static final void onClick$10(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        C1754050vdY.LJ().LJLLILLLL(3);
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS562S0100000_42.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -2);
        }
    }

    public static final void onClick$11(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        C1754050vdY.LJ().LJLLILLLL(3);
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS562S0100000_42.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -1);
        }
    }

    public static final void onClick$1(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        C20579615Xz c20579615Xz;
        dialogInterface.dismiss();
        LiveFlashViewModel viewModel = ((LiveFlashNewFragment) aCListenerS562S0100000_42.l0).getViewModel();
        if (viewModel != null && (c20579615Xz = viewModel.x) != null) {
            final String str = c20579615Xz.LIZ;
            final String str2 = c20579615Xz.LIZIZ;
            final String str3 = c20579615Xz.LIZJ;
            new ECEventV3(str, str2, str3) { // from class: X.15Xp
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("livesdk_create_product_buynow_close");
                    Intrinsics.checkNotNullParameter(str3, "productType");
                    LIZLLL("anchor_id", str);
                    LIZLLL("room_id", str2);
                    LIZLLL("live_product_type", str3);
                }
            }.LJII();
        }
        super/*com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment*/.dismiss();
    }

    public static final void onClick$21(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        if (!NetworkUtils.isNetworkAvailable(((C20850216bh) aCListenerS562S0100000_42.l0).c.j)) {
            DmtToast.makeNegativeToast(((C20850216bh) aCListenerS562S0100000_42.l0).c.j, R.string.__res_0x7f11134a).show();
        } else {
            Task.callInBackground(new ACallableS429S0100000_42(aCListenerS562S0100000_42, 29)).continueWith(new AContinuationS687S0100000_42(aCListenerS562S0100000_42, 13), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final void onClick$17(ACListenerS562S0100000_42 aCListenerS562S0100000_42, DialogInterface dialogInterface, int i) {
        String uid;
        VideoWrapperFragment videoWrapperFragment = (VideoWrapperFragment) aCListenerS562S0100000_42.l0;
        final C15F3 c15f3 = new C15F3(videoWrapperFragment);
        AwemeWithComment awemeWithComment = videoWrapperFragment.mAwemeWithComment;
        if (awemeWithComment != null) {
            String storyId = awemeWithComment.getStoryId();
            Intrinsics.checkNotNullExpressionValue(storyId, "getStoryId(...)");
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser == null || (uid = curUser.getUid()) == null) {
                uid = "";
            }
            UserStoryRepository userStoryRepository = C20530015Ex.LIZJ;
            userStoryRepository.getClass();
            Single singleFromObservable = Single.fromObservable(userStoryRepository.a.request(new C20529715Eu(storyId, uid)));
            Intrinsics.checkNotNullExpressionValue(singleFromObservable, "fromObservable(...)");
            singleFromObservable.toObservable().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseResponse>() { // from class: X.15F5
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable disposable) {
                    Intrinsics.checkNotNullParameter(disposable, "disposable");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    C15F4 c15f4 = c15f3.LIZ;
                    if (c15f4 != null) {
                        c15f4.onDeleteFail(throwable);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(BaseResponse baseResponse) {
                    BaseResponse baseResponse2 = baseResponse;
                    Intrinsics.checkNotNullParameter(baseResponse2, "baseResponse");
                    C15F4 c15f4 = c15f3.LIZ;
                    if (c15f4 != null) {
                        c15f4.onDeleteSuccess(baseResponse2);
                    }
                }
            });
        }
    }
}
