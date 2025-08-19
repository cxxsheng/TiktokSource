package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0x7K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1810950x7K implements InterfaceC1811550x8I {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final String LIZJ;
    public View LIZLLL;
    public ImageView LJ;
    public View LJFF;
    public View LJI;
    public View LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public View LJIIJ;
    public View LJIIJJI;
    public View LJIIL;
    public View LJIILIIL;
    public View LJIILJJIL;
    public ImageView LJIILL;
    public View LJIILLIIL;
    public AvatarImageView LJIIZILJ;
    public View LJIJ;
    public View LJIJI;
    public C1811890x8q LJIJJ;
    public XrRoomInfo LJIJJLI;
    public FeedShareMoreFunctionDialog LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final C1810990x7O LJJIFFI;

    @Override // X.InterfaceC1811550x8I
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJFF() {
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJI() {
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJII(boolean z) {
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1811550x8I
    public final View getMicrophoneViewExternal() {
        return null;
    }

    @Override // X.InterfaceC1811550x8I
    public final void onFeedShareDebugInfoShow(String debugInfo) {
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIZILJ() {
        LJIJ().getClass();
    }

    @Override // X.InterfaceC1811550x8I
    public final C1811890x8q LIZIZ() {
        C1811890x8q c1811890x8q = this.LJIJJ;
        if (c1811890x8q == null) {
            Intrinsics.throwUninitializedPropertyAccessException("provider");
            return null;
        }
        return c1811890x8q;
    }

    @Override // X.InterfaceC1811550x8I
    public final boolean LIZJ() {
        if (((C1811640x8R) this.LJJI.getValue()).LJ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJ() {
        LJIJ().getClass();
        LJIJ().getClass();
    }

    public final C1811370x80 LJIJ() {
        return (C1811370x80) this.LJJ.getValue();
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIL() {
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog;
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog2 = this.LJIL;
        if (feedShareMoreFunctionDialog2 != null && feedShareMoreFunctionDialog2.isShowing() && (feedShareMoreFunctionDialog = this.LJIL) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(feedShareMoreFunctionDialog);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LIZLLL() {
        XrRoomInfo xrRoomInfo;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrFeedShareSceneManager.a.getClass();
        boolean z = true;
        if (!XrFeedShareSceneManager.LJIL() && ((xrRoomInfo = this.LJIJJLI) == null || (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) == null || !xrGameSceneManagerLJIJJLI.LJIIJJI(XrUserManager.LIZJ()))) {
            z = false;
        }
        ImageView imageView = null;
        if (!z) {
            ImageView imageView2 = this.LJ;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeImageView");
            } else {
                imageView = imageView2;
            }
            imageView.setImageResource(R.drawable.__res_0x7f0874fd);
            return;
        }
        ImageView imageView3 = this.LJ;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeImageView");
        } else {
            imageView = imageView3;
        }
        imageView.setImageResource(R.drawable.im_ic_white_close);
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIIZ() {
        boolean z;
        String strLJIIZILJ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        XrRoomInfo xrRoomInfo = this.LJIJJLI;
        boolean z2 = true;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ2.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        XrRoomInfo xrRoomInfo2 = this.LJIJJLI;
        if (xrRoomInfo2 == null || (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) == null || !xrCollectDeviceManagerLJIIIZ.LJ()) {
            z2 = false;
        }
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = this.LJIL;
        if (feedShareMoreFunctionDialog != null) {
            XrRoomInfo xrRoomInfo3 = this.LJIJJLI;
            View view = null;
            if (xrRoomInfo3 != null) {
                strLJIIZILJ = xrRoomInfo3.LJIIZILJ();
            } else {
                strLJIIZILJ = null;
            }
            View view2 = this.LJFF;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
            } else {
                view = view2;
            }
            feedShareMoreFunctionDialog.LIZJ(view, strLJIIZILJ, z, z2);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIILLIIL() throws JSONException {
        String roomId;
        String str;
        ServerRoom serverRoom;
        String str2 = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo = this.LJIJJLI;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJIILLIIL()) {
            str = "watch";
        } else {
            str = "game";
        }
        C1817500xHt.LJIILLIIL(Integer.valueOf(LJIJ().LIZ), roomId, str);
        ((ArrayList) LJIJ().LJ).clear();
        ((ArrayList) LJIJ().LIZLLL).clear();
        LJIJ().LIZ = 0;
        int i = C1811010x7Q.LIZIZ;
        if (101 <= i && i < 301) {
            C1811010x7Q.LIZ = null;
            C1811010x7Q.LIZIZ = 0;
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIIIZZ(Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        C1811640x8R c1811640x8R = (C1811640x8R) this.LJJI.getValue();
        View view = this.LJIJ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenView");
            view = null;
        }
        c1811640x8R.LIZIZ(view, false, onClick);
    }

    @Override // X.InterfaceC1811550x8I
    public void onEnterCleanModeEvent(boolean z) {
        int i;
        View view = this.LJIILJJIL;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
            view = null;
        }
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        view.setVisibility(i);
    }

    @Override // X.InterfaceC1811550x8I
    public final void onInitRoomABAbility(FeedShareRoomABInfo roomABInfo) {
        Intrinsics.checkNotNullParameter(roomABInfo, "roomABInfo");
        Integer modifyVolumeEnable = roomABInfo.getModifyVolumeEnable();
        if (modifyVolumeEnable != null && modifyVolumeEnable.intValue() == 1) {
            View view = this.LJIIIZ;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("volumeView");
                view = null;
            }
            C1822360xPj.LJI(view);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIJJI(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShareRoleChange isHost = ");
        sb.append(z);
        ImageView imageView = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "OriginInterPanelContainer", StringBuilderCache.release(sb), 1);
        if (!z) {
            ImageView imageView2 = this.LJ;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeImageView");
            } else {
                imageView = imageView2;
            }
            imageView.setImageResource(R.drawable.__res_0x7f0874fd);
            return;
        }
        ImageView imageView3 = this.LJ;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeImageView");
        } else {
            imageView = imageView3;
        }
        imageView.setImageResource(R.drawable.im_ic_white_close);
    }

    @Override // X.InterfaceC1811550x8I
    public final void onActivityInfoChanged(IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback) {
        C1811640x8R c1811640x8R = (C1811640x8R) this.LJJI.getValue();
        View view = this.LJIJ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenView");
            view = null;
        }
        c1811640x8R.LIZ(xrTogetherFeedActivityInfo, xrTogetherFeedActivityCallback, view, this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0x7O] */
    public C1810950x7K(XrAvCallActivity context, Lifecycle lifecycle, XrAvCallActivity lifecycleOwner, String callId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = callId;
        this.LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(128));
        this.LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(NitaOptAB.OPEN_ALL));
        this.LJJIFFI = new InterfaceC1811900x8r() { // from class: X.0x7O
            @Override // X.InterfaceC1811900x8r
            public final void LLILZLL() {
            }

            @Override // X.InterfaceC1811900x8r
            public final void LLILZIL(boolean z) {
                if (z) {
                    this.LIZ.LIZLLL();
                    return;
                }
                FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = this.LIZ.LJIL;
                if (feedShareMoreFunctionDialog == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(feedShareMoreFunctionDialog);
            }
        };
    }
}
