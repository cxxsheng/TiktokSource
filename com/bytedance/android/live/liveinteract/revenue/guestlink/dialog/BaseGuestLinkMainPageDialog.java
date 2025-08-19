package com.bytedance.android.live.liveinteract.revenue.guestlink.dialog;

import X.C0C7H;
import X.C0C8C;
import X.C0Q6W;
import X.C1621630sBy;
import X.C21248617yr;
import X.C298960Bgx;
import X.C298980Bgz;
import X.C298990Bh0;
import X.C299010Bh2;
import X.C299130BhE;
import X.C299140BhF;
import X.C299290BhU;
import X.C299350Bha;
import X.C299410Bhg;
import X.C299420Bhh;
import X.C307660Buz;
import X.C309430Bxq;
import X.C313420CAf;
import X.InterfaceC299020Bh3;
import X.InterfaceC299080Bh9;
import X.InterfaceC309910Byc;
import X.InterfaceC314510CEk;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo;
import com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkUser;
import com.bytedance.android.live.base.model.message.guestlink.LinkmicGuestLinkUserRole;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog;
import com.bytedance.android.live.liveinteract.revenue.guestlink.ui.GiftMarqueeContainer;
import com.bytedance.android.live.ui.ClipImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkEnterChannelResponse;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkJoinLinkedChannelResponse;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public abstract class BaseGuestLinkMainPageDialog extends LiveDialogFragment {
    public static final C299010Bh2 Companion = new Object() { // from class: X.0Bh2
    };
    public Button btn1;
    public Button btn2;
    public View buttonDivider;
    public View buttonFinishChannel;
    public HSImageView buttonHelp;
    public TextView buttonReport;
    public TextView buttonSuspend;
    public IGuestLinkChannelInfo channelInfo;
    public HSImageView ivAudience1;
    public HSImageView ivAudience2;
    public HSImageView ivAudience3;
    public View ivBackPressArrow;
    public Map<String, Boolean> lastTalkingStatus;
    public View leftUserContainer;
    public VolumeAnimUtils leftVolumeAnimUtils;
    public HSImageView leftVolumeAnimView;
    public C299140BhF mClipStrategy;
    public final CompositeDisposable mCompositeDisposable;
    public InterfaceC299020Bh3 mGiftMarqueeController;
    public final C298960Bgx mGuestLinkListener;
    public InterfaceC299080Bh9 mLinkService;
    public final C298980Bgz mLiveRoomAudioManger;
    public final C0C8C outerScopeProvider;
    public View playerContainer;
    public View rightUserContainer;
    public VolumeAnimUtils rightVolumeAnimUtils;
    public HSImageView rightVolumeAnimView;
    public View rootView;
    public TextView tvTime;
    public TextView tvTitle;
    public View userInfoContainer;
    public View userInfoContainerLine;

    public void onRemoteVideoMute(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    public void onTalkStateUpdated(String[] strArr, boolean[] zArr, int[] iArr) {
    }

    public final Button getBtn1() {
        return this.btn1;
    }

    public final Button getBtn2() {
        return this.btn2;
    }

    public final View getButtonDivider() {
        return this.buttonDivider;
    }

    public final View getButtonFinishChannel() {
        return this.buttonFinishChannel;
    }

    public final HSImageView getButtonHelp() {
        return this.buttonHelp;
    }

    public final TextView getButtonReport() {
        return this.buttonReport;
    }

    public final TextView getButtonSuspend() {
        return this.buttonSuspend;
    }

    public final View getIvBackPressArrow() {
        return this.ivBackPressArrow;
    }

    public final VolumeAnimUtils getLeftVolumeAnimUtils() {
        return this.leftVolumeAnimUtils;
    }

    public final HSImageView getLeftVolumeAnimView() {
        return this.leftVolumeAnimView;
    }

    public final InterfaceC299080Bh9 getMLinkService() {
        return this.mLinkService;
    }

    public final VolumeAnimUtils getRightVolumeAnimUtils() {
        return this.rightVolumeAnimUtils;
    }

    public final HSImageView getRightVolumeAnimView() {
        return this.rightVolumeAnimView;
    }

    public final View getRootView() {
        return this.rootView;
    }

    public final TextView getTvTitle() {
        return this.tvTitle;
    }

    public final IGuestLinkChannelInfo getChannelInfo() {
        return currentChannelInfo();
    }

    public final void hideCountDown() {
        TextView textView = this.tvTime;
        if (textView != null) {
            textView.setText("");
        }
    }

    public void setVideoMode() {
        View view = this.userInfoContainerLine;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public final IGuestLinkChannelInfo currentChannelInfo() {
        C299410Bhg c299410BhgLJIJJLI;
        InterfaceC299080Bh9 interfaceC299080Bh9 = this.mLinkService;
        if (interfaceC299080Bh9 != null && (c299410BhgLJIJJLI = interfaceC299080Bh9.LJIJJLI()) != null) {
            IGuestLinkChannelInfo iGuestLinkChannelInfo = c299410BhgLJIJJLI.LJFF;
            if (!(iGuestLinkChannelInfo instanceof C299420Bhh)) {
                return iGuestLinkChannelInfo;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mCompositeDisposable.clear();
        InterfaceC299080Bh9 interfaceC299080Bh9 = this.mLinkService;
        if (interfaceC299080Bh9 != null) {
            interfaceC299080Bh9.LIZJ(this.mGuestLinkListener);
        }
        InterfaceC299020Bh3 interfaceC299020Bh3 = this.mGiftMarqueeController;
        if (interfaceC299020Bh3 != null) {
            interfaceC299020Bh3.onDetach();
        }
        this.mGiftMarqueeController = null;
    }

    private final void sendHidePageEventToLynx() {
        ALogger.i("BaseGuestLinkMainPageDialog", "sendHidePageEventToLynx");
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("type", "guest_link_call_page_hide");
            interfaceC314510CEkDynamicService.X3("guest_link", jsonObject, "guest_link_event", false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c A[PHI: r4
      0x005c: PHI (r4v1 float) = (r4v0 float), (r4v5 float) binds: [B:23:0x0059, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initPageBackground() {
        /*
            r5 = this;
            X.0BUZ r0 = X.C0Q6W.LJJIL()
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r0.LJJI
            if (r1 == 0) goto L57
            java.lang.String r0 = "width"
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L57
            int r0 = r0.intValue()
            float r4 = (float) r0
        L17:
            java.lang.String r0 = "height"
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L5c
            int r0 = r0.intValue()
            float r3 = (float) r0
        L26:
            kotlin.jvm.internal.Ref$FloatRef r2 = new kotlin.jvm.internal.Ref$FloatRef
            r2.<init>()
            r0 = 1061158912(0x3f400000, float:0.75)
            r2.element = r0
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L3e
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 == 0) goto L3e
            r0 = 2
            float r0 = (float) r0
            float r4 = r4 * r0
            float r4 = r4 / r3
            r2.element = r4
        L3e:
            android.view.View r1 = r5.userInfoContainer
            if (r1 == 0) goto L4a
            X.0Bh1 r0 = new X.0Bh1
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L4a:
            android.view.View r1 = r5.playerContainer
            if (r1 == 0) goto L56
            X.0Bgy r0 = new X.0Bgy
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L56:
            return
        L57:
            r4 = 1135869952(0x43b40000, float:360.0)
            if (r1 == 0) goto L5c
            goto L17
        L5c:
            r3 = 1139802112(0x43f00000, float:480.0)
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog.initPageBackground():void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playerMute;
        super.onDestroy();
        C298980Bgz c298980Bgz = this.mLiveRoomAudioManger;
        c298980Bgz.getClass();
        ALogger.i("LiveRoomAudioManger", "onDestroy");
        if (C309430Bxq.LJIIL()) {
            ALogger.i("LiveRoomAudioManger", "onDestroy, user: anchor");
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.Ze(false);
            }
        } else if (!C0C7H.LJIIJ().LJIIL()) {
            ALogger.i("LiveRoomAudioManger", "onDestroy, user: audience");
        } else {
            ALogger.i("LiveRoomAudioManger", "onDestroy, user: guest");
        }
        if (c298980Bgz.LIZIZ) {
            c298980Bgz.LIZ("LiveRoomAudioManger#onDestroy", false);
        }
        C299130BhE.LIZJ();
        C298990Bh0 c298990Bh0 = c298980Bgz.LIZJ;
        if (c298990Bh0 != null) {
            c298990Bh0.LIZIZ = false;
            ALogger.i("LivePlayerMediaManager", "onDestroy");
            ILivePlayerClient iLivePlayerClient = c298990Bh0.LIZJ;
            if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (playerMute = eventHub.getPlayerMute()) != null) {
                ALogger.i("LivePlayerMediaManager", "remove playerMuteObserver");
                playerMute.removeObserver(c298990Bh0.LIZLLL);
            }
            c298990Bh0.LIZJ = null;
        }
        c298980Bgz.LIZJ = null;
        sendHidePageEventToLynx();
    }

    public void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView textView;
        HSImageView hSImageView;
        HSImageView hSImageView2;
        HSImageView hSImageView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        HSImageView hSImageView4;
        Button button;
        Button button2;
        HSImageView hSImageView5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View view = this.rootView;
        HSImageView hSImageView6 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.puz);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.userInfoContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.rootView;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.pr2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.playerContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.rootView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._31j_res_0x7f0ac2b4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.userInfoContainerLine = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view4 = this.rootView;
        if (view4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._3e3_res_0x7f0abf23);
        } else {
            textView = null;
        }
        this.tvTime = textView;
        View view5 = this.rootView;
        if (view5 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.mk5);
        } else {
            hSImageView = null;
        }
        this.ivAudience1 = hSImageView;
        View view6 = this.rootView;
        if (view6 != null) {
            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.mk6);
        } else {
            hSImageView2 = null;
        }
        this.ivAudience2 = hSImageView2;
        View view7 = this.rootView;
        if (view7 != null) {
            hSImageView3 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.mk7);
        } else {
            hSImageView3 = null;
        }
        this.ivAudience3 = hSImageView3;
        View view8 = this.rootView;
        if (view8 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.mmo);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.ivBackPressArrow = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view9 = this.rootView;
        if (view9 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.cuh);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        }
        this.buttonFinishChannel = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View view10 = this.rootView;
        if (view10 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.tv_title);
        } else {
            textView2 = null;
        }
        this.tvTitle = textView2;
        View view11 = this.rootView;
        if (view11 != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.cu7);
        } else {
            textView3 = null;
        }
        this.buttonReport = textView3;
        View view12 = this.rootView;
        if (view12 != null) {
            textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.cu__res_0x7f0a16e8);
        } else {
            textView4 = null;
        }
        this.buttonSuspend = textView4;
        View view13 = this.rootView;
        if (view13 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.cub);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
        }
        this.buttonDivider = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View view14 = this.rootView;
        if (view14 != null) {
            hSImageView4 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.cul);
        } else {
            hSImageView4 = null;
        }
        this.buttonHelp = hSImageView4;
        View view15 = this.rootView;
        if (view15 != null) {
            button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view15, R.id.ct2);
        } else {
            button = null;
        }
        this.btn1 = button;
        View view16 = this.rootView;
        if (view16 != null) {
            button2 = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view16, R.id.ct3);
        } else {
            button2 = null;
        }
        this.btn2 = button2;
        View view17 = this.rootView;
        if (view17 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view17, R.id.e2p)) != null) {
            hSImageView5 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, R.id._1gp_res_0x7f0ab2cd);
        } else {
            hSImageView5 = null;
        }
        this.leftVolumeAnimView = hSImageView5;
        View view18 = this.rootView;
        if (view18 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view18, R.id.e2r)) != null) {
            hSImageView6 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, R.id._1gp_res_0x7f0ab2cd);
        }
        this.rightVolumeAnimView = hSImageView6;
        this.leftVolumeAnimUtils = new VolumeAnimUtils(this.leftVolumeAnimView);
        this.rightVolumeAnimUtils = new VolumeAnimUtils(this.rightVolumeAnimView);
    }

    public final void setBtn1(Button button) {
        this.btn1 = button;
    }

    public final void setBtn2(Button button) {
        this.btn2 = button;
    }

    public final void setButtonDivider(View view) {
        this.buttonDivider = view;
    }

    public final void setButtonFinishChannel(View view) {
        this.buttonFinishChannel = view;
    }

    public final void setButtonHelp(HSImageView hSImageView) {
        this.buttonHelp = hSImageView;
    }

    public final void setButtonReport(TextView textView) {
        this.buttonReport = textView;
    }

    public final void setButtonSuspend(TextView textView) {
        this.buttonSuspend = textView;
    }

    public final void setChannelInfo(IGuestLinkChannelInfo iGuestLinkChannelInfo) {
        this.channelInfo = iGuestLinkChannelInfo;
    }

    public final void setIvBackPressArrow(View view) {
        this.ivBackPressArrow = view;
    }

    public final void setLeftVolumeAnimUtils(VolumeAnimUtils volumeAnimUtils) {
        this.leftVolumeAnimUtils = volumeAnimUtils;
    }

    public final void setLeftVolumeAnimView(HSImageView hSImageView) {
        this.leftVolumeAnimView = hSImageView;
    }

    public final void setMLinkService(InterfaceC299080Bh9 interfaceC299080Bh9) {
        this.mLinkService = interfaceC299080Bh9;
    }

    public final void setRightVolumeAnimUtils(VolumeAnimUtils volumeAnimUtils) {
        this.rightVolumeAnimUtils = volumeAnimUtils;
    }

    public final void setRightVolumeAnimView(HSImageView hSImageView) {
        this.rightVolumeAnimView = hSImageView;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public final void setTvTitle(TextView textView) {
        this.tvTitle = textView;
    }

    private final void updateClipDynamic(final HSImageView hSImageView) {
        if (hSImageView != null) {
            TimonTransmit.android_view_View_post(hSImageView, new Runnable() { // from class: X.0Bh6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ClipImageView clipImageView;
                    Path path;
                    Path path2;
                    if (this.a.getChannelInfo() == null) {
                        return;
                    }
                    Path path3 = new Path();
                    BaseGuestLinkMainPageDialog baseGuestLinkMainPageDialog = this.a;
                    IGuestLinkChannelInfo channelInfo = baseGuestLinkMainPageDialog.getChannelInfo();
                    Intrinsics.checkNotNull(channelInfo);
                    if (baseGuestLinkMainPageDialog.isVideoMode(baseGuestLinkMainPageDialog.getLinkerUser1(channelInfo))) {
                        C299140BhF c299140BhF = this.a.mClipStrategy;
                        if (c299140BhF != null) {
                            path2 = c299140BhF.LIZJ(0.0f, 0.0f, 0);
                        } else {
                            path2 = new Path();
                        }
                        path3.addPath(path2);
                    }
                    BaseGuestLinkMainPageDialog baseGuestLinkMainPageDialog2 = this.a;
                    IGuestLinkChannelInfo channelInfo2 = baseGuestLinkMainPageDialog2.getChannelInfo();
                    Intrinsics.checkNotNull(channelInfo2);
                    if (baseGuestLinkMainPageDialog2.isVideoMode(baseGuestLinkMainPageDialog2.getLinkerUser2(channelInfo2))) {
                        C299140BhF c299140BhF2 = this.a.mClipStrategy;
                        if (c299140BhF2 != null) {
                            path = c299140BhF2.LIZJ(0.0f, 0.0f, 1);
                        } else {
                            path = new Path();
                        }
                        path3.addPath(path);
                    }
                    HSImageView hSImageView2 = hSImageView;
                    if ((hSImageView2 instanceof ClipImageView) && (clipImageView = (ClipImageView) hSImageView2) != null) {
                        clipImageView.setMClipPath(path3);
                    }
                }
            });
        }
    }

    public final ILinkmicGuestLinkUser getLinkerUser2(IGuestLinkChannelInfo channelInfo) {
        int size;
        List<ILinkmicGuestLinkUser> list;
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        List<ILinkmicGuestLinkUser> list2 = channelInfo.b;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        if (size < 2 || (list = channelInfo.b) == null) {
            return null;
        }
        return list.get(1);
    }

    public final boolean isVideoMode(ILinkmicGuestLinkUser iLinkmicGuestLinkUser) {
        if (iLinkmicGuestLinkUser != null && iLinkmicGuestLinkUser.g == 1 && iLinkmicGuestLinkUser.h != 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Bgx] */
    public BaseGuestLinkMainPageDialog(C0C8C outerScopeProvider) {
        Intrinsics.checkNotNullParameter(outerScopeProvider, "outerScopeProvider");
        this.outerScopeProvider = outerScopeProvider;
        this.lastTalkingStatus = new LinkedHashMap();
        this.mCompositeDisposable = new CompositeDisposable();
        this.mLiveRoomAudioManger = new C298980Bgz(this);
        this.mGuestLinkListener = new C299350Bha() { // from class: X.0Bgx
            @Override // X.C299350Bha, X.InterfaceC299550Bhu
            public final void onCountDownEnd() {
                super.onCountDownEnd();
            }

            @Override // X.C299350Bha, X.InterfaceC299760BiF
            public final void LJIIIIZZ(String interactId, Boolean bool) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                this.LIZ.onRemoteVideoMute(interactId, bool);
            }

            @Override // X.C299350Bha, X.InterfaceC299550Bhu
            public final void LJIILL(long j, long j2) {
                super.LJIILL(j, j2);
                this.LIZ.renderCountDown(j2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C299350Bha, X.InterfaceC299570Bhw
            public final void LLZZ(long j, C12M5<? extends IGuestLinkJoinLinkedChannelResponse> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                super.LLZZ(j, response);
                IGuestLinkChannelInfo iGuestLinkChannelInfo = ((IGuestLinkJoinLinkedChannelResponse) response.LIZJ).b;
                if (iGuestLinkChannelInfo != null && iGuestLinkChannelInfo.g > 0) {
                    this.LIZ.hideCountDown();
                } else {
                    this.LIZ.renderCountDown(-1L);
                }
            }

            @Override // X.C299350Bha, X.InterfaceC299760BiF
            public final void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
                this.LIZ.onTalkStateUpdated(strArr, zArr, iArr);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C299350Bha, X.InterfaceC299540Bht
            public final void LJIIJ(long j, C12M5<? extends IGuestLinkEnterChannelResponse> response, long j2) {
                Intrinsics.checkNotNullParameter(response, "response");
                super.LJIIJ(j, response, j2);
                IGuestLinkChannelInfo iGuestLinkChannelInfo = ((IGuestLinkEnterChannelResponse) response.LIZJ).b;
                if (iGuestLinkChannelInfo != null && iGuestLinkChannelInfo.g > 0) {
                    this.LIZ.hideCountDown();
                } else {
                    this.LIZ.renderCountDown(-1L);
                }
                InterfaceC299020Bh3 interfaceC299020Bh3 = this.LIZ.mGiftMarqueeController;
                if (interfaceC299020Bh3 != null) {
                    interfaceC299020Bh3.reset();
                }
            }
        };
    }

    public final ILinkmicGuestLinkUser getLinkerUser1(IGuestLinkChannelInfo channelInfo) {
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        List<ILinkmicGuestLinkUser> list = channelInfo.b;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            ILinkmicGuestLinkUser iLinkmicGuestLinkUser = (ILinkmicGuestLinkUser) obj2;
            if (iLinkmicGuestLinkUser.e == LinkmicGuestLinkUserRole.LinkmicGuestLinkUserRole_Inviter.getValue() || iLinkmicGuestLinkUser.e == LinkmicGuestLinkUserRole.LinkmicGuestLinkUserRole_MatchMaking.getValue()) {
                obj = obj2;
                break;
            }
        }
        return (ILinkmicGuestLinkUser) obj;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
        }
    }

    public final void showProfile(IBaseUser iBaseUser) {
        if (Intrinsics.areEqual(iBaseUser.getIdString(), C307660Buz.LIZJ())) {
            return;
        }
        ALogger.i("BaseGuestLinkMainPageDialog", "showProfile");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        UserProfileEvent userProfileEvent = new UserProfileEvent(iBaseUser);
        userProfileEvent.setClickUserPosition("guest_link");
        userProfileEvent.setReportSource("guest_link");
        userProfileEvent.setReportType("data_card_guest_link");
        rxBusLIZJ.LIZ(userProfileEvent);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C298980Bgz c298980Bgz = this.mLiveRoomAudioManger;
        c298980Bgz.getClass();
        ALogger.i("LiveRoomAudioManger", "onCreate");
        if (C309430Bxq.LJIIL()) {
            ALogger.i("LiveRoomAudioManger", "onCreate, user: anchor");
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.Ze(true);
            }
        } else if (!C0C7H.LJIIJ().LJIIL()) {
            ALogger.i("LiveRoomAudioManger", "onCreate, user: audience");
            c298980Bgz.LIZ("onCreate", true);
        } else {
            ALogger.i("LiveRoomAudioManger", "onCreate, user: guest");
        }
        C299130BhE.LIZJ();
    }

    public final void updatePageBackground(IVoiceLiveTheme iVoiceLiveTheme) {
        HSImageView hSImageView;
        View view = this.rootView;
        if (view != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qeo);
        } else {
            hSImageView = null;
        }
        updateClipDynamic(hSImageView);
        if (iVoiceLiveTheme == null) {
            if (hSImageView != null) {
                hSImageView.setController(null);
                hSImageView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086238));
                return;
            }
            return;
        }
        if (hSImageView != null) {
            hSImageView.setController(null);
        }
        IImageModel singleStaticBackground = iVoiceLiveTheme.getSingleStaticBackground();
        if (singleStaticBackground == null) {
            singleStaticBackground = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        }
        if (hSImageView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, singleStaticBackground));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(hSImageView.getController());
            hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    private final void renderAudienceInfo(List<? extends IBaseUser> list) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.rootView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pcz)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        HSImageView hSImageView = this.ivAudience1;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        HSImageView hSImageView2 = this.ivAudience2;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(8);
        }
        HSImageView hSImageView3 = this.ivAudience3;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(8);
        }
        if (list != null) {
            IBaseUser iBaseUser = (IBaseUser) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            if (iBaseUser != null) {
                HSImageView hSImageView4 = this.ivAudience1;
                if (hSImageView4 != null) {
                    hSImageView4.setVisibility(0);
                }
                HSImageView hSImageView5 = this.ivAudience1;
                IImageModel avatarMedium = iBaseUser.getAvatarMedium();
                Intrinsics.checkNotNullExpressionValue(avatarMedium, "getAvatarMedium(...)");
                loadRoundImage(hSImageView5, avatarMedium, iBaseUser.getIdString());
            }
            IBaseUser iBaseUser2 = (IBaseUser) CollectionsKt___CollectionsKt.getOrNull(list, 1);
            if (iBaseUser2 != null) {
                HSImageView hSImageView6 = this.ivAudience2;
                if (hSImageView6 != null) {
                    hSImageView6.setVisibility(0);
                }
                HSImageView hSImageView7 = this.ivAudience2;
                IImageModel avatarMedium2 = iBaseUser2.getAvatarMedium();
                Intrinsics.checkNotNullExpressionValue(avatarMedium2, "getAvatarMedium(...)");
                loadRoundImage(hSImageView7, avatarMedium2, iBaseUser2.getIdString());
            }
            IBaseUser iBaseUser3 = (IBaseUser) CollectionsKt___CollectionsKt.getOrNull(list, 2);
            if (iBaseUser3 != null) {
                HSImageView hSImageView8 = this.ivAudience3;
                if (hSImageView8 != null) {
                    hSImageView8.setVisibility(0);
                }
                HSImageView hSImageView9 = this.ivAudience3;
                IImageModel avatarMedium3 = iBaseUser3.getAvatarMedium();
                Intrinsics.checkNotNullExpressionValue(avatarMedium3, "getAvatarMedium(...)");
                loadRoundImage(hSImageView9, avatarMedium3, iBaseUser3.getIdString());
            }
        }
    }

    public final void renderCountDown(long j) {
        if (j < 0) {
            TextView textView = this.tvTime;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1199eb));
            }
            TextView textView2 = this.tvTime;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            }
            TextView textView3 = this.tvTime;
            if (textView3 != null) {
                textView3.setTextSize(11.0f);
                return;
            }
            return;
        }
        TextView textView4 = this.tvTime;
        if (textView4 != null) {
            long j2 = 60;
            String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / j2), Long.valueOf(j % j2)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView4.setText(str);
        }
        TextView textView5 = this.tvTime;
        if (textView5 != null) {
            textView5.setTextSize(14.0f);
        }
        if (j < 60) {
            TextView textView6 = this.tvTime;
            if (textView6 != null) {
                textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
                return;
            }
            return;
        }
        TextView textView7 = this.tvTime;
        if (textView7 == null) {
            return;
        }
        textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
    }

    public void renderChannelInfo(IGuestLinkChannelInfo channelInfo) {
        int size;
        int size2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        List<ILinkmicGuestLinkUser> list;
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        IGuestLinkChannelInfo channelInfo2 = getChannelInfo();
        if (channelInfo2 != null && (list = channelInfo2.b) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        List<ILinkmicGuestLinkUser> list2 = channelInfo.b;
        if (list2 != null) {
            size2 = list2.size();
        } else {
            size2 = 0;
        }
        if (size2 < size || (channelInfo instanceof C299420Bhh)) {
            return;
        }
        updatePageBackground(channelInfo.l);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderChannelInfo: channelInfo: ");
        sb.append(channelInfo);
        ALogger.d("BaseGuestLinkMainPageDialog", StringBuilderCache.release(sb));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
        if (isVideoMode(getLinkerUser1(channelInfo))) {
            View view = this.rootView;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e2q);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
            }
            this.leftUserContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View view2 = this.rootView;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e2p)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
            }
            setVideoMode();
        } else {
            View view3 = this.rootView;
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.e2p);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.leftUserContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view4 = this.rootView;
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.e2q)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
        if (isVideoMode(getLinkerUser2(channelInfo))) {
            View view5 = this.rootView;
            if (view5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.e2s);
            }
            this.rightUserContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            View view6 = this.rootView;
            if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.e2r)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            setVideoMode();
        } else {
            View view7 = this.rootView;
            if (view7 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.e2r);
            }
            this.rightUserContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            View view8 = this.rootView;
            if (view8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.e2s)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
        }
        View view9 = this.leftUserContainer;
        if (view9 != null) {
            view9.setVisibility(0);
        }
        View view10 = this.rightUserContainer;
        if (view10 != null) {
            view10.setVisibility(0);
        }
        View view11 = this.rootView;
        if (view11 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id._1pv_res_0x7f0ab440)) != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1199d8, Long.valueOf(channelInfo.k)));
        }
        renderAudienceInfo(channelInfo.c);
        ILinkmicGuestLinkUser linkerUser1 = getLinkerUser1(channelInfo);
        View view12 = this.leftUserContainer;
        Intrinsics.checkNotNull(view12, "null cannot be cast to non-null type android.view.ViewGroup");
        renderUserInfo(linkerUser1, (ViewGroup) view12, R.drawable.__res_0x7f08623b, isVideoMode(linkerUser1));
        ILinkmicGuestLinkUser linkerUser2 = getLinkerUser2(channelInfo);
        View view13 = this.rightUserContainer;
        Intrinsics.checkNotNull(view13, "null cannot be cast to non-null type android.view.ViewGroup");
        renderUserInfo(linkerUser2, (ViewGroup) view13, R.drawable.__res_0x7f08623c, isVideoMode(linkerUser2));
    }

    private final void hideAudioAnimation(VolumeAnimUtils volumeAnimUtils, HSImageView hSImageView) {
        if (volumeAnimUtils != null) {
            volumeAnimUtils.stopWhenAnimEnd();
        }
        if (hSImageView != null && !hSImageView.LJI()) {
            hSImageView.setController(null);
            hSImageView.setVisibility(4);
        }
    }

    private final void startAudioAnimation(VolumeAnimUtils volumeAnimUtils, HSImageView hSImageView) {
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        String str = C0Q6W.LJJLIIIJ().LJII;
        if (volumeAnimUtils != null) {
            volumeAnimUtils.invalidateState(str);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        GiftMarqueeContainer giftMarqueeContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C299410Bhg c299410BhgLJIJJLI;
        PublishSubject publishSubject;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initPageBackground();
        IGuestLinkChannelInfo iGuestLinkChannelInfoCurrentChannelInfo = currentChannelInfo();
        if (iGuestLinkChannelInfoCurrentChannelInfo != null) {
            renderChannelInfo(iGuestLinkChannelInfoCurrentChannelInfo);
        }
        InterfaceC299080Bh9 interfaceC299080Bh9 = this.mLinkService;
        if (interfaceC299080Bh9 != null && (c299410BhgLJIJJLI = interfaceC299080Bh9.LJIJJLI()) != null && (publishSubject = c299410BhgLJIJJLI.LJ) != null && (disposableSubscribe = publishSubject.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 338), 161), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(112), 161))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.mCompositeDisposable);
        }
        InterfaceC299080Bh9 interfaceC299080Bh92 = this.mLinkService;
        if (interfaceC299080Bh92 != null) {
            interfaceC299080Bh92.LIZLLL(this.mGuestLinkListener, false);
        }
        View view2 = this.rootView;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.pcz)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 170));
        }
        View view3 = this.rootView;
        if (view3 != null && (giftMarqueeContainer = (GiftMarqueeContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.j01)) != null) {
            C299290BhU c299290BhU = new C299290BhU(giftMarqueeContainer, this.outerScopeProvider);
            this.mGiftMarqueeController = c299290BhU;
            c299290BhU.LIZIZ();
        }
    }

    private final void loadRoundImage(HSImageView hSImageView, IImageModel iImageModel, String str) {
        if (hSImageView == null) {
            return;
        }
        ImageUtil.LJIIL(hSImageView, iImageModel);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bbb, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void updateUserTalkState(ILinkmicGuestLinkUser iLinkmicGuestLinkUser, VolumeAnimUtils volumeAnimUtils, HSImageView hSImageView, int i) {
        String str;
        if (isVideoMode(iLinkmicGuestLinkUser)) {
            return;
        }
        boolean z = true;
        if (VolumeAnimUtils.getVolumeState(i, true) <= 0) {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Map<String, Boolean> map = this.lastTalkingStatus;
        if (iLinkmicGuestLinkUser != null) {
            str = iLinkmicGuestLinkUser.i;
        } else {
            str = null;
        }
        Intrinsics.checkNotNull(str);
        if (Intrinsics.areEqual(boolValueOf, map.get(str))) {
            return;
        }
        if (z) {
            startAudioAnimation(volumeAnimUtils, hSImageView);
        } else {
            hideAudioAnimation(volumeAnimUtils, hSImageView);
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        Map<String, Boolean> map2 = this.lastTalkingStatus;
        String str2 = iLinkmicGuestLinkUser.i;
        Intrinsics.checkNotNull(str2);
        map2.put(str2, boolValueOf2);
    }

    private final void renderUserInfo(ILinkmicGuestLinkUser iLinkmicGuestLinkUser, ViewGroup viewGroup, int i, boolean z) {
        if (iLinkmicGuestLinkUser != null) {
            IBaseUser iBaseUser = iLinkmicGuestLinkUser.b;
            if (iBaseUser != null) {
                if (z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS16S0200000_2(this, iBaseUser, 85));
                } else {
                    HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ntd);
                    if (hSImageView != null) {
                        IImageModel avatarMedium = iBaseUser.getAvatarMedium();
                        Intrinsics.checkNotNullExpressionValue(avatarMedium, "getAvatarMedium(...)");
                        loadRoundImage(hSImageView, avatarMedium, iBaseUser.getIdString());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS16S0200000_2(this, iBaseUser, 86));
                    }
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_user_name);
                if (textView != null) {
                    textView.setText(iBaseUser.getNickName());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pn8);
                int i2 = 0;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    String str = iLinkmicGuestLinkUser.d;
                    if (str != null && str.length() == 0) {
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2v7_res_0x7f0abb88);
                        if (textView2 != null) {
                            textView2.setText("0");
                        }
                    } else {
                        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2v7_res_0x7f0abb88);
                        if (textView3 != null) {
                            textView3.setText(iLinkmicGuestLinkUser.d);
                        }
                    }
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3i3_res_0x7f0abfc5);
                if (iLinkmicGuestLinkUser.e != LinkmicGuestLinkUserRole.LinkmicGuestLinkUserRole_Inviter.getValue()) {
                    i2 = 8;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i2);
                viewGroup.setBackground(null);
                return;
            }
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ntd);
        if (imageView != null) {
            imageView.setTag(null);
            LiveImageUtils.LJIIJJI(imageView, R.drawable.__res_0x7f086872);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_user_name);
        if (textView4 != null) {
            textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1199f4));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pn8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2v7_res_0x7f0abb88);
            if (textView5 != null) {
                textView5.setText("0");
            }
        }
        viewGroup.setBackgroundResource(i);
    }
}
