package com.bytedance.android.live.liveinteract.linkpanel.fragment;

import X.AbstractC293610BWa;
import X.C0BTK;
import X.C0BW2;
import X.C0C07;
import X.C0C5M;
import X.C0CCE;
import X.C0Q6W;
import X.C0XNL;
import X.C1621630sBy;
import X.C269780Aaz;
import X.C274780Aj3;
import X.C290450BJw;
import X.C309360Bxj;
import X.C313420CAf;
import X.InterfaceC1702406ep;
import X.InterfaceC269810Ab2;
import X.InterfaceC309910Byc;
import Y.ACListenerS238S0200000_2;
import Y.ACListenerS43S0100000_6;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.link.InteractFrequencyConfig;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoTalkSwitchSceneFragment extends C0BW2<AbstractC293610BWa<?>> {
    public DataCenter g;
    public Map<Integer, View> f = new LinkedHashMap();
    public final CompositeDisposable h = new CompositeDisposable();
    public final C0BTK j = new C0BTK((InteractFrequencyConfig) C0Q6W.LJLJJI.getValue(null, C0Q6W.LIZ[80]));

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/VideoTalkSwitchSceneFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoTalkSwitchSceneFragment";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 178.0f;
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return C1621630sBy.LJJIII(R.string.__res_0x7f11a298);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.h.dispose();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f.clear();
    }

    public final boolean CV() {
        if (!((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isMultipleKtvEnable(this.g)) {
            return false;
        }
        if (!((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsMultipleKtvMode() && !((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsMultipleKtvModeV2()) {
            return false;
        }
        return true;
    }

    public final boolean EV() {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        boolean z;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ == null || (value = interfaceC1702406epLLIIZ.getValue()) == null || (c0c5mLJJIII = value.LJJIII()) == null) {
            return false;
        }
        int i = c0c5mLJJIII.LIZ;
        if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isMultipleKtvEnable(this.g) && (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsMultipleKtvMode() || ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsMultipleKtvModeV2())) {
            z = true;
        } else {
            z = false;
        }
        if ((i != 8 && i != 12) || z) {
            return false;
        }
        return true;
    }

    public final void FV() {
        this.c.dismiss();
        if (this.j.LIZ()) {
            Integer numLIZ = C0C07.LLJJIII.LIZ();
            C269780Aaz c269780AazCreateKtvCommand = null;
            if (numLIZ != null && numLIZ.intValue() == 12) {
                InterfaceC309910Byc.n2.getClass();
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ != null) {
                    interfaceC309910BycLIZ.LLIIZ(12, 0, null);
                }
            } else {
                InterfaceC309910Byc.n2.getClass();
                InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ2 != null) {
                    interfaceC309910BycLIZ2.LLIIZ(8, 0, null);
                }
            }
            if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isMultipleKtvEnable(this.g) && ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsMultipleKtvMode()) {
                if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvComponentV2Enable()) {
                    IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                    if (iKtvService != null) {
                        c269780AazCreateKtvCommand = iKtvService.createKtvCommand(null, Boolean.FALSE, null, null, Boolean.FALSE, null, null);
                    }
                    ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).sendKtvComponentV2Command((InterfaceC269810Ab2) c269780AazCreateKtvCommand);
                    return;
                }
                DataCenter dataCenter = this.g;
                if (dataCenter == null) {
                    return;
                }
                dataCenter.lambda$put$1("cmd_close_multiple_kt", Boolean.TRUE);
                return;
            }
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f119b0e);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zrb), new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSwitchSceneFragment.onViewCreated.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view2) {
                String simpleName;
                if (!VideoTalkSwitchSceneFragment.this.EV()) {
                    HashMap map = new HashMap();
                    map.put("live_type", "video_live");
                    C290450BJw.LIZIZ(map, ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene());
                    MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                    C274780Aj3 c274780Aj3 = new C274780Aj3();
                    c274780Aj3.LIZIZ = "live_detail";
                    c274780Aj3.LIZ = "live";
                    c274780Aj3.LJFF = "click";
                    middlewareLiveLoggerInst.sendLog("anchor_audience_connection_open", map, c274780Aj3, IRoom.class);
                    VideoTalkSwitchSceneFragment videoTalkSwitchSceneFragment = VideoTalkSwitchSceneFragment.this;
                    ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(videoTalkSwitchSceneFragment, 62);
                    videoTalkSwitchSceneFragment.getClass();
                    LiveDialog.Builder builder = new LiveDialog.Builder(videoTalkSwitchSceneFragment.getContext(), 0);
                    builder.LIZ.LIZ = 4;
                    builder.LJFF(R.string.__res_0x7f11b25a);
                    builder.LJ(2.0f);
                    builder.LIZIZ(0, R.string.__res_0x7f11b258, new ACListenerS238S0200000_2(videoTalkSwitchSceneFragment, aLambdaS833S0100000_2, 1));
                    builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.05jO
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    });
                    builder.LIZ.LJIIJ = false;
                    builder.LJII();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.fra.VideoTalkSwitchSceneFragment$onViewCreated$1", "com_bytedance_android_live_liveinteract_linkpanel_fragment_VideoTalkSwitchSceneFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (LinkPanelUtilKt.LJJIJIIJI()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zq__res_0x7f0aa7cf), new ACListenerS43S0100000_6(this, 136));
        }
        if (EV()) {
            _$_findCachedViewById(R.id.zrb).setBackgroundResource(R.drawable.__res_0x7f08728b);
            _$_findCachedViewById(R.id.zq__res_0x7f0aa7cf).setBackgroundResource(0);
        }
        if (CV()) {
            _$_findCachedViewById(R.id.zrb).setBackgroundResource(0);
            _$_findCachedViewById(R.id.zq__res_0x7f0aa7cf).setBackgroundResource(R.drawable.__res_0x7f08728b);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ac6, viewGroup, false);
    }
}
