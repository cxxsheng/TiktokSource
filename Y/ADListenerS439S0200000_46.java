package Y;

import X.C1363370lTQ;
import X.C2189551Afu;
import X.C2190121Agp;
import X.C2190161Agt;
import X.C2197551Aso;
import android.content.DialogInterface;
import androidx.lifecycle.Lifecycle;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.custom.CustomPlayerViewModel;
import com.ss.android.ugc.aweme.custom.MDCustomFragment;
import com.ss.android.ugc.aweme.dsp.MusicDspActivity;
import com.ss.android.ugc.aweme.dsp.MusicLunaActivity;
import com.ss.android.ugc.aweme.dsp.anchor.FirstCreatePlaylistRetainDialog;
import com.ss.android.ugc.aweme.dsp.collect.OtherCollectActivity;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.dialog.LunaGuideDialog;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaArtistDialog;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.singlepage.subpage.MDSubPlayerFragment;
import com.ss.android.ugc.aweme.dsp.playpage.singlepage.subpage.SubPlayerViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDLockScreenDialog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ADListenerS439S0200000_46 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onDismiss$1(ADListenerS439S0200000_46 aDListenerS439S0200000_46, DialogInterface dialogInterface) {
        LottieAnimationView lottieAnimationView = ((FirstCreatePlaylistRetainDialog) aDListenerS439S0200000_46.l0).lottieView;
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
        }
        DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) aDListenerS439S0200000_46.l1;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static final void onDismiss$4(ADListenerS439S0200000_46 aDListenerS439S0200000_46, DialogInterface dialogInterface) {
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = ((MusicPlaylistDetailFragment) aDListenerS439S0200000_46.l0).JV();
        if (musicPlaylistDetailViewModelJV != null && (backgroundPlayableGuideLogicCenter = musicPlaylistDetailViewModelJV.f9613J) != null) {
            backgroundPlayableGuideLogicCenter.LJ(((MDLockScreenDialog) aDListenerS439S0200000_46.l1).isDismissInside());
        }
    }

    public static final void onDismiss$6(ADListenerS439S0200000_46 aDListenerS439S0200000_46, DialogInterface dialogInterface) {
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        C2190161Agt c2190161Agt = ((MusicLunaActivity) aDListenerS439S0200000_46.l0).h;
        if (c2190161Agt != null && (backgroundPlayableGuideLogicCenter = c2190161Agt.h) != null) {
            backgroundPlayableGuideLogicCenter.LJ(((MDLockScreenDialog) aDListenerS439S0200000_46.l1).isDismissInside());
        }
    }

    public static final void onDismiss$0(ADListenerS439S0200000_46 aDListenerS439S0200000_46, DialogInterface dialogInterface) {
        C1363370lTQ c1363370lTQ = ((MDCustomFragment) aDListenerS439S0200000_46.l0).f;
        Intrinsics.checkNotNull(c1363370lTQ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.custom.CustomPlayerViewModel");
        CustomPlayerViewModel customPlayerViewModel = (CustomPlayerViewModel) c1363370lTQ;
        MDLockScreenDialog mDLockScreenDialog = (MDLockScreenDialog) aDListenerS439S0200000_46.l1;
        MDCustomFragment mDCustomFragment = (MDCustomFragment) aDListenerS439S0200000_46.l0;
        customPlayerViewModel.A.LJ(mDLockScreenDialog.isDismissInside());
        if (customPlayerViewModel.y) {
            mDCustomFragment.f9629t.postDelayed(mDCustomFragment.K, PageSessionHandleDelay.DEFAULT);
        }
    }

    public static final void onDismiss$2(ADListenerS439S0200000_46 aDListenerS439S0200000_46, DialogInterface dialogInterface) {
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        boolean zIsDismissInside;
        C2189551Afu c2189551Afu = ((OtherCollectActivity) aDListenerS439S0200000_46.l0).l;
        if (c2189551Afu != null && (backgroundPlayableGuideLogicCenter = c2189551Afu.f) != null) {
            if (C2190121Agp.LIZ()) {
                BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) aDListenerS439S0200000_46.l1;
                Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.dialog.LunaGuideDialog");
                zIsDismissInside = ((LunaGuideDialog) bottomSheetDialog).isDismissInside();
            } else {
                BottomSheetDialog bottomSheetDialog2 = (BottomSheetDialog) aDListenerS439S0200000_46.l1;
                Intrinsics.checkNotNull(bottomSheetDialog2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playpage.widget.MDLockScreenDialog");
                zIsDismissInside = ((MDLockScreenDialog) bottomSheetDialog2).isDismissInside();
            }
            backgroundPlayableGuideLogicCenter.LJ(zIsDismissInside);
        }
    }

    public static final void onDismiss$5(ADListenerS439S0200000_46 aDListenerS439S0200000_46, DialogInterface dialogInterface) {
        SubPlayerViewModel subPlayerViewModel;
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        boolean zIsDismissInside;
        C1363370lTQ c1363370lTQ = ((MDSubPlayerFragment) aDListenerS439S0200000_46.l0).f;
        if ((c1363370lTQ instanceof SubPlayerViewModel) && (subPlayerViewModel = (SubPlayerViewModel) c1363370lTQ) != null && (backgroundPlayableGuideLogicCenter = subPlayerViewModel.u) != null) {
            if (C2190121Agp.LIZ()) {
                BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) aDListenerS439S0200000_46.l1;
                Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.dialog.LunaGuideDialog");
                zIsDismissInside = ((LunaGuideDialog) bottomSheetDialog).isDismissInside();
            } else {
                BottomSheetDialog bottomSheetDialog2 = (BottomSheetDialog) aDListenerS439S0200000_46.l1;
                Intrinsics.checkNotNull(bottomSheetDialog2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playpage.widget.MDLockScreenDialog");
                zIsDismissInside = ((MDLockScreenDialog) bottomSheetDialog2).isDismissInside();
            }
            backgroundPlayableGuideLogicCenter.LJ(zIsDismissInside);
        }
    }

    public static final void onDismiss$7(ADListenerS439S0200000_46 aDListenerS439S0200000_46, DialogInterface dialogInterface) {
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter;
        boolean zIsDismissInside;
        C2190161Agt c2190161Agt = ((MusicDspActivity) aDListenerS439S0200000_46.l0).h;
        if (c2190161Agt != null && (backgroundPlayableGuideLogicCenter = c2190161Agt.h) != null) {
            if (C2190121Agp.LIZ()) {
                BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) aDListenerS439S0200000_46.l1;
                Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.dialog.LunaGuideDialog");
                zIsDismissInside = ((LunaGuideDialog) bottomSheetDialog).isDismissInside();
            } else {
                BottomSheetDialog bottomSheetDialog2 = (BottomSheetDialog) aDListenerS439S0200000_46.l1;
                Intrinsics.checkNotNull(bottomSheetDialog2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playpage.widget.MDLockScreenDialog");
                zIsDismissInside = ((MDLockScreenDialog) bottomSheetDialog2).isDismissInside();
            }
            backgroundPlayableGuideLogicCenter.LJ(zIsDismissInside);
        }
    }

    public static final void onDismiss$3(ADListenerS439S0200000_46 aDListenerS439S0200000_46, DialogInterface dialogInterface) {
        Function0<Unit> onDestroyAction;
        ((GuideUseLunaArtistDialog) aDListenerS439S0200000_46.l0).clearGlobalLayoutListener();
        if (Intrinsics.areEqual(((GuideUseLunaArtistDialog) aDListenerS439S0200000_46.l0).clickType, "blank")) {
            ((GuideUseLunaArtistDialog) aDListenerS439S0200000_46.l0).updateLogDownloadParams("blank");
            C2197551Aso c2197551Aso = (C2197551Aso) aDListenerS439S0200000_46.l1;
            MusicLoggerUtil.LJJLIIIJLLLLLLLZ(c2197551Aso.LJIIL, ((GuideUseLunaArtistDialog) aDListenerS439S0200000_46.l0).clickType, 0, null, null, c2197551Aso.LJIILIIL);
        }
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadUtils.LJIIZILJ(((GuideUseLunaArtistDialog) aDListenerS439S0200000_46.l0).getBackgroundListener());
        C2197551Aso c2197551Aso2 = (C2197551Aso) aDListenerS439S0200000_46.l1;
        MusicLoggerUtil.LJJIJLIJ(c2197551Aso2.LJIIL, c2197551Aso2.LJIILIIL, ((GuideUseLunaArtistDialog) aDListenerS439S0200000_46.l0).clickType, null);
        Function1<String, Unit> function1 = ((C2197551Aso) aDListenerS439S0200000_46.l1).LJIIJ;
        if (function1 != null) {
            function1.invoke(((GuideUseLunaArtistDialog) aDListenerS439S0200000_46.l0).clickType);
        }
        LunaDownloadButton lunaDownloadButton = ((GuideUseLunaArtistDialog) aDListenerS439S0200000_46.l0).mDownloadButton;
        if (lunaDownloadButton != null && (onDestroyAction = lunaDownloadButton.getOnDestroyAction()) != null) {
            onDestroyAction.invoke();
        }
        ((GuideUseLunaArtistDialog) aDListenerS439S0200000_46.l0).lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    public ADListenerS439S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
