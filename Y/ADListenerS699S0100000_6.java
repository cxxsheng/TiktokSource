package Y;

import X.C290690BKu;
import X.C290710BKw;
import X.InterfaceC290680BKt;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.banner.BannerWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragmentV2;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomGuestWidget;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongDialog;
import com.bytedance.android.livesdk.ktvimpl.base.view.KtvGroupListDialogFragment;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomAnchorWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomGuestWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor.RealTimeChorusAnchorWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.guest.RealTimeChorusGuestWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene;
import com.ss.android.ugc.aweme.xigua.DownloadXiGuaHelper;
import io.reactivex.SingleEmitter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ADListenerS699S0100000_6 implements DialogInterface.OnDismissListener {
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
        }
    }

    public static final void onDismiss$10(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((RealTimeChorusAnchorWidget) aDListenerS699S0100000_6.l0).S = false;
    }

    public static final void onDismiss$11(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((RealTimeChorusGuestWidget) aDListenerS699S0100000_6.l0).P3 = false;
    }

    public static final void onDismiss$12(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((RealTimeChorusGuestWidget) aDListenerS699S0100000_6.l0).P3 = false;
    }

    public static final void onDismiss$14(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((C290710BKw) aDListenerS699S0100000_6.l0).LIZ = null;
    }

    public static final void onDismiss$15(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((C290710BKw) aDListenerS699S0100000_6.l0).LIZ = null;
    }

    public static final void onDismiss$2(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((MultiLinkVoiceChatRoomAnchorWidget) aDListenerS699S0100000_6.l0).W = false;
    }

    public static final void onDismiss$3(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((MultiLinkVoiceChatRoomGuestWidget) aDListenerS699S0100000_6.l0).b4 = false;
    }

    public static final void onDismiss$4(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((MultiLinkVoiceChatRoomGuestWidget) aDListenerS699S0100000_6.l0).b4 = false;
    }

    public static final void onDismiss$7(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((KtvRoomAnchorWidget) aDListenerS699S0100000_6.l0).R = false;
    }

    public static final void onDismiss$8(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((KtvRoomGuestWidget) aDListenerS699S0100000_6.l0).V3 = false;
    }

    public static final void onDismiss$9(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((KtvRoomGuestWidget) aDListenerS699S0100000_6.l0).V3 = false;
    }

    public ADListenerS699S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$17(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        DownloadXiGuaHelper downloadXiGuaHelper = (DownloadXiGuaHelper) aDListenerS699S0100000_6.l0;
        downloadXiGuaHelper.LJI = false;
        downloadXiGuaHelper.getClass();
    }

    public static final void onDismiss$18(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        InterfaceC290680BKt interfaceC290680BKt;
        C290690BKu c290690BKu = (C290690BKu) aDListenerS699S0100000_6.l0;
        if (!c290690BKu.LJFF && (interfaceC290680BKt = c290690BKu.LIZIZ) != null) {
            interfaceC290680BKt.onCancel();
        }
    }

    public static final void onDismiss$0(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        View view = ((LinkResultDialogFragmentV2) aDListenerS699S0100000_6.l0).getView();
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        BannerWidget bannerWidget = ((LinkResultDialogFragmentV2) aDListenerS699S0100000_6.l0).bannerWidget;
        if (bannerWidget != null) {
            bannerWidget.Kg();
        }
    }

    public static final void onDismiss$1(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        View view = ((LinkResultDialogFragmentV2) aDListenerS699S0100000_6.l0).getView();
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        BannerWidget bannerWidget = ((LinkResultDialogFragmentV2) aDListenerS699S0100000_6.l0).bannerWidget;
        if (bannerWidget != null) {
            bannerWidget.Kg();
        }
    }

    public static final void onDismiss$16(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        ((InfiniThumbsScene.ConfirmDeleteDialog) aDListenerS699S0100000_6.l0).mobDismiss();
        InfiniThumbsScene.ConfirmDeleteDialog confirmDeleteDialog = (InfiniThumbsScene.ConfirmDeleteDialog) aDListenerS699S0100000_6.l0;
        if (!confirmDeleteDialog.isConfirm) {
            confirmDeleteDialog.onCancel.invoke();
        }
    }

    public static final void onDismiss$5(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        if (!((SingleEmitter) aDListenerS699S0100000_6.l0).isDisposed()) {
            ((SingleEmitter) aDListenerS699S0100000_6.l0).onSuccess(Boolean.FALSE);
        }
    }

    public static final void onDismiss$6(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialogInterface) {
        if (!((KtvGroupListDialogFragment) aDListenerS699S0100000_6.l0).compositeDisposable.isDisposed()) {
            ((KtvGroupListDialogFragment) aDListenerS699S0100000_6.l0).compositeDisposable.dispose();
        }
    }

    public static final void onDismiss$13(ADListenerS699S0100000_6 aDListenerS699S0100000_6, DialogInterface dialog) {
        View view;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Fragment fragmentFindFragmentByTag = ((KSongOrderSongDialog) aDListenerS699S0100000_6.l0).requireActivity().getSupportFragmentManager().findFragmentByTag("KSongOrderSongDialog");
        if (fragmentFindFragmentByTag != null && (view = fragmentFindFragmentByTag.getView()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nzj)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }
}
