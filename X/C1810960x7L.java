package X;

import android.app.Activity;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.chat.view.XrCoordinatorLayout;
import com.bytedance.android.xr.business.chat.view.XrEmojiRecyclerView;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.fusion.feedshare.FeedShareDataItemModel;
import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrDebugUtils;
import com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0x7L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1810960x7L implements InterfaceC1811550x8I {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final String LIZJ;
    public ViewGroup LIZLLL;
    public ViewGroup LJ;
    public View LJFF;
    public View LJI;
    public ImageView LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public View LJIIJ;
    public ImageView LJIIJJI;
    public View LJIIL;
    public View LJIILIIL;
    public View LJIILJJIL;
    public View LJIILL;
    public View LJIILLIIL;
    public View LJIIZILJ;
    public View LJIJ;
    public View LJIJI;
    public AvatarImageView LJIJJ;
    public ImageView LJIJJLI;
    public RelativeLayout LJIL;
    public XrEmojiRecyclerView LJJ;
    public XrCoordinatorLayout LJJI;
    public View LJJIFFI;
    public TextView LJJII;
    public ImageView LJJIII;
    public View LJJIIJ;
    public C1811890x8q LJJIIJZLJL;
    public XrRoomInfo LJJIIZ;
    public FeedShareMoreFunctionDialog LJJIIZI;
    public C0OA2 LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public int LJJIJIL;
    public final C1810980x7N LJJIJL;
    public final C1811000x7P LJJIJLIJ;

    @Override // X.InterfaceC1811550x8I
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJI() {
        C0OA2 c0oa2 = this.LJJIJ;
        if (c0oa2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oa2);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIZILJ() {
        LJIJ().getClass();
    }

    @Override // X.InterfaceC1811550x8I
    public final C1811890x8q LIZIZ() {
        C1811890x8q c1811890x8q = this.LJJIIJZLJL;
        if (c1811890x8q == null) {
            Intrinsics.throwUninitializedPropertyAccessException("provider");
            return null;
        }
        return c1811890x8q;
    }

    @Override // X.InterfaceC1811550x8I
    public final boolean LIZJ() {
        if (((C1811640x8R) this.LJJIJIIJIL.getValue()).LJ != null) {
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
        return (C1811370x80) this.LJJIJIIJI.getValue();
    }

    @Override // X.InterfaceC1811550x8I
    public final View getMicrophoneViewExternal() {
        ImageView imageView = this.LJJIII;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
            return null;
        }
        return imageView;
    }

    @Override // X.InterfaceC1811550x8I
    public final void LIZLLL() {
        ImageView imageView = this.LJII;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeImageView");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.im_ic_white_close);
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIL() {
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog;
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog2 = this.LJJIIZI;
        if (feedShareMoreFunctionDialog2 != null && feedShareMoreFunctionDialog2.isShowing() && (feedShareMoreFunctionDialog = this.LJJIIZI) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(feedShareMoreFunctionDialog);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJFF() {
        if (this.LJJIJIL == 1) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(((Activity) context).getWindow(), 1024);
            this.LJJIJIL = 0;
            Context context2 = this.LIZ;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation((Activity) context2, this.LJJIJIL);
            ViewGroup viewGroup = this.LJ;
            ViewGroup viewGroup2 = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("landscapeLayout");
                viewGroup = null;
            }
            viewGroup.setVisibility(0);
            ViewGroup viewGroup3 = this.LIZLLL;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitLayout");
            } else {
                viewGroup2 = viewGroup3;
            }
            viewGroup2.setVisibility(8);
            XrFeedShareSceneManager.a.getClass();
            FeedShareDataItemModel feedShareDataItemModel = XrFeedShareSceneManager.u;
            if (feedShareDataItemModel != null) {
                feedShareDataItemModel.LIZJ(true);
            }
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIIZ() {
        boolean z;
        String strLJIIZILJ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        XrRoomInfo xrRoomInfo = this.LJJIIZ;
        boolean z2 = true;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ2.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        XrRoomInfo xrRoomInfo2 = this.LJJIIZ;
        if (xrRoomInfo2 == null || (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) == null || !xrCollectDeviceManagerLJIIIZ.LJ()) {
            z2 = false;
        }
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = this.LJJIIZI;
        if (feedShareMoreFunctionDialog != null) {
            XrRoomInfo xrRoomInfo3 = this.LJJIIZ;
            View view = null;
            if (xrRoomInfo3 != null) {
                strLJIIZILJ = xrRoomInfo3.LJIIZILJ();
            } else {
                strLJIIZILJ = null;
            }
            View view2 = this.LJIIIIZZ;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
            } else {
                view = view2;
            }
            feedShareMoreFunctionDialog.LIZJ(view, strLJIIZILJ, z, z2);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIILL() {
        if (this.LJJIJIL == 0) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(((Activity) context).getWindow(), 1024);
            this.LJJIJIL = 1;
            Context context2 = this.LIZ;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation((Activity) context2, this.LJJIJIL);
            ViewGroup viewGroup = this.LJ;
            ViewGroup viewGroup2 = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("landscapeLayout");
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
            ViewGroup viewGroup3 = this.LIZLLL;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitLayout");
            } else {
                viewGroup2 = viewGroup3;
            }
            viewGroup2.setVisibility(0);
            XrFeedShareSceneManager.a.getClass();
            FeedShareDataItemModel feedShareDataItemModel = XrFeedShareSceneManager.u;
            if (feedShareDataItemModel != null) {
                feedShareDataItemModel.LIZJ(false);
            }
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIILLIIL() throws JSONException {
        String roomId;
        ServerRoom serverRoom;
        String str = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo = this.LJJIIZ;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        C1817500xHt.LJIILLIIL(Integer.valueOf(LJIJ().LIZ), roomId, "watch");
        ((ArrayList) LJIJ().LJ).clear();
        LJIJ().LIZ = 0;
        int i = C1811010x7Q.LIZIZ;
        if (101 <= i && i < 301) {
            C1811010x7Q.LIZ = null;
            C1811010x7Q.LIZIZ = 0;
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIILIIL() {
        View view = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ChatInterPanelContainer", "showBackRecommendFeedBubble", 1);
        C1815710xF0 c1815710xF0 = C1815710xF0.LIZJ;
        if (!c1815710xF0.LIZIZ().getBoolean(String.valueOf(XrUserManager.LIZJ()), false)) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (!C1822330xPg.LIZ((Activity) context)) {
                View view2 = this.LJJIFFI;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backRecommendFeedView");
                    view2 = null;
                }
                if (view2.getVisibility() == 0) {
                    Context context2 = this.LIZ;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    C0OA4 c0oa4 = new C0OA4((Activity) context2);
                    c0oa4.LJIIJJI = R.string.__res_0x7f11b9f3;
                    c0oa4.LIZLLL = false;
                    c0oa4.LJ = true;
                    c0oa4.LJIJ = false;
                    c0oa4.LJII = 5000L;
                    c0oa4.LJFF = -20;
                    c0oa4.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) this.LIZ).getResources(), R.color.__res_0x7f062538);
                    c0oa4.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) this.LIZ).getResources(), R.color.ConstTextInverse);
                    this.LJJIJ = new C0OA2(c0oa4);
                    int[] iArr = new int[2];
                    View view3 = this.LJJIFFI;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backRecommendFeedView");
                        view3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr);
                    C0OA2 c0oa2 = this.LJJIJ;
                    if (c0oa2 != null) {
                        View view4 = this.LJJIFFI;
                        if (view4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("backRecommendFeedView");
                        } else {
                            view = view4;
                        }
                        C1811010x7Q.LIZ(c0oa2, 250, view, 80);
                        c1815710xF0.LIZIZ().LIZ(Boolean.TRUE, String.valueOf(XrUserManager.LIZJ()));
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIIIZZ(Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        C1811640x8R c1811640x8R = (C1811640x8R) this.LJJIJIIJIL.getValue();
        ImageView imageView = this.LJIJJLI;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenView");
            imageView = null;
        }
        c1811640x8R.LIZIZ(imageView, false, onClick);
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIJJI(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShareRoleChange isHost = ");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "ChatInterPanelContainer", StringBuilderCache.release(sb), 1);
    }

    @Override // X.InterfaceC1811550x8I
    public void onEnterCleanModeEvent(boolean z) {
        int i;
        View view = this.LJIJ;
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
            View view = this.LJIILIIL;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("volumeView");
                view = null;
            }
            C1822360xPj.LJI(view);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJII(boolean z) {
        ImageView imageView = null;
        if (z) {
            ImageView imageView2 = this.LJIIJJI;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
            } else {
                imageView = imageView2;
            }
            C1822360xPj.LJI(imageView);
            return;
        }
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        ImageView imageView3 = this.LJIIJJI;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
            imageView3 = null;
        }
        c1812410x9g.getClass();
        C1812410x9g.LJ(imageView3, false);
        ImageView imageView4 = this.LJIIJJI;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
        } else {
            imageView = imageView4;
        }
        C1822360xPj.LJFF(imageView);
    }

    @Override // X.InterfaceC1811550x8I
    public final void onFeedShareDebugInfoShow(String debugInfo) {
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
        if (XrDebugUtils.LIZ()) {
            TextView textView = this.LJJII;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("debugInfoTextView");
                textView = null;
            }
            textView.setVisibility(8);
            TextView textView3 = this.LJJII;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("debugInfoTextView");
            } else {
                textView2 = textView3;
            }
            textView2.setText(debugInfo);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void onActivityInfoChanged(IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback) {
        C1811640x8R c1811640x8R = (C1811640x8R) this.LJJIJIIJIL.getValue();
        ImageView imageView = this.LJIJJLI;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenView");
            imageView = null;
        }
        c1811640x8R.LIZ(xrTogetherFeedActivityInfo, xrTogetherFeedActivityCallback, imageView, this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0x7N] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0x7P] */
    public C1810960x7L(XrAvCallActivity context, Lifecycle lifecycle, XrAvCallActivity lifecycleOwner, String callId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = callId;
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(124));
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(123));
        this.LJJIJIL = 1;
        this.LJJIJL = new InterfaceC1828560xZj() { // from class: X.0x7N
            @Override // X.InterfaceC1828560xZj
            public final void LIZ(boolean z) {
                this.LIZ.LJIJ().LIZ(z);
                C1811640x8R c1811640x8R = (C1811640x8R) this.LIZ.LJJIJIIJIL.getValue();
                if (!z) {
                    C0OA2 c0oa2 = c1811640x8R.LIZIZ;
                    if (c0oa2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oa2);
                    }
                    C0OA2 c0oa22 = c1811640x8R.LIZ;
                    if (c0oa22 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oa22);
                        return;
                    }
                    return;
                }
                c1811640x8R.getClass();
            }
        };
        this.LJJIJLIJ = new InterfaceC1811900x8r() { // from class: X.0x7P
            @Override // X.InterfaceC1811900x8r
            public final void LLILZLL() {
            }

            @Override // X.InterfaceC1811900x8r
            public final void LLILZIL(boolean z) {
                if (z) {
                    this.LIZ.LIZLLL();
                    return;
                }
                FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = this.LIZ.LJJIIZI;
                if (feedShareMoreFunctionDialog == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(feedShareMoreFunctionDialog);
            }
        };
    }
}
