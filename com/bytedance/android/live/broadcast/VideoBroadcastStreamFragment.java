package com.bytedance.android.live.broadcast;

import X.C04YA;
import X.C0PH9;
import X.C0QJO;
import X.C0QJP;
import X.C0QJT;
import X.C0QJW;
import X.C0QK0;
import X.C0QK2;
import X.C0QK6;
import X.C0QK8;
import X.C0QKJ;
import X.C1453090no8;
import X.C1487450ohY;
import X.C633310Oly;
import X.C672110QHu;
import X.C672130QHw;
import X.C672690QKa;
import X.InterfaceC1439640nSR;
import X.InterfaceC1439650nSS;
import X.InterfaceC1450020njB;
import X.InterfaceC1450140njN;
import X.InterfaceC1450170njQ;
import X.InterfaceC1452270nmo;
import X.InterfaceC316240CLb;
import X.InterfaceC638270Oty;
import X.InterfaceC639050OvE;
import X.InterfaceC639450Ovs;
import X.InterfaceC672440QJb;
import X.InterfaceC672660QJx;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.broadcast.live.streampage.BroadcastEffectProxyManager;
import com.bytedance.android.live.broadcast.live.streampage.BroadcastRoomMediaCorePath;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.interact.LiveVideoClientFactory$CC;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class VideoBroadcastStreamFragment extends C04YA implements InterfaceC1450170njQ, InterfaceC1450140njN {
    public static final /* synthetic */ int l = 0;
    public C0QK2 d;
    public LiveMode e;
    public StreamUrlExtra f;
    public String g;
    public InterfaceC1439650nSS k;
    public final Map<Integer, View> c = new LinkedHashMap();
    public final CompositeDisposable h = new CompositeDisposable();
    public final C0QK6 j = new C0QK6(this);

    @Override // X.InterfaceC1450140njN
    public final void LLIILII() {
    }

    @Override // X.InterfaceC1450170njQ
    public final void P1(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
    }

    @Override // X.InterfaceC1450140njN
    public final void R7() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/VideoBroadcastStreamFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoBroadcastStreamFragment";
    }

    @Override // X.InterfaceC1450680nkF
    public final void p2() {
    }

    @Override // X.InterfaceC1450170njQ
    public final InterfaceC1450140njN rL() {
        return this;
    }

    @Override // X.InterfaceC1450680nkF
    public final void vx() {
    }

    @Override // X.InterfaceC1450170njQ
    public final DataCenter getDataCenter() {
        return this.j.LJFF();
    }

    @Override // X.InterfaceC1450140njN
    public final InterfaceC316240CLb B3() {
        final BroadcastRoomMediaCorePath broadcastRoomMediaCorePath = this.j.j;
        broadcastRoomMediaCorePath.getClass();
        return new InterfaceC316240CLb() { // from class: X.0Otk
            @Override // X.InterfaceC316240CLb
            public final /* synthetic */ void release() {
                LiveVideoClientFactory$CC.$default$release(this);
            }

            @Override // X.InterfaceC316240CLb
            public final InterfaceC639450Ovs getLiveStream() {
                InterfaceC639050OvE interfaceC639050OvE = broadcastRoomMediaCorePath.j;
                if (interfaceC639050OvE != null) {
                    return interfaceC639050OvE.getLiveStream();
                }
                return null;
            }

            @Override // X.InterfaceC316240CLb
            public final LiveCore getLiveCore() {
                InterfaceC639450Ovs liveStream;
                InterfaceC639050OvE interfaceC639050OvE = broadcastRoomMediaCorePath.j;
                if (interfaceC639050OvE == null || (liveStream = interfaceC639050OvE.getLiveStream()) == null) {
                    return null;
                }
                return liveStream.getLiveCore();
            }

            @Override // X.InterfaceC316240CLb
            public final Client LJLJJL(C641020OyP c641020OyP) {
                InterfaceC639450Ovs liveStream;
                InterfaceC639050OvE interfaceC639050OvE = broadcastRoomMediaCorePath.j;
                if (interfaceC639050OvE == null || (liveStream = interfaceC639050OvE.getLiveStream()) == null) {
                    return null;
                }
                return liveStream.LJLJJL(c641020OyP);
            }

            @Override // X.InterfaceC316240CLb
            public final void LJZL(boolean z, String str) {
                InterfaceC639450Ovs liveStream;
                InterfaceC639050OvE interfaceC639050OvE = broadcastRoomMediaCorePath.j;
                if (interfaceC639050OvE != null && (liveStream = interfaceC639050OvE.getLiveStream()) != null) {
                    if (!HeliosOptimize.shouldSkip(9200014, liveStream)) {
                        Object[] objArr = {Boolean.valueOf(z), str};
                        if (!HeliosOptimize.shouldSkip(9200014, liveStream, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                            extraInfo.setHashTokenValue(-633593663);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", liveStream, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                    }
                    liveStream.LJZL(z, str);
                }
            }
        };
    }

    @Override // X.InterfaceC1450170njQ
    public final InterfaceC639450Ovs getLiveStream() {
        InterfaceC639050OvE interfaceC639050OvE = this.j.j.j;
        if (interfaceC639050OvE != null) {
            return interfaceC639050OvE.getLiveStream();
        }
        return null;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.j.onPause();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.j.onResume();
    }

    @Override // X.InterfaceC1450140njN
    public final EffectLiveBroadcastActivityProxy D9() {
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxyLIZJ;
        BroadcastEffectProxyManager broadcastEffectProxyManager = this.j.j.c;
        if (broadcastEffectProxyManager != null) {
            effectLiveBroadcastActivityProxyLIZJ = broadcastEffectProxyManager.LIZJ();
        } else {
            effectLiveBroadcastActivityProxyLIZJ = null;
        }
        Intrinsics.checkNotNull(effectLiveBroadcastActivityProxyLIZJ);
        return effectLiveBroadcastActivityProxyLIZJ;
    }

    @Override // X.InterfaceC1450140njN
    public final Map<String, View> zA() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        HashMap map = new HashMap();
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ult)) != null) {
            map.put("PREVIEW_SURFACE_VIEW", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return map;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.j.onDestroy();
        this.h.clear();
        C1487450ohY.LJ(0L, "BroadcastStreamFragment");
        C672690QKa.LIZIZ();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.overridePendingTransition(0, 0);
        }
    }

    public final void uV() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        View view = getView();
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
    }

    @Override // X.InterfaceC1450140njN
    public final List<View> xC() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ArrayList arrayList = new ArrayList();
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uiy)) != null) {
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ulv)) != null) {
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ulu)) != null) {
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return arrayList;
    }

    @Override // X.InterfaceC1453980npZ
    public final void yc(InterfaceC1439650nSS interfaceC1439650nSS) {
        this.k = interfaceC1439650nSS;
    }

    @Override // X.InterfaceC1450680nkF
    public final void J2(C672130QHw event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1450680nkF
    public final void T2(C672110QHu event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1450680nkF
    public final void onPkStateChanged(LinkCrossRoomEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.j.LIZ(context);
    }

    @Override // X.InterfaceC1453980npZ
    public final void t4(InterfaceC1439640nSR interfaceC1439640nSR) {
        InterfaceC672440QJb interfaceC672440QJb = (InterfaceC672440QJb) this.j.getAbility(InterfaceC672440QJb.class);
        if (interfaceC672440QJb != null) {
            interfaceC672440QJb.t4(interfaceC1439640nSR);
        }
    }

    @Override // X.InterfaceC1450140njN
    public final void wC(final Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        ALogger.i("NewStreamFragmentTag", "VideoBroadcastStreamFragment onRoomBind");
        this.j.LJJLIIIJJIZ(new C0PH9(room) { // from class: X.0QKD
            public final Room LIZ;

            @Override // X.C0PH9
            public final Room LIZ() {
                return this.LIZ;
            }

            @Override // X.C0PH9
            public final long getRoomId() {
                return this.LIZ.getId();
            }

            {
                Intrinsics.checkNotNullParameter(room, "room");
                this.LIZ = room;
            }
        });
        this.j.j.c.d = new C0QJW() { // from class: X.0QJz
            @Override // X.C0QJW
            public final void LIZ() {
                long roomId;
                C04YG c04yg = RoomContext.R9;
                DataCenter dataCenterLJFF = this.LIZ.j.LJFF();
                Room room2 = room;
                if (room2 != null) {
                    roomId = room2.getRoomId();
                } else {
                    roomId = 0;
                }
                c04yg.getClass();
                RoomContext roomContextLIZ = C04YG.LIZ(roomId, dataCenterLJFF);
                if (roomContextLIZ != null) {
                    roomContextLIZ.Wn1().setValue(null);
                }
            }

            @Override // X.C0QJW
            public final void LIZJ() {
                long roomId;
                C04YG c04yg = RoomContext.R9;
                DataCenter dataCenterLJFF = this.LIZ.j.LJFF();
                Room room2 = room;
                if (room2 != null) {
                    roomId = room2.getRoomId();
                } else {
                    roomId = 0;
                }
                c04yg.getClass();
                RoomContext roomContextLIZ = C04YG.LIZ(roomId, dataCenterLJFF);
                if (roomContextLIZ != null) {
                    ((InterfaceC1162304Zu) roomContextLIZ.h7.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[236])).setValue(Boolean.TRUE);
                }
            }

            @Override // X.C0QJW
            public final void LIZIZ(Sticker sticker) {
                long roomId;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                C04YG c04yg = RoomContext.R9;
                DataCenter dataCenterLJFF = this.LIZ.j.LJFF();
                Room room2 = room;
                if (room2 != null) {
                    roomId = room2.getRoomId();
                } else {
                    roomId = 0;
                }
                c04yg.getClass();
                RoomContext roomContextLIZ = C04YG.LIZ(roomId, dataCenterLJFF);
                if (roomContextLIZ != null) {
                    roomContextLIZ.Wn1().setValue(sticker);
                }
            }

            @Override // X.C0QJW
            public final void showFilterName(String str, boolean z) {
                InterfaceC1439650nSS interfaceC1439650nSS = this.LIZ.k;
                if (interfaceC1439650nSS != null) {
                    interfaceC1439650nSS.showFilterName(str, z);
                }
            }
        };
        ALogger.i("NewStreamFragmentTag", "VideoBroadcastStreamFragment onRoomBind end");
    }

    @Override // X.InterfaceC1450140njN
    public final void sp(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e87)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(i);
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e8__res_0x7f0a25f3)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(i);
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.e86)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i);
        }
        View view4 = getView();
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.e89)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [X.0QK1] */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        InterfaceC1452270nmo interfaceC1452270nmoLIZIZ;
        super.onCreate(bundle);
        C1487450ohY.LJII("BroadcastStreamFragment");
        ALogger.i("NewStreamFragmentTag", "VideoBroadcastStreamFragment onCreate");
        C0QK6 c0qk6 = this.j;
        Bundle bundle2 = new Bundle();
        int iHashCode = 0;
        if (NewShellFragmentConfig.LIZ()) {
            bundle2.putAll(getArguments());
            Bundle arguments = getArguments();
            if (arguments != null && arguments.getBoolean("is_from_sub_shell_for_multi_camera", false)) {
                C0QK6 c0qk62 = this.j;
                final C0QK2 c0qk2 = this.d;
                if (c0qk2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
                    c0qk2 = null;
                }
                ?? r11 = new InterfaceC672660QJx(c0qk2) { // from class: X.0QK1
                    public final C0QK2 a;

                    @Override // X.InterfaceC672660QJx
                    public final LiveMode getLiveMode() {
                        return null;
                    }

                    @Override // X.InterfaceC672660QJx
                    public final void onSurfaceRenderReady() {
                        C0QK2 c0qk22 = this.a;
                        if (c0qk22 != null) {
                            c0qk22.onSurfaceRenderReady();
                        }
                    }

                    @Override // X.InterfaceC672660QJx
                    public final boolean LJJJIL() {
                        C0QK2 c0qk22 = this.a;
                        if (c0qk22 != null) {
                            return c0qk22.LJJJIL();
                        }
                        return false;
                    }

                    @Override // X.InterfaceC672660QJx
                    public final boolean LLJILJIL() {
                        C0QK2 c0qk22 = this.a;
                        if (c0qk22 != null) {
                            return c0qk22.LLJILJIL();
                        }
                        return false;
                    }

                    @Override // X.InterfaceC672660QJx
                    public final boolean LLJILLL() {
                        C0QK2 c0qk22 = this.a;
                        if (c0qk22 != null) {
                            return c0qk22.LLJILLL();
                        }
                        return false;
                    }

                    @Override // X.InterfaceC672660QJx
                    public final boolean LLJJ() {
                        C0QK2 c0qk22 = this.a;
                        if (c0qk22 != null) {
                            return c0qk22.LLJJ();
                        }
                        return false;
                    }

                    {
                        this.a = c0qk2;
                    }

                    @Override // X.InterfaceC672660QJx
                    public final void LJJIIZI(int i) {
                        C0QK2 c0qk22 = this.a;
                        if (c0qk22 != null) {
                            c0qk22.LJJIIZI(i);
                        }
                    }

                    @Override // X.InterfaceC672660QJx
                    public final void LJJJJIZL(int i) {
                        C0QK2 c0qk22 = this.a;
                        if (c0qk22 != null) {
                            c0qk22.LJJJJIZL(i);
                        }
                    }

                    @Override // X.InterfaceC672660QJx
                    public final void onLiveStreamPushKbps(float f) {
                        C0QK2 c0qk22 = this.a;
                        if (c0qk22 != null) {
                            c0qk22.onLiveStreamPushKbps(f);
                        }
                    }

                    @Override // X.InterfaceC672660QJx
                    public final void switchRecordEnable(boolean z2) {
                        C0QK2 c0qk22 = this.a;
                        if (c0qk22 != null) {
                            c0qk22.switchRecordEnable(z2);
                        }
                    }

                    @Override // X.InterfaceC672660QJx
                    public final void Cu(InterfaceC639050OvE controller) {
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        C0QK2 c0qk22 = this.a;
                        if (c0qk22 != null) {
                            c0qk22.notifyStreamReady();
                        }
                    }
                };
                c0qk62.getClass();
                c0qk62.h = r11;
            }
        } else {
            C0QK2 c0qk22 = this.d;
            if (c0qk22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
                c0qk22 = null;
            }
            bundle2.putBoolean("is_all_in_one", c0qk22.Vt());
            C0QK2 c0qk23 = this.d;
            if (c0qk23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
                c0qk23 = null;
            }
            bundle2.putBoolean("is_all_in_one_in_preview", c0qk23.LLJILLL());
            C0QK2 c0qk24 = this.d;
            if (c0qk24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
                c0qk24 = null;
            }
            bundle2.putBoolean("need_restart_live_stream", c0qk24.LLJJ());
        }
        StreamUrlExtra streamUrlExtra = this.f;
        if (streamUrlExtra == null) {
            Intrinsics.throwUninitializedPropertyAccessException("streamUrlExtra");
            streamUrlExtra = null;
        }
        if (streamUrlExtra.getRatio() != null) {
            int[] iArr = new int[2];
            StreamUrlExtra streamUrlExtra2 = this.f;
            if (streamUrlExtra2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("streamUrlExtra");
                streamUrlExtra2 = null;
            }
            iArr[0] = streamUrlExtra2.getRatio().getFirst().intValue();
            StreamUrlExtra streamUrlExtra3 = this.f;
            if (streamUrlExtra3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("streamUrlExtra");
                streamUrlExtra3 = null;
            }
            iArr[1] = streamUrlExtra3.getRatio().getSecond().intValue();
            bundle2.putIntArray("landscape_ratio", iArr);
        }
        String str = this.g;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        bundle2.putString("sdk_params", str);
        LiveMode liveMode = this.e;
        if (liveMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveMode");
            liveMode = null;
        }
        bundle2.putString("live_mode", liveMode.getSceneName());
        c0qk6.d.LIZ = Boolean.valueOf(bundle2.getBoolean("is_all_in_one", false));
        c0qk6.d.LIZIZ = Boolean.valueOf(bundle2.getBoolean("is_all_in_one_in_preview", false));
        c0qk6.d.LIZJ = Boolean.valueOf(bundle2.getBoolean("extra_direct_enter_activity", false));
        c0qk6.d.LJII = Boolean.valueOf(bundle2.getBoolean("need_restart_live_stream", false));
        int[] intArray = bundle2.getIntArray("landscape_ratio");
        if (intArray != null && intArray.length == 2) {
            c0qk6.d.LJFF = TuplesKt.to(Integer.valueOf(intArray[0]), Integer.valueOf(intArray[1]));
        }
        C0QJO c0qjo = c0qk6.d;
        String string = bundle2.getString("sdk_params", "");
        if (string == null) {
            string = "";
        }
        c0qjo.LIZLLL = string;
        C0QJO c0qjo2 = c0qk6.d;
        String string2 = bundle2.getString("live_mode", "");
        if (string2 != null) {
            str2 = string2;
        }
        LiveMode liveModeCreateBySchemeLiveScene = LiveMode.createBySchemeLiveScene(str2);
        if (liveModeCreateBySchemeLiveScene == null) {
            liveModeCreateBySchemeLiveScene = LiveMode.VIDEO;
        }
        c0qjo2.getClass();
        Intrinsics.checkNotNullParameter(liveModeCreateBySchemeLiveScene, "<set-?>");
        c0qjo2.LJ = liveModeCreateBySchemeLiveScene;
        if (NewShellFragmentConfig.LIZ()) {
            if (bundle2.getBoolean("is_from_sub_shell_for_multi_camera", false)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                c0qk6.g = DataCenter.create(ViewModelProviders.of(c0qk6.a), c0qk6.a);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SubShellFragment datacenter = ");
                DataCenter dataCenter = c0qk6.g;
                if (dataCenter != null) {
                    iHashCode = dataCenter.hashCode();
                }
                sb.append(iHashCode);
                ALogger.i("BroadcastScopeTag", StringBuilderCache.release(sb));
            } else {
                c0qk6.d.LJI = bundle2.getLong("extra_live_start_session_code", 0L);
                ScopeManager scopeManager = ScopeManager.LIZ;
                BroadcastOnlyGlobalScope.Companion companion = BroadcastOnlyGlobalScope.Companion;
                scopeManager.getClass();
                InterfaceC1450020njB interfaceC1450020njB = (InterfaceC1450020njB) ScopeManager.LJFF(companion, InterfaceC1450020njB.class);
                if (interfaceC1450020njB != null && (interfaceC1452270nmoLIZIZ = interfaceC1450020njB.LIZIZ(c0qk6.d.LJI)) != null) {
                    C1453090no8 c1453090no8 = new C1453090no8(interfaceC1452270nmoLIZIZ.LIZ(), c0qk6);
                    C0QK8 fragmentSceneDelegate = c0qk6.c;
                    Intrinsics.checkNotNullParameter(fragmentSceneDelegate, "fragmentSceneDelegate");
                    fragmentSceneDelegate.LIZIZ(c1453090no8);
                    c0qk6.g = c1453090no8.c.getInLiveInstance().getDataCenter();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("video-stream-sessionCode = ");
                    sb2.append(c0qk6.d.LJI);
                    sb2.append(" datacenter = ");
                    DataCenter dataCenter2 = c0qk6.g;
                    if (dataCenter2 != null) {
                        iHashCode = dataCenter2.hashCode();
                    }
                    sb2.append(iHashCode);
                    ALogger.i("BroadcastScopeTag", StringBuilderCache.release(sb2));
                    c0qk6.f = c1453090no8;
                } else {
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
            }
        }
        this.j.l = new ALambdaS846S0100000_15(this, 11);
        this.j.onCreate();
        this.j.e.LIZ(C0QJT.class, new C0QJT() { // from class: X.0QJy
            @Override // X.InterfaceC1445020nb7
            public final /* synthetic */ void qh1() {
            }

            @Override // X.C0QJT
            public final boolean LLJILJIL() {
                C0QK2 c0qk25 = null;
                InterfaceC638270Oty interfaceC638270OtyLJ = null;
                if (NewShellFragmentConfig.LIZ()) {
                    C0QK6 c0qk63 = this.a.j;
                    if (c0qk63 != null) {
                        interfaceC638270OtyLJ = c0qk63.LJ(InterfaceC672660QJx.class, this);
                    }
                    InterfaceC672660QJx interfaceC672660QJx = (InterfaceC672660QJx) interfaceC638270OtyLJ;
                    if (interfaceC672660QJx != null) {
                        return interfaceC672660QJx.LLJILJIL();
                    }
                    return false;
                }
                C0QK2 c0qk26 = this.a.d;
                if (c0qk26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
                } else {
                    c0qk25 = c0qk26;
                }
                return c0qk25.LLJILJIL();
            }

            @Override // X.C0QJT
            public final void switchRecordEnable(boolean z2) {
                C0QK2 c0qk25 = null;
                InterfaceC638270Oty interfaceC638270OtyLJ = null;
                if (NewShellFragmentConfig.LIZ()) {
                    C0QK6 c0qk63 = this.a.j;
                    if (c0qk63 != null) {
                        interfaceC638270OtyLJ = c0qk63.LJ(InterfaceC672660QJx.class, this);
                    }
                    InterfaceC672660QJx interfaceC672660QJx = (InterfaceC672660QJx) interfaceC638270OtyLJ;
                    if (interfaceC672660QJx != null) {
                        interfaceC672660QJx.switchRecordEnable(z2);
                        return;
                    }
                    return;
                }
                C0QK2 c0qk26 = this.a.d;
                if (c0qk26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
                } else {
                    c0qk25 = c0qk26;
                }
                c0qk25.switchRecordEnable(z2);
            }
        });
        ALogger.i("NewStreamFragmentTag", "VideoBroadcastStreamFragment onCreate end");
        if (C633310Oly.LIZ.getValue().booleanValue()) {
            C0QK6 c0qk63 = this.j;
            BroadcastRoomMediaCorePath broadcastRoomMediaCorePath = c0qk63.j;
            C0QK2 c0qk25 = this.d;
            if (c0qk25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
                c0qk25 = null;
            }
            C0QK0 c0qk0 = new C0QK0(c0qk63, c0qk25, ((C0QJO) this.j.LIZJ()).LJ);
            broadcastRoomMediaCorePath.getClass();
            broadcastRoomMediaCorePath.h.add(c0qk0);
        }
    }

    @Override // X.InterfaceC1453980npZ
    public final void v4(FrameLayout frameLayout, FragmentManager fragmentManager) {
        InterfaceC672440QJb interfaceC672440QJb = (InterfaceC672440QJb) this.j.getAbility(InterfaceC672440QJb.class);
        if (interfaceC672440QJb != null) {
            interfaceC672440QJb.ar();
        }
        InterfaceC672440QJb interfaceC672440QJb2 = (InterfaceC672440QJb) this.j.getAbility(InterfaceC672440QJb.class);
        if (interfaceC672440QJb2 != null) {
            interfaceC672440QJb2.w51(frameLayout, fragmentManager);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Boolean boolValueOf;
        InterfaceC638270Oty interfaceC638270OtyLJ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ALogger.i("NewStreamFragmentTag", "VideoBroadcastStreamFragment onViewCreated");
        this.j.onViewCreated(view, bundle);
        C0QK2 c0qk2 = null;
        if (NewShellFragmentConfig.LIZ()) {
            C0QK6 c0qk6 = this.j;
            if (c0qk6 == null) {
                interfaceC638270OtyLJ = null;
            } else {
                interfaceC638270OtyLJ = c0qk6.LJ(InterfaceC672660QJx.class, this);
            }
            InterfaceC672660QJx interfaceC672660QJx = (InterfaceC672660QJx) interfaceC638270OtyLJ;
            if (interfaceC672660QJx != null) {
                boolValueOf = Boolean.valueOf(interfaceC672660QJx.LLJJ());
            } else {
                boolValueOf = null;
            }
        } else {
            C0QK2 c0qk22 = this.d;
            if (c0qk22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
                c0qk22 = null;
            }
            boolValueOf = Boolean.valueOf(c0qk22.LLJJ());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            uV();
        }
        if (!C633310Oly.LIZ.getValue().booleanValue()) {
            C0QK6 c0qk62 = this.j;
            BroadcastRoomMediaCorePath broadcastRoomMediaCorePath = c0qk62.j;
            C0QK2 c0qk23 = this.d;
            if (c0qk23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
            } else {
                c0qk2 = c0qk23;
            }
            broadcastRoomMediaCorePath.LJIIIZ(new C0QK0(c0qk62, c0qk2, ((C0QJO) this.j.LIZJ()).LJ));
        }
        BroadcastRoomMediaCorePath broadcastRoomMediaCorePath2 = this.j.j;
        C0QJP c0qjp = new C0QJP() { // from class: com.bytedance.android.live.broadcast.VideoBroadcastStreamFragment.onViewCreated.1
            @Override // X.C0QJP
            public final void onDestroy() {
            }

            @Override // X.C0QJP
            public final void LIZ(InterfaceC639050OvE controller) {
                Intrinsics.checkNotNullParameter(controller, "controller");
            }

            @Override // X.C0QJP
            public final void LJJLIIIJJIZ(C0PH9 roomDelegate) {
                Intrinsics.checkNotNullParameter(roomDelegate, "roomDelegate");
            }

            @Override // X.C0QJP
            public final void LIZIZ(SurfaceView view2) {
                InterfaceC672660QJx interfaceC672660QJx2;
                Intrinsics.checkNotNullParameter(view2, "view");
                if (NewShellFragmentConfig.LIZ()) {
                    C0QK6 c0qk63 = VideoBroadcastStreamFragment.this.j;
                    InterfaceC639050OvE interfaceC639050OvE = c0qk63.j.j;
                    if (interfaceC639050OvE != null && (interfaceC672660QJx2 = (InterfaceC672660QJx) c0qk63.LJ(InterfaceC672660QJx.class, this)) != null) {
                        interfaceC672660QJx2.Cu(interfaceC639050OvE);
                    }
                } else {
                    C0QK2 c0qk24 = VideoBroadcastStreamFragment.this.d;
                    if (c0qk24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBroadcastShellFragment");
                        c0qk24 = null;
                    }
                    c0qk24.notifyStreamReady();
                }
                VideoBroadcastStreamFragment.this.uV();
                Lazy lazy = NewStartLiveFragmentConfig.LIZ;
                if (!NewStartLiveFragmentConfig.LIZJ()) {
                    final VideoBroadcastStreamFragment videoBroadcastStreamFragment = VideoBroadcastStreamFragment.this;
                    MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0QJw
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ALogger.i("LiveBroadcastFunctionBridge", "convertActivityFromTranslucent");
                            FragmentActivity activity = videoBroadcastStreamFragment.getActivity();
                            if (activity != null && !activity.isFinishing()) {
                                C707760Ril.LIZ(videoBroadcastStreamFragment.getActivity());
                            }
                        }
                    }, 500L);
                } else {
                    ALogger.i("LiveBroadcastFunctionBridge", "no need to convert");
                }
                RxUtilKt.LIZIZ(RxUtilKt.asObservable(VideoBroadcastStreamFragment.this.j.LJFF(), "cmd_p0_widget_loaded", true).take(1L).delay(50L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15(VideoBroadcastStreamFragment.this, 4), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(2), 3)), VideoBroadcastStreamFragment.this.h);
            }
        };
        broadcastRoomMediaCorePath2.getClass();
        broadcastRoomMediaCorePath2.h.add(c0qjp);
        ALogger.i("LiveBroadcastFunctionBridge", "VideoBroadcastStreamFragment onViewCreated end");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C0QK6 c0qk6 = this.j;
        c0qk6.getClass();
        View rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d38b2, viewGroup, false);
        c0qk6.c.b = rootView;
        C0QKJ c0qkj = c0qk6.i;
        Intrinsics.checkNotNull(rootView);
        c0qkj.getClass();
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        WidgetManager widgetManager = c0qkj.c;
        if (widgetManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            widgetManager = null;
        }
        widgetManager.contentView = rootView;
        return rootView;
    }
}
