package Y;

import X.C1306420jzZ;
import X.C1311970k8W;
import X.C1315530kEG;
import X.C1320190kLm;
import X.C1326500kVx;
import X.C1341900kun;
import X.C2337808z7;
import android.app.Activity;
import android.content.DialogInterface;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.challenge.ui.select.ChallengeSelectPanel;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseActivity;
import com.ss.android.ugc.aweme.hotspot.list.HotSpotListDialog;
import com.ss.android.ugc.aweme.hotspot.list.LiveHotSpotListDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupCreateLinkShareBottomSheet;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupInvitePasswordBottomSheetV3;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupListBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoBackFlowActivity;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.teen.albumfeed.api.IAlbumPanelBehavior;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumMorePortraitFragment;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.teen.commonfeed.flashmob.FlashMobStickerPresenter;
import com.ss.android.ugc.aweme.teen.detailfeed.hotspot.feed.TeenHotSpotTextSwitcher;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenHotSpotDetailFeedFragment;
import com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class ADListenerS712S0100000_28 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
            case 8:
                onDismiss$8(this, dialogInterface);
                break;
            case 9:
                onDismiss$9(this, dialogInterface);
                break;
            case 10:
                onDismiss$10(this, dialogInterface);
                break;
            case 11:
                onDismiss$11(this, dialogInterface);
                break;
            case 12:
                onDismiss$12(this, dialogInterface);
                break;
            case 13:
                onDismiss$13(this, dialogInterface);
                break;
            case 14:
                onDismiss$14(this, dialogInterface);
                break;
            case 15:
                onDismiss$15(this, dialogInterface);
                break;
            case 16:
                onDismiss$16(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onDismiss$17(this, dialogInterface);
                break;
            case 18:
                onDismiss$18(this, dialogInterface);
                break;
            case 19:
                onDismiss$19(this, dialogInterface);
                break;
            case 20:
                onDismiss$20(this, dialogInterface);
                break;
            case 21:
                onDismiss$21(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onDismiss$22(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onDismiss$23(this, dialogInterface);
                break;
            case 24:
                onDismiss$24(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onDismiss$25(this, dialogInterface);
                break;
            case 26:
                onDismiss$26(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$1(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((Function0) aDListenerS712S0100000_28.l0).invoke();
    }

    public static final void onDismiss$14(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((MangoBackFlowActivity) aDListenerS712S0100000_28.l0).finish();
    }

    public static final void onDismiss$16(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((C1326500kVx) aDListenerS712S0100000_28.l0).h = false;
    }

    public static final void onDismiss$18(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((Function0) aDListenerS712S0100000_28.l0).invoke();
    }

    public static final void onDismiss$19(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((Function0) aDListenerS712S0100000_28.l0).invoke();
    }

    public static final void onDismiss$20(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((TeenAlbumFeedFragment) aDListenerS712S0100000_28.l0).P = null;
    }

    public static final void onDismiss$26(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((Activity) aDListenerS712S0100000_28.l0).finish();
    }

    public static final void onDismiss$3(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((ChallengeSelectPanel) aDListenerS712S0100000_28.l0).onDismiss();
    }

    public static final void onDismiss$5(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((TimingCloseActivity) aDListenerS712S0100000_28.l0).f = null;
    }

    public ADListenerS712S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        Runnable runnable = (Runnable) aDListenerS712S0100000_28.l0;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static final void onDismiss$13(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        FragmentActivity activity = ((GroupListBottomSheetFragment) aDListenerS712S0100000_28.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onDismiss$17(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((C1341900kun) aDListenerS712S0100000_28.l0).b.LIZ.storeBoolean("should_show", false);
    }

    public static final void onDismiss$2(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        Function0 function0 = (Function0) aDListenerS712S0100000_28.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onDismiss$24(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((TeenMainActivity) aDListenerS712S0100000_28.l0).d = false;
        TeenInnerServiceProxy.INSTANCE.LIZJ(false);
    }

    public static final void onDismiss$25(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        Function0 function0 = (Function0) aDListenerS712S0100000_28.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onDismiss$6(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        DialogShowingManager.Companion.getInstance((FragmentActivity) aDListenerS712S0100000_28.l0).setRecommendLlmAsistantPanelState(false);
    }

    public static final void onDismiss$7(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        Function0 function0 = (Function0) aDListenerS712S0100000_28.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onDismiss$15(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((CreateGroupAndShareSelectFragment) aDListenerS712S0100000_28.l0).pW();
        EventBusWrapper.post(new Object() { // from class: X.0jqx
        });
        final CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment = (CreateGroupAndShareSelectFragment) aDListenerS712S0100000_28.l0;
        createGroupAndShareSelectFragment.f10849J.postDelayed(new Runnable() { // from class: X.0jm7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity activity = createGroupAndShareSelectFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }, 200L);
    }

    public static final void onDismiss$4(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        C1315530kEG c1315530kEG = (C1315530kEG) aDListenerS712S0100000_28.l0;
        EditText editText = c1315530kEG.c;
        if (editText != null) {
            TimonTransmit.android_view_View_post(editText, new ARunnableS364S0100000_28(c1315530kEG, 6));
        }
    }

    public static final void onDismiss$8(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        ((HotSpotListDialog) aDListenerS712S0100000_28.l0).getDialogShowingManager().setHotSpotDialogShowing(false);
        ((HotSpotListDialog) aDListenerS712S0100000_28.l0).getStateViewModel().Yk1(false);
    }

    public static final void onDismiss$9(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        if (((LiveHotSpotListDialog) aDListenerS712S0100000_28.l0).getActivity().isFinishing()) {
            return;
        }
        C1320190kLm.LIZIZ(((LiveHotSpotListDialog) aDListenerS712S0100000_28.l0).getActivity()).e = false;
    }

    public static final void onDismiss$10(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        Function1 function1 = (Function1) aDListenerS712S0100000_28.l0;
        if (function1 != null) {
            Intrinsics.checkNotNull(dialogInterface);
            if (!(dialogInterface instanceof GroupInvitePasswordBottomSheetV3)) {
                dialogInterface = null;
            }
            GroupInvitePasswordBottomSheetV3 groupInvitePasswordBottomSheetV3 = (GroupInvitePasswordBottomSheetV3) dialogInterface;
            boolean z = false;
            if (groupInvitePasswordBottomSheetV3 != null && groupInvitePasswordBottomSheetV3.getFinishWithDone()) {
                z = true;
            }
            function1.invoke(Boolean.valueOf(z));
        }
    }

    public static final void onDismiss$11(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        Function1 function1 = (Function1) aDListenerS712S0100000_28.l0;
        if (function1 != null) {
            Intrinsics.checkNotNull(dialogInterface);
            if (!(dialogInterface instanceof GroupCreateLinkShareBottomSheet)) {
                dialogInterface = null;
            }
            GroupCreateLinkShareBottomSheet groupCreateLinkShareBottomSheet = (GroupCreateLinkShareBottomSheet) dialogInterface;
            boolean z = false;
            if (groupCreateLinkShareBottomSheet != null && groupCreateLinkShareBottomSheet.getFinishWithDone()) {
                z = true;
            }
            function1.invoke(Boolean.valueOf(z));
        }
    }

    public static final void onDismiss$12(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        Function1 function1 = (Function1) aDListenerS712S0100000_28.l0;
        if (function1 != null) {
            Intrinsics.checkNotNull(dialogInterface);
            if (!(dialogInterface instanceof GroupInvitePasswordBottomSheetV2Opt)) {
                dialogInterface = null;
            }
            GroupInvitePasswordBottomSheetV2Opt groupInvitePasswordBottomSheetV2Opt = (GroupInvitePasswordBottomSheetV2Opt) dialogInterface;
            boolean z = false;
            if (groupInvitePasswordBottomSheetV2Opt != null && groupInvitePasswordBottomSheetV2Opt.getFinishWithDone()) {
                z = true;
            }
            function1.invoke(Boolean.valueOf(z));
        }
    }

    public static final void onDismiss$21(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        if (((TeenAlbumMorePortraitFragment) aDListenerS712S0100000_28.l0).getFragmentManager() == null) {
            return;
        }
        ((TeenAlbumMorePortraitFragment) aDListenerS712S0100000_28.l0).dismiss();
        Function0<Unit> function0 = ((TeenAlbumMorePortraitFragment) aDListenerS712S0100000_28.l0).mDismissCallback;
        if (function0 != null) {
            function0.invoke();
        }
        TeenAlbumMorePortraitFragment.Companion.getClass();
        C1306420jzZ.LJI(TeenAlbumMorePortraitFragment.closeType, false);
    }

    public static final void onDismiss$22(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        final FlashMobStickerPresenter flashMobStickerPresenter = (FlashMobStickerPresenter) aDListenerS712S0100000_28.l0;
        flashMobStickerPresenter.getClass();
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.LJI("flash_mob_panel_show");
        C2337808z7.LIZ.remove(-2);
        ActivityResultCaller activityResultCaller = flashMobStickerPresenter.e;
        if (activityResultCaller instanceof IAlbumPanelBehavior) {
            IAlbumPanelBehavior iAlbumPanelBehavior = (IAlbumPanelBehavior) activityResultCaller;
            if (iAlbumPanelBehavior != null) {
                iAlbumPanelBehavior.setFlashMobPanelShowing(false);
            }
            ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.0k3L
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IAlbumPanelBehavior iAlbumPanelBehavior2;
                    C1305840jyd c1305840jyd;
                    InterfaceC1308480k2t interfaceC1308480k2t;
                    InterfaceC1308480k2t interfaceC1308480k2t2;
                    C1305840jyd c1305840jyd2 = (C1305840jyd) flashMobStickerPresenter.v.getValue();
                    if (c1305840jyd2 != null && (interfaceC1308480k2t2 = c1305840jyd2.a) != null) {
                        interfaceC1308480k2t2.setLoop(false);
                    }
                    ActivityResultCaller activityResultCaller2 = flashMobStickerPresenter.e;
                    if ((activityResultCaller2 instanceof IAlbumPanelBehavior) && (iAlbumPanelBehavior2 = (IAlbumPanelBehavior) activityResultCaller2) != null && iAlbumPanelBehavior2.isTailAlbumShowing() && (c1305840jyd = (C1305840jyd) flashMobStickerPresenter.v.getValue()) != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
                        interfaceC1308480k2t.stop();
                    }
                }
            });
        }
    }

    public static final void onDismiss$23(ADListenerS712S0100000_28 aDListenerS712S0100000_28, DialogInterface dialogInterface) {
        TeenHotSpotDetailFeedFragment teenHotSpotDetailFeedFragment = (TeenHotSpotDetailFeedFragment) aDListenerS712S0100000_28.l0;
        teenHotSpotDetailFeedFragment._$_findCachedViewById(R.id.yvh).setVisibility(0);
        teenHotSpotDetailFeedFragment._$_findCachedViewById(R.id.yvh).setAlpha(0.0f);
        ((ImageView) teenHotSpotDetailFeedFragment._$_findCachedViewById(R.id.back_btn)).setVisibility(0);
        teenHotSpotDetailFeedFragment._$_findCachedViewById(R.id.back_btn).setAlpha(1.0f);
        teenHotSpotDetailFeedFragment._$_findCachedViewById(R.id.yvh).animate().alpha(1.0f).setDuration(200L).start();
        teenHotSpotDetailFeedFragment._$_findCachedViewById(R.id.back_btn).animate().alpha(1.0f).setDuration(200L).start();
        ((TeenHotSpotTextSwitcher) teenHotSpotDetailFeedFragment._$_findCachedViewById(R.id.yvf)).LIZ();
    }
}
