package com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode;

import X.C0CB7;
import X.C0CBI;
import X.C0CC0;
import X.C0CC1;
import X.C0CDJ;
import X.C1621630sBy;
import X.C311360C2h;
import X.C313870CBy;
import X.InterfaceC314030CCo;
import X.InterfaceC639450Ovs;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvVideoModeSettingDialog extends LiveDialogFragment {
    public static final C311360C2h Companion = new Object() { // from class: X.0C2h
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String cameraLiveCoreInfo;
    public boolean isAnchor;
    public InterfaceC639450Ovs liveStream;
    public ViewGroup.LayoutParams preSurfaceViewOriginLayoutParameter;
    public ViewGroup preSurfaceViewOriginParent;
    public SurfaceView previewSurfaceView;
    public boolean selfIsSinger;

    /* renamed from: com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KtvVideoModeSettingDialog_-1131124639_com_bytedance_android_live_pushstream_ILiveStream_switchVideoCapture, reason: not valid java name */
    public static void m308xcf905b4c(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(-1131124639);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    /* renamed from: com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KtvVideoModeSettingDialog_-1455063133_com_bytedance_android_live_pushstream_ILiveStream_switchVideoCapture, reason: not valid java name */
    public static void m309xb2e0094c(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(-1455063133);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    /* renamed from: com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KtvVideoModeSettingDialog_-1622625436_com_bytedance_android_live_pushstream_ILiveStream_switchVideoCapture, reason: not valid java name */
    public static void m310xa81bd370(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(-1622625436);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    public static void com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KtvVideoModeSettingDialog_1272987142_com_bytedance_android_live_pushstream_ILiveStream_startVideoCapture(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs)) {
            interfaceC639450Ovs.startVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.startVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1272987142);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200009, "com/bytedance/android/live/pushstream/ILiveStream", "startVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.startVideoCapture();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public KtvVideoModeSettingDialog() {
        setNoTitleAndCancelOutside(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        restoreSurfaceView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.selfIsSinger) {
            return;
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.liveStream;
        if (interfaceC639450Ovs != null) {
            m308xcf905b4c(interfaceC639450Ovs, 5);
        }
        InterfaceC639450Ovs interfaceC639450Ovs2 = this.liveStream;
        if (interfaceC639450Ovs2 != null) {
            interfaceC639450Ovs2.enableEffect(false);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Integer numValueOf;
        String str;
        C0CBI c0cbiRtcManger;
        LiveCore liveCore;
        LiveCore.Builder builder;
        LiveCore liveCore2;
        LiveCore.Builder builder2;
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoModeSettingDialog onStart ");
        InterfaceC639450Ovs interfaceC639450Ovs = this.liveStream;
        Integer numValueOf2 = null;
        if (interfaceC639450Ovs != null && (liveCore2 = interfaceC639450Ovs.getLiveCore()) != null && (builder2 = liveCore2.getBuilder()) != null) {
            numValueOf = Integer.valueOf(builder2.getVideoWidth());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("  ");
        InterfaceC639450Ovs interfaceC639450Ovs2 = this.liveStream;
        if (interfaceC639450Ovs2 != null && (liveCore = interfaceC639450Ovs2.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null) {
            numValueOf2 = Integer.valueOf(builder.getVideoHeight());
        }
        sb.append(numValueOf2);
        ALogger.i("ttlive_link_video", StringBuilderCache.release(sb));
        if (this.selfIsSinger) {
            return;
        }
        if (this.isAnchor && (str = this.cameraLiveCoreInfo) != null) {
            InterfaceC314030CCo.LJIIIZ.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
            if (interfaceC314030CCoLIZ != null && (c0cbiRtcManger = interfaceC314030CCoLIZ.rtcManger()) != null) {
                c0cbiRtcManger.LJJLIIIIJ(str);
            }
        }
        InterfaceC639450Ovs interfaceC639450Ovs3 = this.liveStream;
        if (interfaceC639450Ovs3 != null) {
            interfaceC639450Ovs3.enableEffect(true);
        }
        InterfaceC639450Ovs interfaceC639450Ovs4 = this.liveStream;
        if (interfaceC639450Ovs4 != null) {
            m309xb2e0094c(interfaceC639450Ovs4, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void restoreSurfaceView() {
        /*
            r5 = this;
            r0 = 2131395317(0x7f0a82f5, float:1.8411343E38)
            android.view.View r0 = r5._$_findCachedViewById(r0)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
            android.view.SurfaceView r4 = r5.previewSurfaceView
            r3 = 0
            if (r4 == 0) goto L33
            android.view.ViewGroup r2 = r5.preSurfaceViewOriginParent
            if (r2 == 0) goto L33
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L33
            android.view.ViewParent r1 = r4.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L2e
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L2e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r4)
        L2e:
            android.view.ViewGroup$LayoutParams r0 = r5.preSurfaceViewOriginLayoutParameter
            r2.addView(r4, r0)
        L33:
            boolean r0 = r5.selfIsSinger
            if (r0 == 0) goto L50
            X.0Bzo r0 = X.C311320C2d.q
            r0.getClass()
            X.0C2d r0 = X.C310650Bzo.LIZ()
            if (r0 == 0) goto L84
            X.04Zt r0 = r0.hl1()
            if (r0 == 0) goto L84
            java.lang.Object r1 = r0.getValue()
        L4c:
            com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode r0 = com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode.AUDIO
            if (r1 != r0) goto L7d
        L50:
            X.0Ovs r1 = r5.liveStream
            if (r1 == 0) goto L58
            r0 = 5
            m310xa81bd370(r1, r0)
        L58:
            X.0Ovs r0 = r5.liveStream
            r2 = 0
            if (r0 == 0) goto L60
            r0.enableEffect(r2)
        L60:
            android.view.SurfaceView r0 = r5.previewSurfaceView
            if (r0 == 0) goto L67
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
        L67:
            X.0CBy r0 = X.InterfaceC314030CCo.LJIIIZ
            r0.getClass()
            X.0CCo r0 = X.C313870CBy.LIZ()
            if (r0 == 0) goto L7d
            X.0CBI r1 = r0.rtcManger()
            if (r1 == 0) goto L7d
            java.lang.String r0 = "KtvVideoModeSettingDialog restoreSurfaceView"
            r1.LJJJLZIJ(r0, r2)
        L7d:
            r5.previewSurfaceView = r3
            r5.preSurfaceViewOriginParent = r3
            r5.preSurfaceViewOriginLayoutParameter = r3
            return
        L84:
            r1 = r3
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode.KtvVideoModeSettingDialog.restoreSurfaceView():void");
    }

    private final SurfaceView pickSurfaceView(boolean z) {
        C0CDJ linkVideoClient;
        View currentDisplay;
        LiveCore liveCore;
        if (z) {
            InterfaceC639450Ovs interfaceC639450Ovs = this.liveStream;
            if (interfaceC639450Ovs != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null) {
                currentDisplay = liveCore.getCurrentDisplay();
            } else {
                currentDisplay = null;
            }
            if (!(currentDisplay instanceof SurfaceView)) {
                return null;
            }
            return (SurfaceView) currentDisplay;
        }
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ != null) {
            linkVideoClient = c0cc1LIZ.getLinkVideoClient();
        } else {
            linkVideoClient = null;
        }
        if (!(linkVideoClient instanceof SurfaceView)) {
            return null;
        }
        return (SurfaceView) linkVideoClient;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        super.onActivityCreated(bundle);
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, C1621630sBy.LJIL() - C1621630sBy.LJJII());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r5) {
        /*
            r4 = this;
            super.onCreate(r5)
            android.os.Bundle r1 = r4.getArguments()
            r3 = 1
            if (r1 == 0) goto L86
            java.lang.String r0 = "key_is_anchor"
            boolean r0 = r1.getBoolean(r0)
            if (r0 != r3) goto L86
            r0 = 1
        L13:
            r4.isAnchor = r0
            r1 = 0
            if (r0 == 0) goto L74
            X.0CBz r0 = X.InterfaceC313930CCe.LJIIJ
            r0.getClass()
            X.0CCe r0 = X.C313880CBz.LIZ()
            if (r0 == 0) goto L84
            X.0Ovs r0 = r0.c()
        L27:
            r4.liveStream = r0
            X.0CBy r0 = X.InterfaceC314030CCo.LJIIIZ
            r0.getClass()
            X.0CCo r0 = X.C313870CBy.LIZ()
            if (r0 == 0) goto L3f
            X.0CBI r2 = r0.rtcManger()
            if (r2 == 0) goto L3f
            java.lang.String r0 = "KtvVideoModeSettingDialog onCreate"
            r2.LJJJLZIJ(r0, r3)
        L3f:
            X.0C62 r0 = X.C309360Bxj.LJFF()
            if (r0 == 0) goto L57
            X.06ep r0 = r0.LJJ()
            if (r0 == 0) goto L57
            java.lang.Object r0 = r0.getValue()
            X.0C5u r0 = (X.InterfaceC312270C5u) r0
            if (r0 == 0) goto L57
            X.0C5w r1 = r0.LJJIII()
        L57:
            boolean r0 = r4.isAnchor
            if (r0 == 0) goto L73
            boolean r0 = r1 instanceof X.C0C7I
            if (r0 == 0) goto L73
            X.0C7I r1 = (X.C0C7I) r1
            com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge r0 = r1.LJIIIIZZ
            if (r0 == 0) goto L73
            com.bytedance.android.livesdk.chatroom.model.interact.IKTVLiveCoreInfo r1 = r0.getKtvLiveCoreInfo()
            if (r1 == 0) goto L73
            java.lang.String r0 = "2"
            java.lang.String r0 = r1.getLiveCoreInfo(r0)
            r4.cameraLiveCoreInfo = r0
        L73:
            return
        L74:
            X.0CC0 r0 = X.C0CC1.LJIIJJI
            r0.getClass()
            X.0CC1 r0 = X.C0CC0.LIZ()
            if (r0 == 0) goto L84
            X.0Ovs r0 = r0.guestLiveStream()
            goto L27
        L84:
            r0 = r1
            goto L27
        L86:
            r0 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode.KtvVideoModeSettingDialog.onCreate(android.os.Bundle):void");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zme);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS43S0100000_6(this, 286));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.sia);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 798));
        }
        boolean zIsCurrentUserIsSinger = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isCurrentUserIsSinger();
        this.selfIsSinger = zIsCurrentUserIsSinger;
        if (!zIsCurrentUserIsSinger) {
            SurfaceView surfaceViewPickSurfaceView = pickSurfaceView(this.isAnchor);
            this.previewSurfaceView = surfaceViewPickSurfaceView;
            if (surfaceViewPickSurfaceView != null) {
                ViewParent parent = surfaceViewPickSurfaceView.getParent();
                if (!Intrinsics.areEqual(parent, _$_findCachedViewById(R.id.tym)) && (parent instanceof ViewGroup)) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    this.preSurfaceViewOriginParent = viewGroup;
                    this.preSurfaceViewOriginLayoutParameter = surfaceViewPickSurfaceView.getLayoutParams();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, surfaceViewPickSurfaceView);
                }
                ((ViewGroup) _$_findCachedViewById(R.id.tym)).addView(surfaceViewPickSurfaceView, new ViewGroup.LayoutParams(-1, -1));
                UtilityKotlinExtentionsKt.LJIL(surfaceViewPickSurfaceView);
                C0CB7.LJLJJL("ktv_preview_open_camera", new LinkedHashMap());
                InterfaceC639450Ovs interfaceC639450Ovs = this.liveStream;
                if (interfaceC639450Ovs != null) {
                    com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KtvVideoModeSettingDialog_1272987142_com_bytedance_android_live_pushstream_ILiveStream_startVideoCapture(interfaceC639450Ovs);
                }
            }
        }
        ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).observerCurrentIsSinger(this, false, new AConsumerS94S0100000_6(this, 351));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39ee, viewGroup, false);
    }
}
