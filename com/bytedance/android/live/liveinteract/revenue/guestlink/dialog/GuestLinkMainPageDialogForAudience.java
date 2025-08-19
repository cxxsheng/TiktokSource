package com.bytedance.android.live.liveinteract.revenue.guestlink.dialog;

import O.O;
import X.C0C7H;
import X.C0C8C;
import X.C0Q6W;
import X.C1621630sBy;
import X.C1862607Bd;
import X.C293090BUa;
import X.C297850BfA;
import X.C298940Bgv;
import X.C298950Bgw;
import X.C299350Bha;
import X.C299410Bhg;
import X.C309430Bxq;
import X.InterfaceC1698806eF;
import X.InterfaceC299080Bh9;
import Y.ACListenerS242S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS535S0100000_6;
import Y.AObjectS146S0100000_6;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo;
import com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForAudience;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkEnterChannelResponse;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class GuestLinkMainPageDialogForAudience extends BaseGuestLinkMainPageDialog {
    public static final C298950Bgw Companion = new Object() { // from class: X.0Bgw
    };
    public final C298940Bgv guestLinkListener;
    public ILivePlayerClient mChannelPlayerClient;
    public LivePlayerView mChannelPlayerView;
    public DataCenter mDataCenter;
    public IGuestLinkEnterChannelResponse mEnterChannelResponse;
    public boolean mIsCurrentOnline;
    public final InterfaceC1698806eF<Integer> mLinkPlayStateObserver;
    public final C0C8C outerScopeProvider;

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog
    public void setVideoMode() {
        LivePlayerView livePlayerView = this.mChannelPlayerView;
        if (livePlayerView != null) {
            livePlayerView.setVisibility(0);
        }
    }

    public final void stopPlay() {
        ALogger.i("GuestLinkMainPageDialogForAudience", "stopPlay");
        ILivePlayerClient iLivePlayerClient = this.mChannelPlayerClient;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.stop();
        }
    }

    private final void releaseChannelPlayer() {
        ALogger.i("GuestLinkMainPageDialogForAudience", "releaseLivePlayer");
        ILivePlayerClient iLivePlayerClient = this.mChannelPlayerClient;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.release();
        }
        this.mChannelPlayerClient = null;
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ALogger.i("GuestLinkMainPageDialogForAudience", "onDestroyView");
        super.onDestroyView();
        releaseChannelPlayer();
        InterfaceC299080Bh9 mLinkService = getMLinkService();
        if (mLinkService != null) {
            mLinkService.LIZJ(this.guestLinkListener);
        }
    }

    private final void initChannelPlayerView() {
        LivePlayerView livePlayerView;
        ViewStub viewStub;
        View viewInflate;
        ALogger.i("GuestLinkMainPageDialogForAudience", "initChannelPlayerView");
        View rootView = getRootView();
        ILivePlayerClient client = null;
        if (rootView != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.o9_)) != null && (viewInflate = viewStub.inflate()) != null) {
            livePlayerView = (LivePlayerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o9__res_0x7f0a6578);
        } else {
            livePlayerView = null;
        }
        this.mChannelPlayerView = livePlayerView;
        if (livePlayerView != null) {
            client = livePlayerView.getClient();
        }
        this.mChannelPlayerClient = client;
    }

    public final void dismissAndLeaveChannel() {
        ALogger.i("GuestLinkMainPageDialogForAudience", "dismissAndLeaveChannel");
        if (isShowing()) {
            IGuestLinkChannelInfo iGuestLinkChannelInfoCurrentChannelInfo = currentChannelInfo();
            if (iGuestLinkChannelInfoCurrentChannelInfo != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("leaveChannel, channelId: ");
                sb.append(iGuestLinkChannelInfoCurrentChannelInfo.d);
                ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
                InterfaceC299080Bh9 mLinkService = getMLinkService();
                if (mLinkService != null) {
                    mLinkService.LJIIJJI(C309430Bxq.LJJJJZ(), iGuestLinkChannelInfoCurrentChannelInfo.d, "dismissAndLeaveChannel", true);
                }
            }
            dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, android.app.Dialog, com.bytedance.android.livesdk.widget.LiveDialog] */
    public final void finishChannelBtnClickListener() {
        ALogger.i("GuestLinkMainPageDialogForAudience", "click finishChannel");
        IGuestLinkChannelInfo iGuestLinkChannelInfoCurrentChannelInfo = currentChannelInfo();
        if (iGuestLinkChannelInfoCurrentChannelInfo != null) {
            C293090BUa.LJFF(false, iGuestLinkChannelInfoCurrentChannelInfo, "end", Long.valueOf((TimeUtil.LIZJ() - iGuestLinkChannelInfoCurrentChannelInfo.h) / 1000));
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String strLJJIII = C0Q6W.LJJIL().LJIJJ;
        if (strLJJIII == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199e7);
        }
        String strLJJIII2 = C0Q6W.LJJIL().LJIJJLI;
        if (strLJJIII2 == null) {
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1199e3);
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(requireContext(), 0);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LIZJ = strLJJIII;
        c297850BfA.LIZLLL = strLJJIII2;
        builder.LJ(16.0f);
        builder.LIZIZ(0, R.string.__res_0x7f1199e5, new ACListenerS535S0100000_6(objectRef, 34));
        builder.LIZIZ(1, R.string.__res_0x7f1199e6, new ACListenerS242S0200000_6(this, objectRef, 17));
        ?? LIZ = builder.LIZ();
        objectRef.element = LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LIZ);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        ALogger.i("GuestLinkMainPageDialogForAudience", "onBackPressed");
        IGuestLinkChannelInfo iGuestLinkChannelInfoCurrentChannelInfo = currentChannelInfo();
        if (iGuestLinkChannelInfoCurrentChannelInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("leaveChannel, channelId: ");
            sb.append(iGuestLinkChannelInfoCurrentChannelInfo.d);
            ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
            C293090BUa.LJFF(false, iGuestLinkChannelInfoCurrentChannelInfo, "out", null);
            InterfaceC299080Bh9 mLinkService = getMLinkService();
            if (mLinkService != null) {
                mLinkService.LJIIJJI(C309430Bxq.LJJJJZ(), iGuestLinkChannelInfoCurrentChannelInfo.d, "onBackPressed", true);
            }
        }
        dismiss();
        return super.onBackPressed();
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog, androidx.fragment.app.Fragment
    public void onDestroy() {
        ALogger.i("GuestLinkMainPageDialogForAudience", "onDestroy");
        super.onDestroy();
        IGuestLinkChannelInfo iGuestLinkChannelInfoCurrentChannelInfo = currentChannelInfo();
        if (iGuestLinkChannelInfoCurrentChannelInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy -> leaveChannel, channelId: ");
            sb.append(iGuestLinkChannelInfoCurrentChannelInfo.d);
            ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
            InterfaceC299080Bh9 mLinkService = getMLinkService();
            if (mLinkService != null) {
                mLinkService.LJIIJJI(C309430Bxq.LJJJJZ(), iGuestLinkChannelInfoCurrentChannelInfo.d, "GuestLinkMainPageDialogForAudience#onDestroy", false);
            }
        }
        this.mDataCenter = null;
        C0C7H.LJIIJ().LJIIIZ(this.mLinkPlayStateObserver);
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog
    public void initView() {
        IGuestLinkChannelInfo iGuestLinkChannelInfoCurrentChannelInfo;
        C299410Bhg c299410BhgLJIJJLI;
        IGuestLinkEnterChannelResponse iGuestLinkEnterChannelResponse;
        String str;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        super.initView();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._1fo_res_0x7f0ab2a4)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, new ACListenerS40S0100000_2(this, 405));
        }
        View ivBackPressArrow = getIvBackPressArrow();
        if (ivBackPressArrow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ivBackPressArrow, new ACListenerS40S0100000_2(this, 406));
        }
        View ivBackPressArrow2 = getIvBackPressArrow();
        if (ivBackPressArrow2 != null) {
            ivBackPressArrow2.setVisibility(0);
        }
        TextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            String strLJJIII = C0Q6W.LJJIL().LJIILJJIL;
            if (strLJJIII == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199f2);
            }
            tvTitle.setText(strLJJIII);
        }
        IGuestLinkEnterChannelResponse iGuestLinkEnterChannelResponse2 = this.mEnterChannelResponse;
        if (iGuestLinkEnterChannelResponse2 == null || (iGuestLinkChannelInfoCurrentChannelInfo = iGuestLinkEnterChannelResponse2.b) == null) {
            iGuestLinkChannelInfoCurrentChannelInfo = currentChannelInfo();
        }
        if (C309430Bxq.LJJI()) {
            View buttonFinishChannel = getButtonFinishChannel();
            if (buttonFinishChannel != null) {
                buttonFinishChannel.setVisibility(0);
            }
            View buttonFinishChannel2 = getButtonFinishChannel();
            if (buttonFinishChannel2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buttonFinishChannel2, new ACListenerS40S0100000_2(this, 407));
            }
        } else {
            TextView buttonReport = getButtonReport();
            if (buttonReport != null) {
                buttonReport.setVisibility(0);
            }
            TextView buttonReport2 = getButtonReport();
            if (buttonReport2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buttonReport2, new ACListenerS41S0100000_3(this, 68));
            }
            if (C1862607Bd.LIZ(this.mDataCenter)) {
                TextView buttonSuspend = getButtonSuspend();
                if (buttonSuspend != null) {
                    buttonSuspend.setVisibility(0);
                }
                View buttonDivider = getButtonDivider();
                if (buttonDivider != null) {
                    buttonDivider.setVisibility(0);
                }
                TextView buttonSuspend2 = getButtonSuspend();
                if (buttonSuspend2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buttonSuspend2, new ACListenerS40S0100000_2(this, 408));
                }
            }
        }
        Button btn1 = getBtn1();
        if (btn1 != null) {
            String strLJJIII2 = C0Q6W.LJJIL().LJIILL;
            if (strLJJIII2 == null) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1199da);
            }
            btn1.setText(strLJJIII2);
        }
        Button btn12 = getBtn1();
        if (btn12 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btn12, new ACListenerS43S0100000_6(this, 171));
        }
        Button btn2 = getBtn2();
        if (btn2 != null) {
            String strLJJIII3 = C0Q6W.LJJIL().LJIILLIIL;
            if (strLJJIII3 == null) {
                strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f1199db);
            }
            btn2.setText(strLJJIII3);
        }
        Button btn22 = getBtn2();
        if (btn22 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btn22, new ACListenerS43S0100000_6(this, 172));
        }
        initChannelPlayerView();
        InterfaceC299080Bh9 mLinkService = getMLinkService();
        if (mLinkService != null && (c299410BhgLJIJJLI = mLinkService.LJIJJLI()) != null && (iGuestLinkEnterChannelResponse = c299410BhgLJIJJLI.LIZLLL) != null && (str = iGuestLinkEnterChannelResponse.c) != null) {
            startPlay(str);
        }
        if (iGuestLinkChannelInfoCurrentChannelInfo == null || iGuestLinkChannelInfoCurrentChannelInfo.g <= 0) {
            renderCountDown(-1L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Bgv] */
    public GuestLinkMainPageDialogForAudience(C0C8C outerScopeProvider) {
        super(outerScopeProvider);
        Intrinsics.checkNotNullParameter(outerScopeProvider, "outerScopeProvider");
        this.outerScopeProvider = outerScopeProvider;
        this.mIsCurrentOnline = C0C7H.LJIIJ().LJIIL();
        this.mLinkPlayStateObserver = new InterfaceC1698806eF() { // from class: X.0BUe
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) throws JSONException {
                InterfaceC299080Bh9 mLinkService;
                if (this.a.mIsCurrentOnline != C0C7H.LJIIJ().LJIIL()) {
                    String state = String.valueOf(obj);
                    Intrinsics.checkNotNullParameter(state, "state");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("state", state);
                    C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.GuestLink, MultiTraceData$TraceEvent.GuestLinkerMedia, "guest_link_player_load_state_change", 0, null, jSONObject, 88);
                    this.a.mIsCurrentOnline = C0C7H.LJIIJ().LJIIL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update mIsCurrentOnline: ");
                    sb.append(this.a.mIsCurrentOnline);
                    sb.append(", leaveChannel");
                    ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
                    IGuestLinkChannelInfo iGuestLinkChannelInfoCurrentChannelInfo = this.a.currentChannelInfo();
                    if (iGuestLinkChannelInfoCurrentChannelInfo != null && (mLinkService = this.a.getMLinkService()) != null) {
                        mLinkService.LJIIJJI(C309430Bxq.LJJJJZ(), iGuestLinkChannelInfoCurrentChannelInfo.d, "LinkPlayerStateChange", true);
                    }
                    this.a.dismiss();
                }
            }
        };
        this.guestLinkListener = new C299350Bha() { // from class: X.0Bgv
            @Override // X.C299350Bha, X.InterfaceC299540Bht
            public final void LJIJI(long j, Throwable throwable, long j2) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                super.LJIJI(j, throwable, j2);
                ALogger.e("GuestLinkMainPageDialogForAudience", "onEnterChannelFailed");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C299350Bha, X.InterfaceC299540Bht
            public final void LJIIJ(long j, C12M5<? extends IGuestLinkEnterChannelResponse> response, long j2) {
                IGuestLinkChannelInfo iGuestLinkChannelInfo;
                Intrinsics.checkNotNullParameter(response, "response");
                ALogger.i("GuestLinkMainPageDialogForAudience", "onEnterChannelSuccess");
                super.LJIIJ(j, response, j2);
                String str = ((IGuestLinkEnterChannelResponse) response.LIZJ).c;
                if (str != null) {
                    GuestLinkMainPageDialogForAudience guestLinkMainPageDialogForAudience = this.LIZ;
                    guestLinkMainPageDialogForAudience.stopPlay();
                    guestLinkMainPageDialogForAudience.startPlay(str);
                }
                IGuestLinkEnterChannelResponse iGuestLinkEnterChannelResponse = (IGuestLinkEnterChannelResponse) response.LIZJ;
                if (iGuestLinkEnterChannelResponse != null && (iGuestLinkChannelInfo = iGuestLinkEnterChannelResponse.b) != null) {
                    C293090BUa.LJI(false, iGuestLinkChannelInfo);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IGuestLinkChannelInfo iGuestLinkChannelInfo;
        ALogger.i("GuestLinkMainPageDialogForAudience", "onCreate");
        super.onCreate(bundle);
        IGuestLinkEnterChannelResponse iGuestLinkEnterChannelResponse = this.mEnterChannelResponse;
        if (iGuestLinkEnterChannelResponse != null && (iGuestLinkChannelInfo = iGuestLinkEnterChannelResponse.b) != null) {
            C293090BUa.LJI(false, iGuestLinkChannelInfo);
        }
        if (C309430Bxq.LJIIL() || C0C7H.LJIIJ().LJIIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f1199d9);
        }
        C0C7H.LJIIJ().LJI(this.mLinkPlayStateObserver);
    }

    public final void onSeiUpdate(String str) {
        try {
            String string = JSONObjectProtectorUtils.getString(LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str), "infos");
            GsonUtil gsonUtil = GsonUtil.LIZ;
            Intrinsics.checkNotNull(string);
            parseTalkInfos((ArrayList) GsonUtil.LIZ(string, new ArrayList().getClass()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.gue4.di.gue25", "oseiu", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("GuestLinkMainPageDialogForAudience", O.C("onSeiUpdate error: ", e.getMessage()));
        }
    }

    public final void startPlay(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlay: ");
        sb.append(str);
        ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.streamData(str);
        builder.getClass();
        builder.LIZIZ = "origin";
        builder.LJI = false;
        builder.mute(false);
        LiveRequest liveRequestBuild = builder.build();
        ILivePlayerClient iLivePlayerClient = this.mChannelPlayerClient;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.stream(liveRequestBuild, new ALambdaS890S0100000_6(this, 339));
        }
    }

    private final void parseTalkInfos(ArrayList<Map<String, Object>> arrayList) {
        Number number;
        String str;
        if (arrayList != null) {
            Iterator<Map<String, Object>> it = arrayList.iterator();
            while (it.hasNext()) {
                Map<String, Object> next = it.next();
                boolean z = next.get("talk") instanceof Double;
                Object obj = next.get("uid");
                String str2 = null;
                if (!(obj instanceof String)) {
                    obj = null;
                }
                Object obj2 = next.get("volume");
                if (!(obj2 instanceof Double) || (number = (Number) obj2) == null) {
                    number = 0;
                }
                IGuestLinkChannelInfo channelInfo = getChannelInfo();
                Intrinsics.checkNotNull(channelInfo);
                ILinkmicGuestLinkUser linkerUser1 = getLinkerUser1(channelInfo);
                if (linkerUser1 != null) {
                    str = linkerUser1.i;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, obj)) {
                    updateUserTalkState(linkerUser1, getLeftVolumeAnimUtils(), getLeftVolumeAnimView(), number.intValue());
                }
                IGuestLinkChannelInfo channelInfo2 = getChannelInfo();
                Intrinsics.checkNotNull(channelInfo2);
                ILinkmicGuestLinkUser linkerUser2 = getLinkerUser2(channelInfo2);
                if (linkerUser2 != null) {
                    str2 = linkerUser2.i;
                }
                if (Intrinsics.areEqual(str2, obj)) {
                    updateUserTalkState(linkerUser2, getRightVolumeAnimUtils(), getRightVolumeAnimView(), number.intValue());
                }
            }
        }
    }

    public final void registerPlayerEvent(LifecycleOwner lifecycleOwner) {
        IRoomEventHub eventHub;
        MutableLiveData<String> seiUpdate;
        IRoomEventHub eventHub2;
        MutableLiveData<String> playerMediaError;
        IRoomEventHub eventHub3;
        MutableLiveData<Boolean> released;
        IRoomEventHub eventHub4;
        MutableLiveData<Boolean> playResume;
        IRoomEventHub eventHub5;
        MutableLiveData<Boolean> stopped;
        IRoomEventHub eventHub6;
        MutableLiveData<Boolean> playComplete;
        IRoomEventHub eventHub7;
        MutableLiveData<Boolean> playing;
        IRoomEventHub eventHub8;
        MutableLiveData<Boolean> firstFrame;
        if (lifecycleOwner != null) {
            ILivePlayerClient iLivePlayerClient = this.mChannelPlayerClient;
            if (iLivePlayerClient != null && (eventHub8 = iLivePlayerClient.getEventHub()) != null && (firstFrame = eventHub8.getFirstFrame()) != null) {
                firstFrame.observe(lifecycleOwner, new Observer() { // from class: X.01kC
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                            ALogger.i("GuestLinkMainPageDialogForAudience", "registerPlayerEvent firstFrame");
                        }
                    }
                });
            }
            ILivePlayerClient iLivePlayerClient2 = this.mChannelPlayerClient;
            if (iLivePlayerClient2 != null && (eventHub7 = iLivePlayerClient2.getEventHub()) != null && (playing = eventHub7.getPlaying()) != null) {
                playing.observe(lifecycleOwner, new Observer() { // from class: X.01k7
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("registerPlayerEvent playing: ");
                        sb.append(obj);
                        ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
                    }
                });
            }
            ILivePlayerClient iLivePlayerClient3 = this.mChannelPlayerClient;
            if (iLivePlayerClient3 != null && (eventHub6 = iLivePlayerClient3.getEventHub()) != null && (playComplete = eventHub6.getPlayComplete()) != null) {
                playComplete.observe(lifecycleOwner, new Observer() { // from class: X.01k8
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("registerPlayerEvent playComplete: ");
                        sb.append(obj);
                        ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
                    }
                });
            }
            ILivePlayerClient iLivePlayerClient4 = this.mChannelPlayerClient;
            if (iLivePlayerClient4 != null && (eventHub5 = iLivePlayerClient4.getEventHub()) != null && (stopped = eventHub5.getStopped()) != null) {
                stopped.observe(lifecycleOwner, new Observer() { // from class: X.01k9
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("registerPlayerEvent stopped: ");
                        sb.append(obj);
                        ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
                    }
                });
            }
            ILivePlayerClient iLivePlayerClient5 = this.mChannelPlayerClient;
            if (iLivePlayerClient5 != null && (eventHub4 = iLivePlayerClient5.getEventHub()) != null && (playResume = eventHub4.getPlayResume()) != null) {
                playResume.observe(lifecycleOwner, new Observer() { // from class: X.01kA
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("registerPlayerEvent playResume: ");
                        sb.append(obj);
                        ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
                    }
                });
            }
            ILivePlayerClient iLivePlayerClient6 = this.mChannelPlayerClient;
            if (iLivePlayerClient6 != null && (eventHub3 = iLivePlayerClient6.getEventHub()) != null && (released = eventHub3.getReleased()) != null) {
                released.observe(lifecycleOwner, new Observer() { // from class: X.01kB
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("registerPlayerEvent released: ");
                        sb.append(obj);
                        ALogger.i("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
                    }
                });
            }
            ILivePlayerClient iLivePlayerClient7 = this.mChannelPlayerClient;
            if (iLivePlayerClient7 != null && (eventHub2 = iLivePlayerClient7.getEventHub()) != null && (playerMediaError = eventHub2.getPlayerMediaError()) != null) {
                playerMediaError.observe(lifecycleOwner, new Observer() { // from class: X.01k6
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        String str = (String) obj;
                        if (!TextUtils.isEmpty(str)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("registerPlayerEvent playerMediaError: ");
                            sb.append(str);
                            ALogger.e("GuestLinkMainPageDialogForAudience", StringBuilderCache.release(sb));
                        }
                    }
                });
            }
            ILivePlayerClient iLivePlayerClient8 = this.mChannelPlayerClient;
            if (iLivePlayerClient8 != null && (eventHub = iLivePlayerClient8.getEventHub()) != null && (seiUpdate = eventHub.getSeiUpdate()) != null) {
                seiUpdate.observe(lifecycleOwner, new AObjectS146S0100000_6(this, 35));
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ALogger.i("GuestLinkMainPageDialogForAudience", "onViewCreated");
        super.onViewCreated(view, bundle);
        InterfaceC299080Bh9 mLinkService = getMLinkService();
        if (mLinkService != null) {
            mLinkService.LIZLLL(this.guestLinkListener, false);
        }
    }

    public final void updateInitParams(InterfaceC299080Bh9 interfaceC299080Bh9, IGuestLinkEnterChannelResponse iGuestLinkEnterChannelResponse, DataCenter dataCenter) {
        setMLinkService(interfaceC299080Bh9);
        this.mEnterChannelResponse = iGuestLinkEnterChannelResponse;
        this.mDataCenter = dataCenter;
    }
}
