package com.bytedance.android.livesdk.chatroom.broadcast.v2.service;

import X.C04QX;
import X.C07VH;
import X.C1408450me8;
import X.C1453060no5;
import X.C1453620noz;
import X.C1453630np0;
import X.C1453840npL;
import X.C944660aa5;
import X.InterfaceC1450140njN;
import X.InterfaceC1450170njQ;
import X.InterfaceC1453780npF;
import X.InterfaceC1454080npj;
import X.InterfaceC638270Oty;
import X.InterfaceC639450Ovs;
import Y.AConsumerS117S0100000_30;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastInLiveInstanceScope;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.broadcast.v2.service.StreamFragmentManagerService;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes25.dex */
public final class StreamFragmentManagerService implements C07VH, InterfaceC1450170njQ, InterfaceC1454080npj, InterfaceC638270Oty {
    public final C1453630np0 a;
    public final C1453840npL b;
    public final InterfaceC1453780npF c;
    public InterfaceC1450170njQ d;
    public final CompositeDisposable e;
    public boolean f;
    public final PropertyOwner<Boolean> g;
    public final PropertyOwner<Integer> h;
    public final PropertyOwner i;
    public final PropertyOwner j;
    public final PluginProperty<String> k;

    @Override // X.InterfaceC1454080npj
    public final boolean LLJJ() {
        return !LIZ(null);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.e.clear();
    }

    @Override // X.InterfaceC1454080npj
    public final void onSurfaceRenderReady() {
        this.g.LIZJ(Boolean.FALSE);
    }

    @Override // X.InterfaceC1450170njQ
    public final DataCenter getDataCenter() {
        DataCenter dataCenter;
        InterfaceC1450170njQ interfaceC1450170njQ = this.d;
        if (interfaceC1450170njQ != null) {
            dataCenter = interfaceC1450170njQ.getDataCenter();
        } else {
            dataCenter = null;
        }
        Intrinsics.checkNotNull(dataCenter);
        return dataCenter;
    }

    @Override // X.InterfaceC1450170njQ
    public final InterfaceC639450Ovs getLiveStream() {
        InterfaceC1450170njQ interfaceC1450170njQ = this.d;
        if (interfaceC1450170njQ != null) {
            return interfaceC1450170njQ.getLiveStream();
        }
        return null;
    }

    @Override // X.InterfaceC1450170njQ
    public final InterfaceC1450140njN rL() {
        InterfaceC1450170njQ interfaceC1450170njQ = this.d;
        if (interfaceC1450170njQ != null) {
            return interfaceC1450170njQ.rL();
        }
        return null;
    }

