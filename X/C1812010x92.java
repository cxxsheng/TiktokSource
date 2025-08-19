package X;

import X.C1812410x9g;
import X.C1812620xA1;
import X.C1822560xQ3;
import X.InterfaceC1811970x8y;
import X.InterfaceC1812000x91;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.ab.XrAudioOutputSwitch;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.fusion.AvCallViewDelegate$getComponentListener$1;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.rocket.android.rtc.ui.component.ComponentClickListenerHelper;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x92, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812010x92 {
    public final InterfaceC1812020x93 LIZ;
    public final List<InterfaceC1812000x91> LIZIZ;
    public final ComponentClickListenerHelper LIZJ;
    public final C1811990x90 LIZLLL;
    public C1813750xBq LJ;

    static {
        new Object() { // from class: X.0x97
        };
    }

    public final InterfaceC1812000x91 LIZIZ() {
        List<InterfaceC1812000x91> list = this.LIZIZ;
        InterfaceC1812000x91 interfaceC1812000x91 = null;
        if (list == null) {
            return null;
        }
        Iterator<InterfaceC1812000x91> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1812000x91 next = it.next();
            View viewLIZ = next.LIZ();
            if (viewLIZ != null && viewLIZ.getVisibility() == 0) {
                interfaceC1812000x91 = next;
                break;
            }
        }
        return interfaceC1812000x91;
    }

    public final void LIZJ() {
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrComponentController", "stop.", 1);
        C1811990x90 c1811990x90 = this.LIZLLL;
        if (c1811990x90 != null) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "BaseComponentStateHelper", "stop.", 1);
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(c1811990x90.LIZ);
            if (xrRoomInfoLIZJ != null) {
                xrRoomInfoLIZJ.LJJJJJ(c1811990x90.LJ);
                C1811950x8w callback = c1811990x90.LJFF;
                Intrinsics.checkNotNullParameter(callback, "callback");
                xrRoomInfoLIZJ.LJJJJ.remove(callback);
            }
            if (!XrAudioOutputSwitch.LIZ()) {
                Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
                C1812620xA1.LIZ().LJII.clear();
            }
        }
        ComponentClickListenerHelper componentClickListenerHelper = this.LIZJ;
        XrRoomInfo xrRoomInfo = componentClickListenerHelper.LIZLLL;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null) {
            xrCollectDeviceManagerLJIIIZ.LJI(componentClickListenerHelper.LJFF);
        }
        this.LJ = null;
    }

    public final void LIZLLL(InterfaceC1812000x91 component) {
        Intrinsics.checkNotNullParameter(component, "component");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchComponent. component=");
        sb.append(component.LIZLLL());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrComponentController", StringBuilderCache.release(sb), 1);
        if (!((ArrayList) this.LIZIZ).contains(component)) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrComponentController", "switchComponent. addComponent", 1);
            LIZ(component);
        }
        View viewLIZ = component.LIZ();
        if (viewLIZ != null) {
            C1822360xPj.LJI(viewLIZ);
        }
        component.LLILZIL(true);
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1812000x91 interfaceC1812000x91 = (InterfaceC1812000x91) it.next();
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switchComponent. forEach. it=");
            sb2.append(interfaceC1812000x91);
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrComponentController", StringBuilderCache.release(sb2), 1);
            if (!Intrinsics.areEqual(interfaceC1812000x91, component)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("switchComponent. forEach. it=");
                sb3.append(interfaceC1812000x91);
                sb3.append(" gone");
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrComponentController", StringBuilderCache.release(sb3), 1);
                View viewLIZ2 = interfaceC1812000x91.LIZ();
                if (viewLIZ2 != null) {
                    C1822360xPj.LJFF(viewLIZ2);
                }
                interfaceC1812000x91.LLILZIL(false);
            }
        }
    }

    public final void LIZ(InterfaceC1812000x91 component) {
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        View view6;
        View view7;
        View view8;
        View view9;
        View view10;
        View view11;
        View view12;
        View view13;
        View view14;
        View view15;
        View view16;
        View view17;
        View view18;
        View view19;
        View view20;
        View view21;
        View view22;
        View view23;
        View view24;
        View view25;
        View view26;
        View view27;
        View view28;
        Intrinsics.checkNotNullParameter(component, "component");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addComponent. component=");
        sb.append(component);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrComponentController", StringBuilderCache.release(sb), 1);
        if (!((ArrayList) this.LIZIZ).contains(component)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addComponent.. component=");
            sb2.append(component);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrComponentController", StringBuilderCache.release(sb2), 1);
            ((ArrayList) this.LIZIZ).add(component);
            final ComponentClickListenerHelper componentClickListenerHelper = this.LIZJ;
            componentClickListenerHelper.getClass();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setClickListener. component=");
            sb3.append(component);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentClickListenerHelper", StringBuilderCache.release(sb3), 1);
            C1812030x94 c1812030x94LIZIZ = component.LIZIZ();
            InterfaceC1811970x8y interfaceC1811970x8y = c1812030x94LIZIZ.LIZ.LJIIJJI;
            if (interfaceC1811970x8y != null && (view28 = interfaceC1811970x8y.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view28, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "onAcceptClick. ", 1);
                        componentClickListenerHelper2.LIZJ.LJIJJLI(it);
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y2 = c1812030x94LIZIZ.LIZ.LJIIL;
            if (interfaceC1811970x8y2 != null && (view27 = interfaceC1811970x8y2.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view27, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "onCancelClick. ", 1);
                        componentClickListenerHelper2.LIZJ.LIZIZ(it);
                        return Unit.INSTANCE;
                    }
                }));
            }
            c1812030x94LIZIZ.LIZ();
            InterfaceC1811970x8y interfaceC1811970x8y3 = c1812030x94LIZIZ.LIZ.LJJI;
            if (interfaceC1811970x8y3 != null && (view26 = interfaceC1811970x8y3.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view26, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$4
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "onLeaveInteractClick. ", 1);
                        componentClickListenerHelper2.LIZJ.LJJII(it);
                        return Unit.INSTANCE;
                    }
                }));
            }
            C1811930x8u c1811930x8uLIZJ = component.LIZJ();
            InterfaceC1811970x8y interfaceC1811970x8y4 = c1811930x8uLIZJ.LIZ.LIZJ;
            if (interfaceC1811970x8y4 != null && (view25 = interfaceC1811970x8y4.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view25, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$5
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", "onCameraClick. ", 1);
                        C1812410x9g.LIZ.getClass();
                        if (C1812410x9g.LIZIZ(it)) {
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", "onCameraClick. Forbid", 1);
                            componentClickListenerHelper2.LJI.onClick(it);
                        } else {
                            componentClickListenerHelper2.LIZJ.LJJI(it);
                        }
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y5 = c1811930x8uLIZJ.LIZ.LIZLLL;
            if (interfaceC1811970x8y5 != null && (view24 = interfaceC1811970x8y5.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view24, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$6
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "onMicrophoneClick.", 1);
                        componentClickListenerHelper2.LIZJ.LJFF(it);
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y6 = c1811930x8uLIZJ.LIZ.LJ;
            if (interfaceC1811970x8y6 != null && (view23 = interfaceC1811970x8y6.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view23, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$7
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "onEasyMicrophoneClick.", 1);
                        componentClickListenerHelper2.LIZJ.LJIJJ(it);
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y7 = c1811930x8uLIZJ.LIZ.LJFF;
            if (interfaceC1811970x8y7 != null && (view22 = interfaceC1811970x8y7.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view22, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$8
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) throws Resources.NotFoundException {
                        boolean z;
                        XrRoomInfo xrRoomInfo;
                        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
                        boolean z2;
                        boolean z3;
                        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "onSpeakerClick. ", 1);
                        XrRoomInfo xrRoomInfo2 = componentClickListenerHelper2.LIZLLL;
                        if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo2.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ2.LJFF()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean z4 = true;
                        for (InterfaceC1812000x91 interfaceC1812000x91 : componentClickListenerHelper2.LIZ.invoke()) {
                            boolean z5 = !z;
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("changeSpeakerUII. isSpeakerEnable=");
                            sb4.append(z5);
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", StringBuilderCache.release(sb4), 1);
                            InterfaceC1811970x8y interfaceC1811970x8y8 = interfaceC1812000x91.LIZJ().LIZ.LJFF;
                            if (interfaceC1811970x8y8 == null) {
                                z2 = false;
                            } else {
                                Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
                                if (C1812620xA1.LIZ().LIZLLL()) {
                                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", "changeSpeakerUII. isHeadsSetOn=true", 1);
                                    interfaceC1811970x8y8.getView().setAlpha(0.5f);
                                    interfaceC1811970x8y8.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087528));
                                    interfaceC1811970x8y8.LIZIZ(Integer.valueOf(R.string.__res_0x7f11ba3b), null);
                                    z2 = false;
                                } else {
                                    interfaceC1811970x8y8.getView().setAlpha(1.0f);
                                    if (z5) {
                                        interfaceC1811970x8y8.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087529));
                                        interfaceC1811970x8y8.LIZIZ(Integer.valueOf(R.string.__res_0x7f11bb5c), null);
                                    } else {
                                        interfaceC1811970x8y8.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087528));
                                        interfaceC1811970x8y8.LIZIZ(Integer.valueOf(R.string.__res_0x7f11ba3b), null);
                                    }
                                    z2 = true;
                                }
                                C1812410x9g c1812410x9g = C1812410x9g.LIZ;
                                View view30 = interfaceC1811970x8y8.getView();
                                boolean zIsEnabled = interfaceC1811970x8y8.getView().isEnabled();
                                Context context = componentClickListenerHelper2.LJ;
                                if (context == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context = null;
                                }
                                String string = context.getResources().getString(R.string.__res_0x7f11bb5c);
                                if (z5 && !C1812620xA1.LIZ().LIZLLL()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                C1812410x9g.LJFF(c1812410x9g, 3, view30, zIsEnabled, string, componentClickListenerHelper2.LIZIZ, z3, 64);
                            }
                            z4 &= z2;
                        }
                        componentClickListenerHelper2.LIZJ.LJII(it);
                        if (z4 && (xrRoomInfo = componentClickListenerHelper2.LIZLLL) != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null) {
                            xrCollectDeviceManagerLJIIIZ.LJIIIIZZ("", !z);
                        }
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y8 = c1811930x8uLIZJ.LIZ.LJI;
            if (interfaceC1811970x8y8 != null && (view21 = interfaceC1811970x8y8.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view21, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$9
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        componentClickListenerHelper.LIZJ.LJJIFFI(it);
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y9 = c1811930x8uLIZJ.LIZ.LJII;
            if (interfaceC1811970x8y9 != null && (view20 = interfaceC1811970x8y9.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view20, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$10
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", "onReverseClick.", 1);
                        C1812410x9g.LIZ.getClass();
                        if (C1812410x9g.LIZIZ(it)) {
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", "onReverseClick. isForbid", 1);
                            componentClickListenerHelper2.LJI.onClick(it);
                        } else {
                            componentClickListenerHelper2.LIZJ.LJIIJJI(it);
                        }
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y10 = c1811930x8uLIZJ.LIZ.LJIIIIZZ;
            if (interfaceC1811970x8y10 != null && (view19 = interfaceC1811970x8y10.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view19, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$11
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", "onInviteClick.", 1);
                        C1812410x9g.LIZ.getClass();
                        if (C1812410x9g.LIZIZ(it)) {
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", "onInviteClick. isForbid", 1);
                            componentClickListenerHelper2.LJI.onClick(it);
                        } else {
                            componentClickListenerHelper2.LIZJ.LJIIIZ(it);
                        }
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y11 = c1811930x8uLIZJ.LIZ.LJIIIZ;
            if (interfaceC1811970x8y11 != null && (view18 = interfaceC1811970x8y11.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view18, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$12
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", "onInviteClick.", 1);
                        C1812410x9g.LIZ.getClass();
                        if (C1812410x9g.LIZIZ(it)) {
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", "onInviteClick. isForbid", 1);
                            componentClickListenerHelper2.LJI.onClick(it);
                        } else {
                            componentClickListenerHelper2.LIZJ.LJJIII(it);
                        }
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y12 = c1811930x8uLIZJ.LIZ.LJIILL;
            if (interfaceC1811970x8y12 != null && (view17 = interfaceC1811970x8y12.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view17, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$13
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "onFeedShareClick. isForbid", 1);
                        componentClickListenerHelper2.LIZJ.LJJIIJ(it);
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y13 = c1811930x8uLIZJ.LIZ.LJIILLIIL;
            if (interfaceC1811970x8y13 != null && (view16 = interfaceC1811970x8y13.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view16, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$14
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "onGameIconClick", 1);
                        componentClickListenerHelper2.LIZJ.LJ(it);
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y14 = c1811930x8uLIZJ.LIZ.LJIIZILJ;
            if (interfaceC1811970x8y14 != null && (view15 = interfaceC1811970x8y14.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view15, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$15
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "onKeyboardEntranceClick", 1);
                        componentClickListenerHelper2.LIZJ.LJIJI(it);
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y15 = c1811930x8uLIZJ.LIZ.LJIJ;
            if (interfaceC1811970x8y15 != null && (view14 = interfaceC1811970x8y15.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view14, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$16
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "onDialEntryClick. ", 1);
                        componentClickListenerHelper2.LIZJ.LJIILLIIL(it);
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y16 = c1811930x8uLIZJ.LIZ.LJIILIIL;
            if (interfaceC1811970x8y16 != null && (view13 = interfaceC1811970x8y16.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view13, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$setClickListener$17
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view29) {
                        View it = view29;
                        Intrinsics.checkNotNullParameter(it, "it");
                        ComponentClickListenerHelper componentClickListenerHelper2 = componentClickListenerHelper;
                        componentClickListenerHelper2.getClass();
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", "onEffectClick.", 1);
                        C1812410x9g.LIZ.getClass();
                        if (C1812410x9g.LIZIZ(it)) {
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentClickListenerHelper", "onEffectClick. isForbid", 1);
                            componentClickListenerHelper2.LJI.onClick(it);
                        } else {
                            componentClickListenerHelper2.LIZJ.LJI(it);
                        }
                        return Unit.INSTANCE;
                    }
                }));
            }
            InterfaceC1811970x8y interfaceC1811970x8y17 = c1811930x8uLIZJ.LIZ.LJIILJJIL;
            if (interfaceC1811970x8y17 != null && (view12 = interfaceC1811970x8y17.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view12, C1812040x95.LIZ(new ALambdaS509S0200000_36(c1811930x8uLIZJ, componentClickListenerHelper, 9)));
            }
            c1811930x8uLIZJ.LIZ();
            InterfaceC1811970x8y interfaceC1811970x8y18 = c1811930x8uLIZJ.LIZ.LJIJI;
            if (interfaceC1811970x8y18 != null && (view11 = interfaceC1811970x8y18.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view11, C1812040x95.LIZ(new ALambdaS920S0100000_36(componentClickListenerHelper, 75)));
            }
            InterfaceC1811970x8y interfaceC1811970x8y19 = c1811930x8uLIZJ.LIZ.LJIJJ;
            if (interfaceC1811970x8y19 != null && (view10 = interfaceC1811970x8y19.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view10, C1812040x95.LIZ(new ALambdaS920S0100000_36(componentClickListenerHelper, 76)));
            }
            InterfaceC1811970x8y interfaceC1811970x8y20 = c1811930x8uLIZJ.LIZ.LJIJJLI;
            if (interfaceC1811970x8y20 != null && (view9 = interfaceC1811970x8y20.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view9, C1812040x95.LIZ(new ALambdaS920S0100000_36(componentClickListenerHelper, 77)));
            }
            InterfaceC1811970x8y interfaceC1811970x8y21 = c1811930x8uLIZJ.LIZ.LJIIJ;
            if (interfaceC1811970x8y21 != null && (view8 = interfaceC1811970x8y21.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, C1812040x95.LIZ(new ALambdaS920S0100000_36(componentClickListenerHelper, 78)));
            }
            InterfaceC1811970x8y interfaceC1811970x8y22 = c1811930x8uLIZJ.LIZ.LJIL;
            if (interfaceC1811970x8y22 != null && (view7 = interfaceC1811970x8y22.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, C1812040x95.LIZ(new ALambdaS920S0100000_36(componentClickListenerHelper, 79)));
            }
            InterfaceC1811970x8y interfaceC1811970x8y23 = c1811930x8uLIZJ.LIZ.LJJII;
            if (interfaceC1811970x8y23 != null && (view6 = interfaceC1811970x8y23.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, C1812040x95.LIZ(new ALambdaS920S0100000_36(componentClickListenerHelper, 80)));
            }
            InterfaceC1811970x8y interfaceC1811970x8y24 = c1811930x8uLIZJ.LIZ.LJJ;
            if (interfaceC1811970x8y24 != null && (view5 = interfaceC1811970x8y24.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, C1812040x95.LIZ(new ALambdaS920S0100000_36(componentClickListenerHelper, 81)));
            }
            InterfaceC1811970x8y interfaceC1811970x8y25 = c1811930x8uLIZJ.LIZ.LJJIII;
            if (interfaceC1811970x8y25 != null && (view4 = interfaceC1811970x8y25.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, C1812040x95.LIZ(new ALambdaS920S0100000_36(componentClickListenerHelper, 82)));
            }
            InterfaceC1811970x8y interfaceC1811970x8y26 = c1811930x8uLIZJ.LIZ.LJJIFFI;
            if (interfaceC1811970x8y26 != null && (view3 = interfaceC1811970x8y26.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, C1812040x95.LIZ(new ALambdaS920S0100000_36(componentClickListenerHelper, 83)));
            }
            InterfaceC1811970x8y interfaceC1811970x8y27 = c1811930x8uLIZJ.LIZ.LJJIIJ;
            if (interfaceC1811970x8y27 != null && (view2 = interfaceC1811970x8y27.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(componentClickListenerHelper, 130));
            }
            InterfaceC1811970x8y interfaceC1811970x8y28 = c1811930x8uLIZJ.LIZ.LJJIIJZLJL;
            if (interfaceC1811970x8y28 != null && (view = interfaceC1811970x8y28.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(componentClickListenerHelper, 131));
            }
            C1813750xBq c1813750xBq = this.LJ;
            if (c1813750xBq != null) {
                c1813750xBq.LIZIZ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.rocket.android.rtc.ui.component.XrComponentController$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.rocket.android.rtc.ui.component.XrComponentController$2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.rocket.android.rtc.ui.component.XrComponentController$3] */
    public C1812010x92(String callId, XrAvCallActivity lifecycleOwner, AvCallViewDelegate$getComponentListener$1 componentListener, XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(componentListener, "componentListener");
        this.LIZ = componentListener;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ComponentClickListenerHelper(new Function0<List<? extends InterfaceC1812000x91>>() { // from class: com.rocket.android.rtc.ui.component.XrComponentController$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends InterfaceC1812000x91> invoke() {
                return this.this$0.LIZIZ;
            }
        }, callId, componentListener);
        this.LIZLLL = new C1811990x90(callId, new Function0<List<? extends InterfaceC1812000x91>>() { // from class: com.rocket.android.rtc.ui.component.XrComponentController$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends InterfaceC1812000x91> invoke() {
                return this.this$0.LIZIZ;
            }
        });
        this.LJ = new C1813750xBq(new Function0<List<? extends InterfaceC1812000x91>>() { // from class: com.rocket.android.rtc.ui.component.XrComponentController$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends InterfaceC1812000x91> invoke() {
                return this.this$0.LIZIZ;
            }
        }, callId, lifecycleOwner);
    }
}
