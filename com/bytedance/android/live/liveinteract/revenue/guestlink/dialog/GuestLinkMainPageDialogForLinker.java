package com.bytedance.android.live.liveinteract.revenue.guestlink.dialog;

import X.C0C8C;
import X.C0Q6W;
import X.C1621630sBy;
import X.C18567078w;
import X.C1887107Ko;
import X.C293090BUa;
import X.C299090BhA;
import X.C299410Bhg;
import X.C309430Bxq;
import X.C936650aNA;
import X.InterfaceC1269100j1N;
import X.InterfaceC1461790o2A;
import X.InterfaceC299080Bh9;
import X.InterfaceC299630Bi2;
import X.InterfaceC299770BiG;
import X.InterfaceC313390CAc;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.os.Bundle;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo;
import com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkUser;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForLinker;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class GuestLinkMainPageDialogForLinker extends BaseGuestLinkMainPageDialog {
    public static final C299090BhA Companion = new Object() { // from class: X.0BhA
    };
    public boolean hasReportPageShow;
    public final InterfaceC1269100j1N liveLifeCycleListener;
    public IVoiceLiveTheme mChannelBackground;
    public long mInitCallDuration;
    public long mInitChannelId;
    public long mInitScore;
    public final C0C8C outerScopeProvider;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog
    public void setVideoMode() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.setVideoMode();
        View rootView = getRootView();
        if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.o_f_res_0x7f0a65f9)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }

    private final void addSurfaceView() {
        InterfaceC316240CLb interfaceC316240CLbLJIJJ;
        SurfaceView surfaceView;
        Window window;
        ViewGroup viewGroup;
        InterfaceC313390CAc interfaceC313390CAc;
        InterfaceC299630Bi2 interfaceC299630Bi2LIZ;
        InterfaceC299080Bh9 mLinkService = getMLinkService();
        ViewGroup viewGroup2 = null;
        if (mLinkService != null && (interfaceC299630Bi2LIZ = mLinkService.LIZ()) != null) {
            interfaceC316240CLbLJIJJ = interfaceC299630Bi2LIZ.LJIJJ();
        } else {
            interfaceC316240CLbLJIJJ = null;
        }
        if ((interfaceC316240CLbLJIJJ instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLbLJIJJ) != null) {
            surfaceView = interfaceC313390CAc.getSurfaceView();
        } else {
            surfaceView = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addSurfaceView: surfaceView: ");
        sb.append(surfaceView);
        ALogger.e("GuestLinkMainPageDialogForLinker", StringBuilderCache.release(sb));
        if (surfaceView == null) {
            return;
        }
        ViewParent parent = surfaceView.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, surfaceView);
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.o_f_res_0x7f0a65f9);
        }
        if (viewGroup2 != null && viewGroup2.indexOfChild(surfaceView) == -1) {
            viewGroup2.addView(surfaceView);
        }
        InterfaceC639450Ovs liveStream = ((InterfaceC313390CAc) interfaceC316240CLbLJIJJ).getLiveStream();
        if (liveStream != null) {
            liveStream.j(true);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog, androidx.fragment.app.Fragment
    public void onDestroy() {
        InterfaceC299630Bi2 interfaceC299630Bi2LIZ;
        Client clientLJIILJJIL;
        C299410Bhg c299410BhgLJIJJLI;
        super.onDestroy();
        InterfaceC299080Bh9 mLinkService = getMLinkService();
        if (mLinkService != null && (c299410BhgLJIJJLI = mLinkService.LJIJJLI()) != null && c299410BhgLJIJJLI.LIZ) {
            ALogger.e("GuestLinkMainPageDialogForLinker", "onDestroy -> finishChannel");
            InterfaceC299080Bh9 mLinkService2 = getMLinkService();
            if (mLinkService2 != null) {
                mLinkService2.LJIILIIL("GuestLinkMainPageDialogForLinker#onDestroy");
            }
        }
        InterfaceC299080Bh9 mLinkService3 = getMLinkService();
        if (mLinkService3 != null && (interfaceC299630Bi2LIZ = mLinkService3.LIZ()) != null && (clientLJIILJJIL = interfaceC299630Bi2LIZ.LJIILJJIL()) != null) {
            clientLJIILJJIL.LLJZ(null);
        }
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZIZ(this.liveLifeCycleListener);
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog
    public void initView() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        super.initView();
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0BhD
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._1fo_res_0x7f0ab2a4)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, new View.OnClickListener() { // from class: X.04eg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1191904eg.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1191904eg viewOnClickListenerC1191904eg, View view) {
                    String simpleName;
                    viewOnClickListenerC1191904eg.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1191904eg.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.gue4.di.GuestLinkMainPageDialogForLinker$initView$2", "com_bytedance_android_live_liveinteract_revenue_guestlink_dialog_GuestLinkMainPageDialogForLinker$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View ivBackPressArrow = getIvBackPressArrow();
        if (ivBackPressArrow != null) {
            ivBackPressArrow.setVisibility(8);
        }
        TextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            String strLJJIII = C0Q6W.LJJIL().LJIIJJI;
            if (strLJJIII == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199f3);
            }
            tvTitle.setText(strLJJIII);
        }
        HSImageView buttonHelp = getButtonHelp();
        if (buttonHelp != null) {
            buttonHelp.setVisibility(0);
        }
        HSImageView buttonHelp2 = getButtonHelp();
        if (buttonHelp2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buttonHelp2, new ACListenerS43S0100000_6(this, 173));
        }
        Button btn1 = getBtn1();
        if (btn1 != null) {
            String strLJJIII2 = C0Q6W.LJJIL().LJIIL;
            if (strLJJIII2 == null) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1199de);
            }
            btn1.setText(strLJJIII2);
        }
        Button btn12 = getBtn1();
        if (btn12 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btn12, new ACListenerS43S0100000_6(this, 174));
        }
        Button btn2 = getBtn2();
        if (btn2 != null) {
            String strLJJIII3 = C0Q6W.LJJIL().LJIILIIL;
            if (strLJJIII3 == null) {
                strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f1199f0);
            }
            btn2.setText(strLJJIII3);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getBtn2(), new ACListenerS43S0100000_6(this, 175));
        if (this.mInitCallDuration <= 0) {
            renderCountDown(-1L);
        }
        addSurfaceView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuestLinkMainPageDialogForLinker(C0C8C outerScopeProvider) {
        super(outerScopeProvider);
        Intrinsics.checkNotNullParameter(outerScopeProvider, "outerScopeProvider");
        this.outerScopeProvider = outerScopeProvider;
        this.liveLifeCycleListener = new C18567078w() { // from class: X.0Bh8
            @Override // X.C18567078w, X.InterfaceC1269100j1N
            public final void LJ(boolean z, boolean z2) throws JSONException {
                long j;
                InterfaceC299630Bi2 interfaceC299630Bi2LIZ;
                Client clientLJIILJJIL;
                InterfaceC299640Bi3 interfaceC299640Bi3LJIIJ;
                InterfaceC299630Bi2 interfaceC299630Bi2LIZ2;
                Client clientLJIILJJIL2;
                List<ILinkmicGuestLinkUser> list;
                String idString;
                IGuestLinkChannelInfo channelInfo = this.a.getChannelInfo();
                ArrayList arrayList = null;
                if (channelInfo != null && (list = channelInfo.b) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        IBaseUser iBaseUser = ((ILinkmicGuestLinkUser) obj).b;
                        if (iBaseUser != null) {
                            idString = iBaseUser.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI())) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList = arrayList2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appEnterBackground, background: ");
                sb.append(z);
                sb.append(", selfLinkerInfo: ");
                sb.append(arrayList);
                ALogger.i("GuestLinkMainPageDialogForLinker", StringBuilderCache.release(sb));
                if (arrayList == null) {
                    return;
                }
                long j2 = 0;
                if (z) {
                    InterfaceC299080Bh9 mLinkService = this.a.getMLinkService();
                    if (mLinkService != null && (interfaceC299630Bi2LIZ2 = mLinkService.LIZ()) != null && (clientLJIILJJIL2 = interfaceC299630Bi2LIZ2.LJIILJJIL()) != null) {
                        clientLJIILJJIL2.LJII(true);
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("open", false);
                    MultiTraceData$TraceBusiness multiTraceData$TraceBusiness = MultiTraceData$TraceBusiness.GuestLink;
                    MultiTraceData$TraceEvent multiTraceData$TraceEvent = MultiTraceData$TraceEvent.GuestLinkerMedia;
                    C936650aNA.LIZIZ(multiTraceData$TraceBusiness, multiTraceData$TraceEvent, "guest_link_audio_capture_change", 0, null, jSONObject, 88);
                    IGuestLinkChannelInfo channelInfo2 = this.a.getChannelInfo();
                    if (channelInfo2 != null) {
                        GuestLinkMainPageDialogForLinker guestLinkMainPageDialogForLinker = this.a;
                        if (guestLinkMainPageDialogForLinker.isVideoMode(guestLinkMainPageDialogForLinker.getSelfLinkerUserInfo(channelInfo2))) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("open", false);
                            C936650aNA.LIZIZ(multiTraceData$TraceBusiness, multiTraceData$TraceEvent, "guest_link_video_capture_change", 0, null, jSONObject2, 88);
                        }
                    }
                    j = 1;
                } else {
                    InterfaceC299080Bh9 mLinkService2 = this.a.getMLinkService();
                    if (mLinkService2 != null && (interfaceC299630Bi2LIZ = mLinkService2.LIZ()) != null && (clientLJIILJJIL = interfaceC299630Bi2LIZ.LJIILJJIL()) != null) {
                        clientLJIILJJIL.LJII(false);
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("open", true);
                    MultiTraceData$TraceBusiness multiTraceData$TraceBusiness2 = MultiTraceData$TraceBusiness.GuestLink;
                    MultiTraceData$TraceEvent multiTraceData$TraceEvent2 = MultiTraceData$TraceEvent.GuestLinkerMedia;
                    C936650aNA.LIZIZ(multiTraceData$TraceBusiness2, multiTraceData$TraceEvent2, "guest_link_audio_capture_change", 0, null, jSONObject3, 88);
                    IGuestLinkChannelInfo channelInfo3 = this.a.getChannelInfo();
                    if (channelInfo3 != null) {
                        GuestLinkMainPageDialogForLinker guestLinkMainPageDialogForLinker2 = this.a;
                        if (guestLinkMainPageDialogForLinker2.isVideoMode(guestLinkMainPageDialogForLinker2.getSelfLinkerUserInfo(channelInfo3))) {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("open", true);
                            C936650aNA.LIZIZ(multiTraceData$TraceBusiness2, multiTraceData$TraceEvent2, "guest_link_video_capture_change", 0, null, jSONObject4, 88);
                        }
                    }
                    j = 0;
                }
                InterfaceC299080Bh9 mLinkService3 = this.a.getMLinkService();
                if (mLinkService3 != null && (interfaceC299640Bi3LJIIJ = mLinkService3.LJIIJ()) != null) {
                    long jLJJJJZ = C309430Bxq.LJJJJZ();
                    IGuestLinkChannelInfo channelInfo4 = this.a.getChannelInfo();
                    if (channelInfo4 != null) {
                        j2 = channelInfo4.d;
                    }
                    interfaceC299640Bi3LJIIJ.LJJIJIIJI(jLJJJJZ, j2, j);
                }
            }
        };
    }

    public final ILinkmicGuestLinkUser getSelfLinkerUserInfo(IGuestLinkChannelInfo iGuestLinkChannelInfo) {
        String idString;
        List<ILinkmicGuestLinkUser> list = iGuestLinkChannelInfo.b;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            IBaseUser iBaseUser = ((ILinkmicGuestLinkUser) next).b;
            if (iBaseUser != null) {
                idString = iBaseUser.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI())) {
                obj = next;
                break;
            }
        }
        return (ILinkmicGuestLinkUser) obj;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseGuestLinkMainPageDialog#onSaveInstanceState: channelInfo: ");
        sb.append(getChannelInfo());
        ALogger.d("GuestLinkMainPageDialogForLinker", StringBuilderCache.release(sb));
        IGuestLinkChannelInfo channelInfo = getChannelInfo();
        if (channelInfo != null) {
            GsonUtil.LIZ.getClass();
            outState.putString("channel_info", GsonUtil.LIZIZ(channelInfo));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0BhC] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        Object objLIZ;
        int i;
        String string;
        super.onViewStateRestored(bundle);
        if (getMLinkService() == null) {
            ALogger.d("GuestLinkMainPageDialogForLinker", "BaseGuestLinkMainPageDialog#onViewStateRestored: mLinkService is null, dialog dismiss");
            dismiss();
            return;
        }
        if (bundle != null && (string = bundle.getString("channel_info")) != null) {
            GsonUtil.LIZ.getClass();
            objLIZ = GsonUtil.LIZ(string, IGuestLinkChannelInfo.class);
        } else {
            objLIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appEnterBackground: channelInfo: ");
        sb.append(objLIZ);
        ALogger.d("GuestLinkMainPageDialogForLinker", StringBuilderCache.release(sb));
        IGuestLinkChannelInfo iGuestLinkChannelInfo = (IGuestLinkChannelInfo) objLIZ;
        if (iGuestLinkChannelInfo != null) {
            ILinkmicGuestLinkUser selfLinkerUserInfo = getSelfLinkerUserInfo(iGuestLinkChannelInfo);
            if (selfLinkerUserInfo != null) {
                i = (int) selfLinkerUserInfo.g;
            } else {
                i = 2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("appEnterBackground: linkType: ");
            sb2.append(i);
            ALogger.d("GuestLinkMainPageDialogForLinker", StringBuilderCache.release(sb2));
            InterfaceC299080Bh9 mLinkService = getMLinkService();
            if (mLinkService != 0) {
                mLinkService.LJ(i, new InterfaceC299770BiG() { // from class: X.0BhC
                    @Override // X.InterfaceC299770BiG
                    public final void LLLLLLLLL(long j, OperateType operationType) {
                        Intrinsics.checkNotNullParameter(operationType, "operationType");
                        ALogger.d("GuestLinkMainPageDialogForLinker", "onPermissionCheckSuccess");
                    }

                    @Override // X.InterfaceC299770BiG
                    public final void LLLLL(long j, OperateType operationType, BaseCheckException exception) {
                        Intrinsics.checkNotNullParameter(operationType, "operationType");
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        ALogger.d("GuestLinkMainPageDialogForLinker", "onPermissionCheckFailed");
                        this.LIZ.dismiss();
                    }
                });
            }
            renderChannelInfo(iGuestLinkChannelInfo);
        }
        setChannelInfo(iGuestLinkChannelInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog
    public void renderChannelInfo(IGuestLinkChannelInfo channelInfo) throws JSONException {
        List<ILinkmicGuestLinkUser> list;
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        if (!this.hasReportPageShow && (list = channelInfo.b) != null && list.size() >= 2) {
            this.hasReportPageShow = true;
            C293090BUa.LJI(true, channelInfo);
            String channelId = String.valueOf(channelInfo.d);
            System.currentTimeMillis();
            Intrinsics.checkNotNullParameter(channelId, "channelId");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("channel_id", channelId);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.GuestLink, MultiTraceData$TraceEvent.GuestLinkerLink, "guest_link_full_channel_info", 0, null, jSONObject, 88);
        }
        setLinkerUserLayer(getLayerDescription(channelInfo, getLinkerUser1(channelInfo)), 0);
        setLinkerUserLayer(getLayerDescription(channelInfo, getLinkerUser2(channelInfo)), 1);
        super.renderChannelInfo(channelInfo);
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ALogger.i("GuestLinkMainPageDialogForLinker", "onViewCreated");
        super.onViewCreated(view, bundle);
        updatePageBackground(this.mChannelBackground);
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(this.liveLifeCycleListener);
    }

    private final void setLinkerUserLayer(ILayerControl.ILayer iLayer, int i) {
        VideoMixer.VideoMixerDescription videoMixerDescription;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLinkerUserLayer: position: ");
        sb.append(i);
        sb.append(", targetLayer: ");
        sb.append(iLayer);
        ALogger.e("GuestLinkMainPageDialogForLinker", StringBuilderCache.release(sb));
        if (i == 0) {
            videoMixerDescription = new VideoMixer.VideoMixerDescription();
            videoMixerDescription.setLeft(0.0f);
            videoMixerDescription.setTop(0.0f);
            videoMixerDescription.setRight(0.5f);
            videoMixerDescription.setBottom(1.0f);
            videoMixerDescription.setVisibility(true);
            videoMixerDescription.setMode(2);
            videoMixerDescription.setzOrder(0);
        } else {
            videoMixerDescription = new VideoMixer.VideoMixerDescription();
            videoMixerDescription.setLeft(0.5f);
            videoMixerDescription.setTop(0.0f);
            videoMixerDescription.setRight(1.0f);
            videoMixerDescription.setBottom(1.0f);
            videoMixerDescription.setVisibility(true);
            videoMixerDescription.setMode(2);
            videoMixerDescription.setzOrder(0);
        }
        if (iLayer != null) {
            iLayer.updateDescription(videoMixerDescription);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog
    public void onRemoteVideoMute(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        if (getChannelInfo() == null) {
            return;
        }
        IGuestLinkChannelInfo channelInfo = getChannelInfo();
        Intrinsics.checkNotNull(channelInfo);
        List<ILinkmicGuestLinkUser> list = channelInfo.b;
        ILinkmicGuestLinkUser iLinkmicGuestLinkUser = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((ILinkmicGuestLinkUser) next).i, interactId)) {
                    iLinkmicGuestLinkUser = next;
                    break;
                }
            }
            iLinkmicGuestLinkUser = iLinkmicGuestLinkUser;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRemoteVideoMute linker: ");
        sb.append(iLinkmicGuestLinkUser);
        sb.append(", interactId: ");
        sb.append(interactId);
        sb.append(", mute: ");
        sb.append(bool);
        ALogger.d("GuestLinkMainPageDialogForLinker", StringBuilderCache.release(sb));
        long j = 1;
        if (iLinkmicGuestLinkUser != null && iLinkmicGuestLinkUser.g == 1) {
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                j = 0;
            }
            iLinkmicGuestLinkUser.h = j;
            IGuestLinkChannelInfo channelInfo2 = getChannelInfo();
            Intrinsics.checkNotNull(channelInfo2);
            renderChannelInfo(channelInfo2);
        }
    }

    private final ILayerControl.ILayer getLayerDescription(IGuestLinkChannelInfo iGuestLinkChannelInfo, ILinkmicGuestLinkUser iLinkmicGuestLinkUser) {
        InterfaceC316240CLb interfaceC316240CLbLJIJJ;
        String str;
        ILayerControl.ILayer layer;
        Integer numValueOf;
        LiveCore liveCore;
        ILayerControl layerControl;
        LiveCore liveCore2;
        ILayerControl layerControl2;
        LiveCore liveCore3;
        ILayerControl layerControl3;
        String str2;
        LiveCore liveCore4;
        ILayerControl layerControl4;
        InterfaceC299630Bi2 interfaceC299630Bi2LIZ;
        InterfaceC299080Bh9 mLinkService = getMLinkService();
        String str3 = null;
        if (mLinkService != null && (interfaceC299630Bi2LIZ = mLinkService.LIZ()) != null) {
            interfaceC316240CLbLJIJJ = interfaceC299630Bi2LIZ.LJIJJ();
        } else {
            interfaceC316240CLbLJIJJ = null;
        }
        if (Intrinsics.areEqual(iLinkmicGuestLinkUser, getSelfLinkerUserInfo(iGuestLinkChannelInfo))) {
            if (interfaceC316240CLbLJIJJ == null || (liveCore4 = interfaceC316240CLbLJIJJ.getLiveCore()) == null || (layerControl4 = liveCore4.getLayerControl()) == null) {
                return null;
            }
            return layerControl4.getLocalOriginLayer();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLayerDescription: linkmic_id_str: ");
        if (iLinkmicGuestLinkUser != null) {
            str = iLinkmicGuestLinkUser.i;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", layer: ");
        if (interfaceC316240CLbLJIJJ != null && (liveCore3 = interfaceC316240CLbLJIJJ.getLiveCore()) != null && (layerControl3 = liveCore3.getLayerControl()) != null) {
            if (iLinkmicGuestLinkUser != null) {
                str2 = iLinkmicGuestLinkUser.i;
            } else {
                str2 = null;
            }
            layer = layerControl3.getLayer(str2);
        } else {
            layer = null;
        }
        sb.append(layer);
        sb.append(", layerControlSize: ");
        if (interfaceC316240CLbLJIJJ != null && (liveCore2 = interfaceC316240CLbLJIJJ.getLiveCore()) != null && (layerControl2 = liveCore2.getLayerControl()) != null) {
            numValueOf = Integer.valueOf(layerControl2.layerSize());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",targetLinkerUser: ");
        sb.append(iLinkmicGuestLinkUser);
        ALogger.d("GuestLinkMainPageDialogForLinker", StringBuilderCache.release(sb));
        if (interfaceC316240CLbLJIJJ == null || (liveCore = interfaceC316240CLbLJIJJ.getLiveCore()) == null || (layerControl = liveCore.getLayerControl()) == null) {
            return null;
        }
        if (iLinkmicGuestLinkUser != null) {
            str3 = iLinkmicGuestLinkUser.i;
        }
        return layerControl.getLayer(str3);
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.BaseGuestLinkMainPageDialog
    public void onTalkStateUpdated(String[] strArr, boolean[] zArr, int[] iArr) {
        Integer numValueOf;
        String str;
        String str2;
        Integer numValueOf2 = null;
        if (getChannelInfo() != null && strArr != null && iArr != null && strArr.length == iArr.length) {
            int i = 0;
            for (String str3 : strArr) {
                IGuestLinkChannelInfo channelInfo = getChannelInfo();
                Intrinsics.checkNotNull(channelInfo);
                ILinkmicGuestLinkUser linkerUser1 = getLinkerUser1(channelInfo);
                if (linkerUser1 != null) {
                    str = linkerUser1.i;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str3, str)) {
                    updateUserTalkState(linkerUser1, getLeftVolumeAnimUtils(), getLeftVolumeAnimView(), iArr[i]);
                }
                IGuestLinkChannelInfo channelInfo2 = getChannelInfo();
                Intrinsics.checkNotNull(channelInfo2);
                ILinkmicGuestLinkUser linkerUser2 = getLinkerUser2(channelInfo2);
                if (linkerUser2 != null) {
                    str2 = linkerUser2.i;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str3, str2)) {
                    updateUserTalkState(linkerUser2, getRightVolumeAnimUtils(), getRightVolumeAnimView(), iArr[i]);
                }
                i++;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTalkStateUpdated: return, channelInfo: ");
        sb.append(getChannelInfo());
        sb.append(", talkVolumes: ");
        sb.append(iArr);
        sb.append(",  linkIds.size != talkVolumes.size: ");
        if (strArr != null) {
            numValueOf = Integer.valueOf(strArr.length);
        } else {
            numValueOf = null;
        }
        if (iArr != null) {
            numValueOf2 = Integer.valueOf(iArr.length);
        }
        sb.append(!Intrinsics.areEqual(numValueOf, numValueOf2));
        sb.append(' ');
        ALogger.d("GuestLinkMainPageDialogForLinker", StringBuilderCache.release(sb));
    }

    public final void updateInitParams(InterfaceC299080Bh9 interfaceC299080Bh9, long j, long j2, long j3, IVoiceLiveTheme iVoiceLiveTheme) {
        setMLinkService(interfaceC299080Bh9);
        this.mInitChannelId = j;
        this.mInitScore = j2;
        this.mInitCallDuration = j3;
        this.mChannelBackground = iVoiceLiveTheme;
    }
}