    @Override // X.C07VH
    public final void onStart() {
        this.c.LJII(Reflection.getOrCreateKotlinClass(StreamFragmentManagerService.class), this.c.getScope());
        ALogger.i("BroadcastInLiveInstanceScope", "StreamFragmentManagerService start");
        PropertyOwner<LiveMode> propertyOwner = this.a.g;
        propertyOwner.getClass();
        RxUtilKt.LIZIZ(propertyOwner.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1066), 459)), this.e);
    }

    @Override // X.InterfaceC1454080npj
    public final void switchRecordEnable(boolean z) {
        this.h.LIZJ(Integer.valueOf(z ? 1 : 0));
    }

    public final boolean LIZ(Room room) {
        AnchorData anchorData;
        String frameScale;
        LiveMode liveMode = this.a.getLiveMode();
        if (room == null) {
            room = this.a.d;
        }
        if (liveMode != LiveMode.VIDEO || ((room != null && (anchorData = room.anchorData) != null && (frameScale = anchorData.getFrameScale()) != null && frameScale.length() > 0) || this.d == null)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1450170njQ
    public final void P1(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLiveModeChange from ");
        sb.append(this.a.getLiveMode());
        sb.append(" to ");
        sb.append(liveMode);
        ALogger.i("StreamFragmentManagerService", StringBuilderCache.release(sb));
        NewBroadcastMonitor.LJIILJJIL(liveMode);
        InterfaceC1450170njQ interfaceC1450170njQ = this.d;
        if (interfaceC1450170njQ != null) {
            interfaceC1450170njQ.P1(liveMode);
        }
        String strLIZ = this.k.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getValue(...)");
        LIZLLL(strLIZ, "liveMode_change");
    }

    public final void LIZLLL(String str, String str2) {
        FragmentManager supportFragmentManager;
        LiveMode liveMode = this.a.getLiveMode();
        if (liveMode == LiveMode.VIDEO || liveMode == LiveMode.MEDIA || liveMode == null) {
            FragmentActivity fragmentActivityLIZ = this.b.LIZ();
            if (fragmentActivityLIZ != null && (supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager()) != null && supportFragmentManager.findFragmentByTag("IBroadcastStreamFragment") != null) {
                return;
            }
            LIZJ(this.b.LIZIZ().LJII, str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r13, java.lang.String r14) {
        /*
            r12 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdkapi.depend.live.ILiveRoomService r0 = (com.bytedance.android.livesdkapi.depend.live.ILiveRoomService) r0
            r0.setCurrentRoom(r13)
            r0.setStreamerRoom(r13)
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra r5 = r13.getStreamUrlExtra()
            if (r5 != 0) goto L21
            java.lang.String r1 = "StreamFragmentManagerService"
            java.lang.String r0 = "streamUrlExtra is null"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
            return
        L21:
            com.bytedance.android.livesdkapi.depend.model.live.AnchorData r0 = r13.anchorData
            if (r0 == 0) goto L7e
            java.lang.String r6 = r0.getFrameScale()
            if (r6 == 0) goto L7e
            int r0 = r6.length()
            r3 = 1
            r8 = 0
            if (r0 == 0) goto L7a
            java.lang.String r0 = ":"
            java.lang.String[] r7 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L69
            r10 = 6
            r11 = 0
            r9 = r8
            java.util.List r2 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L69
            int r1 = r2.size()     // Catch: java.lang.Exception -> L69
            r0 = 2
            if (r1 != r0) goto L7a
            java.lang.Object r0 = r2.get(r8)     // Catch: java.lang.Exception -> L69
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L69
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L69
            java.lang.Object r0 = r2.get(r3)     // Catch: java.lang.Exception -> L69
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L69
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L69
            kotlin.Pair r2 = new kotlin.Pair     // Catch: java.lang.Exception -> L69
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L69
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L69
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L69
            goto L7b
        L69:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ch.bro.v2.se.StreamFragmentManagerService"
            java.lang.String r0 = "charat1strtint3pai2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = "LiveBroadcastFunctionBridge"
            com.bytedance.android.live.core.log.ALogger.e(r0, r4)
        L7a:
            r2 = 0
        L7b:
            r5.setRatio(r2)
        L7e:
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r13.getStreamUrl()
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getPushSdkParams()
            if (r0 != 0) goto L8c
        L8a:
            java.lang.String r0 = ""
        L8c:
            r12.LIZJ(r5, r0, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.broadcast.v2.service.StreamFragmentManagerService.LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.String):void");
    }

    public StreamFragmentManagerService(C1453630np0 roomService, C1453840npL envInitService, InterfaceC1453780npF instance) {
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(envInitService, "envInitService");
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.a = roomService;
        this.b = envInitService;
        this.c = instance;
        this.e = new CompositeDisposable();
        PropertyOwner<Boolean> propertyOwner = new PropertyOwner<>(Boolean.FALSE);
        this.g = propertyOwner;
        PropertyOwner<Integer> propertyOwner2 = new PropertyOwner<>(-1);
        this.h = propertyOwner2;
        this.i = propertyOwner;
        this.j = propertyOwner2;
        this.k = new PluginProperty<>("live_preview_stream_info", "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(StreamUrlExtra streamUrlExtra, String sdkParams, String from) {
        String string;
        FragmentManager supportFragmentManager;
        boolean z;
        C1453060no5 c1453060no5;
        boolean z2;
        long jLongValue;
        String string2;
        String str;
        AnchorData anchorData;
        String frameScale;
        FragmentManager supportFragmentManager2;
        Fragment fragmentFindFragmentByTag;
        FragmentActivity fragmentActivityLIZ;
        FragmentManager supportFragmentManager3;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentActivity fragmentActivityLIZ2;
        FragmentManager supportFragmentManager4;
        Intrinsics.checkNotNullParameter(streamUrlExtra, "streamUrlExtra");
        Intrinsics.checkNotNullParameter(sdkParams, "sdkParams");
        Intrinsics.checkNotNullParameter(from, "from");
        Room room = this.a.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBroadcastStreamFragment: ");
        sb.append(from);
        sb.append(" , room = ");
        if (room == null || (string = Long.valueOf(room.getId()).toString()) == null) {
            string = "none";
        }
        sb.append(string);
        ALogger.i("StreamFragmentManagerService", StringBuilderCache.release(sb));
        this.a.X4(false);
        this.g.LIZJ(Boolean.FALSE);
        this.h.LIZJ(-1);
        FragmentActivity fragmentActivityLIZ3 = this.b.LIZ();
        if (fragmentActivityLIZ3 != null && (supportFragmentManager = fragmentActivityLIZ3.getSupportFragmentManager()) != null) {
            Fragment fragmentFindFragmentByTag2 = supportFragmentManager.findFragmentByTag("IBroadcastStreamFragment");
            if (fragmentFindFragmentByTag2 != null) {
                FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentByTag2);
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
                z = true;
            } else {
                z = false;
            }
            if (C1408450me8.LIZ.getValue().booleanValue()) {
                BroadcastInLiveInstanceScope scope = this.c.getScope();
                ScopeManager.LIZ.getClass();
                C1453620noz c1453620noz = (C1453620noz) ScopeManager.LJFF(scope, C1453620noz.class);
                if (c1453620noz != null && (fragmentActivityLIZ2 = c1453620noz.a.LIZ()) != null && (supportFragmentManager4 = fragmentActivityLIZ2.getSupportFragmentManager()) != null) {
                    Fragment fragmentFindFragmentByTag3 = supportFragmentManager4.findFragmentByTag("IBroadcastCoreFragment");
                    if (fragmentFindFragmentByTag3 != null) {
                        FragmentTransaction fragmentTransactionBeginTransaction3 = supportFragmentManager4.beginTransaction();
                        fragmentTransactionBeginTransaction3.remove(fragmentFindFragmentByTag3);
                        fragmentTransactionBeginTransaction3.commitAllowingStateLoss();
                    }
                    c1453620noz.d = null;
                }
                InteractionFragmentService interactionFragmentService = (InteractionFragmentService) ScopeManager.LJFF(this.c.getScope(), InteractionFragmentService.class);
                if (interactionFragmentService != null) {
                    FragmentActivity fragmentActivityLIZ4 = interactionFragmentService.a.LIZ();
                    if (fragmentActivityLIZ4 != null && (supportFragmentManager2 = fragmentActivityLIZ4.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager2.findFragmentByTag(C04QX.LLILZ)) != null && (fragmentActivityLIZ = interactionFragmentService.a.LIZ()) != null && (supportFragmentManager3 = fragmentActivityLIZ.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager3.beginTransaction()) != null) {
                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                    interactionFragmentService.g = null;
                }
            }
            LiveMode liveMode = this.a.getLiveMode();
            if (liveMode == null) {
                liveMode = LiveMode.VIDEO;
            }
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class);
            Lazy lazy = NewStartLiveFragmentConfig.LIZ;
            if (NewStartLiveFragmentConfig.LIZ(liveMode)) {
                c1453060no5 = new C1453060no5();
            } else {
                final InterfaceC1453780npF interfaceC1453780npF = this.c;
                final C1453630np0 c1453630np0 = this.a;
                c1453060no5 = new C1453060no5(interfaceC1453780npF, c1453630np0, this) { // from class: X.0np9
                    public final InterfaceC1453780npF a;
                    public final C1453630np0 b;
                    public final StreamFragmentManagerService c;

                    @Override // X.C1453060no5, X.C0QK2
                    public final boolean LLJILLL() {
                        return this.b.LLJILLL();
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final boolean LLJJ() {
                        return this.c.LLJJ();
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void notifyStreamReady() {
                        this.b.X4(true);
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void onSurfaceRenderReady() {
                        this.c.onSurfaceRenderReady();
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final boolean LJJJIL() {
                        InterfaceC1453990npa interfaceC1453990npa = (InterfaceC1453990npa) this.a.getService(InterfaceC1453990npa.class);
                        if (interfaceC1453990npa != null) {
                            return interfaceC1453990npa.LJJJIL();
                        }
                        return false;
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final boolean LLJILJIL() {
                        InterfaceC1453990npa interfaceC1453990npa = (InterfaceC1453990npa) this.a.getService(InterfaceC1453990npa.class);
                        if (interfaceC1453990npa != null) {
                            return interfaceC1453990npa.LLJILJIL();
                        }
                        return false;
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void LLJJIJI() {
                        InterfaceC1453760npD interfaceC1453760npD;
                        C1453610noy c1453610noy = (C1453610noy) this.a.getService(C1453610noy.class);
                        if (c1453610noy != null && (interfaceC1453760npD = c1453610noy.g) != null) {
                            interfaceC1453760npD.LLJJIJI();
                        }
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final boolean Vt() {
                        C1453160noF c1453160noF;
                        C0QJJ initData = this.a.getInitData();
                        if ((initData instanceof C1453160noF) && (c1453160noF = (C1453160noF) initData) != null) {
                            return c1453160noF.LIZ;
                        }
                        return false;
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void switchRecordEnable(boolean z3) {
                        this.c.switchRecordEnable(z3);
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void LJJIIZI(int i) {
                        InterfaceC1453990npa interfaceC1453990npa = (InterfaceC1453990npa) this.a.getService(InterfaceC1453990npa.class);
                        if (interfaceC1453990npa != null) {
                            interfaceC1453990npa.LJJIIZI(i);
                        }
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void LJJJJIZL(int i) {
                        InterfaceC1453990npa interfaceC1453990npa = (InterfaceC1453990npa) this.a.getService(InterfaceC1453990npa.class);
                        if (interfaceC1453990npa != null) {
                            interfaceC1453990npa.LJJJJIZL(i);
                        }
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void onLiveStreamPushKbps(float f) {
                        InterfaceC1454100npl interfaceC1454100npl = (InterfaceC1454100npl) this.a.getService(InterfaceC1454100npl.class);
                        if (interfaceC1454100npl != null) {
                            interfaceC1454100npl.onLiveStreamPushKbps(f);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1453780npF, "inst");
                        Intrinsics.checkNotNullParameter(c1453630np0, "roomService");
                        Intrinsics.checkNotNullParameter(this, "streamFragmentManagerService");
                        this.a = interfaceC1453780npF;
                        this.b = c1453630np0;
                        this.c = this;
                    }
                };
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_all_in_one", this.b.LIZIZ().LIZ);
            bundle.putBoolean("is_all_in_one_in_preview", this.a.LLJILLL());
            LiveMode liveMode2 = this.a.getLiveMode();
            Room room2 = this.a.d;
            if (liveMode2 != LiveMode.VIDEO || (room2 != null && (anchorData = room2.anchorData) != null && (frameScale = anchorData.getFrameScale()) != null && frameScale.length() > 0)) {
                z2 = false;
            } else {
                z2 = true;
            }
            bundle.putBoolean("need_restart_live_stream", !z2);
            Long l = this.b.LIZIZ().LJIIJJI;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            bundle.putLong("extra_live_start_session_code", jLongValue);
            bundle.putBoolean("extra_direct_enter_activity", this.b.LIZIZ().LIZIZ);
            Fragment fragmentCreateBroadcastStreamFragment = iBroadcastService.createBroadcastStreamFragment(c1453060no5, liveMode, streamUrlExtra, sdkParams, bundle);
            if (fragmentCreateBroadcastStreamFragment instanceof InterfaceC1450170njQ) {
                this.d = (InterfaceC1450170njQ) fragmentCreateBroadcastStreamFragment;
            }
            FragmentTransaction fragmentTransactionBeginTransaction4 = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction4.add(R.id.y_n, fragmentCreateBroadcastStreamFragment, "IBroadcastStreamFragment");
            fragmentTransactionBeginTransaction4.commitAllowingStateLoss();
            this.f = true;
            if (room == null || (string2 = Long.valueOf(room.getId()).toString()) == null) {
                string2 = "";
            }
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_SHOW_BROADCAST_STREAM_FRAGMENT, null, null, null);
            c944660aa5LIZJ.LJIILIIL(0);
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c944660aa5LIZJ.LJIIIIZZ(str, "remove_old");
            c944660aa5LIZJ.LJIIIIZZ(from, "from");
            c944660aa5LIZJ.LJIIIIZZ(string2, "room_id");
            c944660aa5LIZJ.LJIIIIZZ(liveMode.name(), "live_mode");
            c944660aa5LIZJ.LIZ().LIZ();
        }
    }
}
