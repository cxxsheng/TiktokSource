package com.bytedance.android.live.room.discovery.drawer.processor;

import X.C1E2R;
import X.C1E2X;
import X.C1E2Z;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C950490ajU;
import X.InterfaceC972710bJK;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.room.discovery.drawer.behavior.LIveMoreEntranceClientModeBehavior;
import com.bytedance.android.live.room.discovery.drawer.processor.MarqueeType;
import com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveGlobalFrequencyHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes46.dex */
public final class MoreLiveEntranceMarqueeProcessorController implements InterfaceC972710bJK {
    public MoreLiveMarqueeProcessorContext LIZ;
    public final Lazy LIZIZ;
    public Job LIZJ;
    public final List<C1E2X> LIZLLL;
    public final List<C1E2Z> LJ;
    public final TransmitHandler LJFF;

    @Override // X.InterfaceC972710bJK
    public final MoreLiveMarqueeProcessorContext LIZ() {
        return this.LIZ;
    }

    public final void LJI() {
        Iterator<C1E2Z> it = this.LJ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        LJII(LiveEntranceStatus.NOT_DISPLAYED);
    }

    public final boolean LJIIIIZZ() {
        for (C1E2X c1e2x : this.LIZLLL) {
            if (c1e2x.LIZIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1e2x.identifier());
                sb.append(" postIntercept called, intercepted");
                C1E2R.LIZ(StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }

    public final void LJII(LiveEntranceStatus status) {
        MoreLiveMarqueeProcessorContext moreLiveMarqueeProcessorContext = this.LIZ;
        moreLiveMarqueeProcessorContext.getClass();
        Intrinsics.checkNotNullParameter(status, "status");
        moreLiveMarqueeProcessorContext.LJIILJJIL = status;
    }

    public final void LIZJ(HashMap<String, String> map) {
        String str;
        String string;
        String str2;
        C950490ajU c950490ajU = this.LIZ.LJIILIIL;
        String str3 = "";
        if (c950490ajU == null || (str = c950490ajU.o) == null) {
            str = "";
        }
        map.put("guide_content", str);
        C950490ajU c950490ajU2 = this.LIZ.LJIILIIL;
        if (c950490ajU2 == null || (string = Long.valueOf(c950490ajU2.q).toString()) == null) {
            string = "";
        }
        map.put("interaction_theme_short_id", string);
        C950490ajU c950490ajU3 = this.LIZ.LJIILIIL;
        if (c950490ajU3 != null && (str2 = c950490ajU3.r) != null) {
            str3 = str2;
        }
        map.put("interaction_theme_short_text", str3);
    }

    public final void LJIIIZ(C950490ajU c950490ajU) {
        if (c950490ajU == null) {
            return;
        }
        String str = c950490ajU.f;
        if (str != null && str.length() > 0) {
            LJFF(MarqueeType.SHOW);
            Function1<? super C950490ajU, Unit> function1 = this.LIZ.LJIILL;
            if (function1 != null) {
                function1.invoke(c950490ajU);
            }
            LJII(LiveEntranceStatus.DISPLAYING);
            return;
        }
        LJII(LiveEntranceStatus.DISPLAY_ERROR);
        Function0<Unit> function0 = this.LIZ.LJIILLIIL;
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    public MoreLiveEntranceMarqueeProcessorController(MoreLiveMarqueeProcessorContext marqueeContext) {
        Intrinsics.checkNotNullParameter(marqueeContext, "marqueeContext");
        this.LIZ = marqueeContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(35));
        ArrayList arrayList = new ArrayList();
        this.LIZLLL = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.LJ = arrayList2;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MoreLiveEntranceMarqueeProcessorController_<init>_mHandler");
        this.LJFF = transmitHandler;
        arrayList.add(new C1E2X(this) { // from class: X.1E2S
            public final InterfaceC972710bJK LIZ;

            @Override // X.C1E2X
            public final String identifier() {
                return "GlobalFrequencyProcessor";
            }

            @Override // X.C1E2X
            public final boolean LIZIZ() {
                C950490ajU c950490ajU;
                if (!this.LIZ.LIZ().LIZ() || (c950490ajU = this.LIZ.LIZ().LJIILIIL) == null) {
                    return false;
                }
                Integer numValueOf = Integer.valueOf(c950490ajU.p);
                if (numValueOf.intValue() <= -1) {
                    return false;
                }
                Long l = (Long) ((Map) MoreLiveGlobalFrequencyHelper.LIZ.getValue()).get(Integer.valueOf(numValueOf.intValue()));
                if (l == null) {
                    return false;
                }
                long jLongValue = l.longValue();
                if (jLongValue <= 0 || System.currentTimeMillis() - jLongValue >= ((Number) MoreLiveGlobalFrequencyHelper.LIZIZ.getValue()).longValue()) {
                    return false;
                }
                return true;
            }

            @Override // X.C1E2X
            public final boolean LIZJ() {
                PluginProperty<Long> pluginProperty = LiveInfraPluginProperties.LJI;
                Long lLIZ = pluginProperty.LIZ();
                PluginProperty<Long> pluginProperty2 = LiveInfraPluginProperties.LJIIIIZZ;
                if (pluginProperty2.LIZ().longValue() > 0) {
                    if (System.currentTimeMillis() < pluginProperty2.LIZ().longValue()) {
                        C1E2R.LIZ("intercept 命中退场频率期间不展示");
                        return true;
                    }
                    Long lValueOf = Long.valueOf(System.currentTimeMillis());
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, lValueOf);
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, 0L);
                    C1E2R.LIZ("intercept called, 退场失效，重置逻辑");
                    return false;
                }
                if (lLIZ.longValue() > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Intrinsics.checkNotNull(lLIZ);
                    if (jCurrentTimeMillis - lLIZ.longValue() > 259200000) {
                        Long lValueOf2 = Long.valueOf(System.currentTimeMillis() + 604800000);
                        pluginProperty2.getClass();
                        C289910BHu.LJ(pluginProperty2, lValueOf2);
                        C1E2R.LIZ("intercept 命中超过三天不点击了，退场7天");
                        return true;
                    }
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(this, "chain");
                this.LIZ = this;
            }

            @Override // X.C1E2X
            public final void LIZ(MarqueeType marqueeType) {
                RoomContext roomContext;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOo1;
                Intrinsics.checkNotNullParameter(marqueeType, "marqueeType");
                if (marqueeType == MarqueeType.SHOW) {
                    PluginProperty<Long> pluginProperty = LiveInfraPluginProperties.LJI;
                    if (pluginProperty.LIZ().longValue() <= 0) {
                        C289910BHu.LJ(pluginProperty, Long.valueOf(System.currentTimeMillis()));
                    }
                    C950490ajU c950490ajU = this.LIZ.LIZ().LJIILIIL;
                    if (this.LIZ.LIZ().LIZ() && c950490ajU != null) {
                        Integer numValueOf = Integer.valueOf(c950490ajU.p);
                        if (numValueOf.intValue() > -1) {
                            int iIntValue = numValueOf.intValue();
                            Lazy lazy = MoreLiveGlobalFrequencyHelper.LIZ;
                            Integer numValueOf2 = Integer.valueOf(iIntValue);
                            Lazy lazy2 = MoreLiveGlobalFrequencyHelper.LIZ;
                            ((Map) lazy2.getValue()).put(numValueOf2, Long.valueOf(System.currentTimeMillis()));
                            PluginProperty<Map<Integer, Long>> pluginProperty2 = LiveInfraPluginProperties.LJII;
                            Object value = lazy2.getValue();
                            pluginProperty2.getClass();
                            C289910BHu.LJ(pluginProperty2, value);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (marqueeType != MarqueeType.CLICK || (roomContext = this.LIZ.LIZ().LIZ) == null || (interfaceC1162204ZtOo1 = roomContext.oo1()) == null || !interfaceC1162204ZtOo1.getValue().booleanValue()) {
                    return;
                }
                PluginProperty<Long> pluginProperty3 = LiveInfraPluginProperties.LJI;
                Long lValueOf = Long.valueOf(System.currentTimeMillis());
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, lValueOf);
            }
        });
        arrayList.add(new C1E2X(this) { // from class: X.1E2T
            public final InterfaceC972710bJK LIZ;

            @Override // X.C1E2X
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C1E2X
            public final String identifier() {
                return "SingleRoomFrequencyProcessor";
            }

            @Override // X.C1E2X
            public final boolean LIZJ() {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOo1;
                if (this.LIZ.LIZ().LIZ()) {
                    if (((Number) this.LIZ.LIZ().LJIIJJI.getValue()).intValue() <= this.LIZ.LIZ().LJIIL) {
                        return true;
                    }
                    return false;
                }
                RoomContext roomContext = this.LIZ.LIZ().LIZ;
                if (roomContext != null && (interfaceC1162204ZtOo1 = roomContext.oo1()) != null && interfaceC1162204ZtOo1.getValue().booleanValue()) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(this, "chain");
                this.LIZ = this;
            }

            @Override // X.C1E2X
            public final void LIZ(MarqueeType marqueeType) {
                RoomContext roomContext;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOo1;
                Intrinsics.checkNotNullParameter(marqueeType, "marqueeType");
                if (marqueeType == MarqueeType.SHOW && (roomContext = this.LIZ.LIZ().LIZ) != null && (interfaceC1162204ZtOo1 = roomContext.oo1()) != null) {
                    interfaceC1162204ZtOo1.setValue(Boolean.TRUE);
                }
            }
        });
        arrayList.add(new C1E2X(this) { // from class: X.1E2W
            public final InterfaceC972710bJK LIZ;

            @Override // X.C1E2X
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C1E2X
            public final String identifier() {
                return "LiveTabEnterRoomSourceProcessor";
            }

            @Override // X.C1E2X
            public final boolean LIZJ() {
                return this.LIZ.LIZ().LIZLLL;
            }

            @Override // X.C1E2X
            public final void LIZ(MarqueeType marqueeType) {
                Intrinsics.checkNotNullParameter(marqueeType, "marqueeType");
            }

            {
                Intrinsics.checkNotNullParameter(this, "chain");
                this.LIZ = this;
            }
        });
        if (!this.LIZ.LIZ()) {
            arrayList.add(new C1E2X(this) { // from class: X.1E2U
                public final InterfaceC972710bJK LIZ;

                @Override // X.C1E2X
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.C1E2X
                public final String identifier() {
                    return "MoreLiveEntranceInfoValidProcessor";
                }

                @Override // X.C1E2X
                public final boolean LIZJ() {
                    C950490ajU c950490ajU;
                    String str;
                    if (this.LIZ.LIZ().LJIILIIL == null || (c950490ajU = this.LIZ.LIZ().LJIILIIL) == null || (str = c950490ajU.f) == null || str.length() <= 0) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C1E2X
                public final void LIZ(MarqueeType marqueeType) {
                    Intrinsics.checkNotNullParameter(marqueeType, "marqueeType");
                }

                {
                    Intrinsics.checkNotNullParameter(this, "chain");
                    this.LIZ = this;
                }
            });
        }
        arrayList.add(new C1E2X(this) { // from class: X.1E2V
            public final InterfaceC972710bJK LIZ;

            @Override // X.C1E2X
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C1E2X
            public final String identifier() {
                return "MoreLiveFloatViewEnterProcessor";
            }

            @Override // X.C1E2X
            public final boolean LIZJ() {
                if (this.LIZ.LIZ().LJ && this.LIZ.LIZ().LJFF) {
                    return true;
                }
                return false;
            }

            @Override // X.C1E2X
            public final void LIZ(MarqueeType marqueeType) {
                Intrinsics.checkNotNullParameter(marqueeType, "marqueeType");
            }

            {
                Intrinsics.checkNotNullParameter(this, "chain");
                this.LIZ = this;
            }
        });
        arrayList2.add(new LIveMoreEntranceClientModeBehavior(this));
        LJ("init");
    }

    public final void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" marqueeContext: ");
        sb.append(this.LIZ.hashCode());
        sb.append(", isFromTab:");
        sb.append(this.LIZ.LIZLLL);
        sb.append(' ');
        sb.append(this.LIZ.LIZIZ);
        sb.append('-');
        sb.append(this.LIZ.LIZJ);
        sb.append("， roomId: ");
        sb.append(this.LIZ.LJI);
        sb.append(", uniqueKey: ");
        sb.append(this.LIZ.LJIIIIZZ);
        sb.append(", isFirstEnterRoom:");
        sb.append(this.LIZ.LJ);
        sb.append('-');
        sb.append(this.LIZ.LJFF);
        C1E2R.LIZ(StringBuilderCache.release(sb));
    }

    public final void LJFF(MarqueeType marqueeType) {
        Intrinsics.checkNotNullParameter(marqueeType, "marqueeType");
        Iterator<C1E2X> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LIZ(marqueeType);
        }
        if (marqueeType == MarqueeType.CLICK) {
            if (this.LIZ.LJIILJJIL == LiveEntranceStatus.DISPLAYING) {
                HashMap<String, String> map = new HashMap<>();
                LIZJ(map);
                C2359291HGy.LIZLLL().sendLog("livesdk_drawer_entrance_guide_click", map, new C274780Aj3(), Room.class);
                return;
            }
            return;
        }
        if (marqueeType != MarqueeType.SHOW) {
            return;
        }
        HashMap<String, String> map2 = new HashMap<>();
        LIZJ(map2);
        C2359291HGy.LIZLLL().sendLog("livesdk_drawer_entrance_guide_show", map2, new C274780Aj3(), Room.class);
    }

    public final void LIZLLL(Function0 resetMarqueeAction, Function1 showMarqueeAction) {
        Intrinsics.checkNotNullParameter(showMarqueeAction, "showMarqueeAction");
        Intrinsics.checkNotNullParameter(resetMarqueeAction, "resetMarqueeAction");
        MoreLiveMarqueeProcessorContext moreLiveMarqueeProcessorContext = this.LIZ;
        moreLiveMarqueeProcessorContext.LJIILL = showMarqueeAction;
        moreLiveMarqueeProcessorContext.LJIILLIIL = resetMarqueeAction;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.bytedance.android.livesdk.chatroom.RoomContext r8, com.bytedance.ies.sdk.widgets.DataCenter r9) {
        /*
            r7 = this;
            com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveMarqueeProcessorContext r3 = r7.LIZ
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r8 == 0) goto L6e
            X.04Zt r0 = r8.getRoom()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            if (r0 == 0) goto L6e
            long r5 = r0.getRoomId()
        L1b:
            r2 = 0
            if (r8 == 0) goto L6c
            int r0 = r8.hashCode()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L26:
            java.lang.String r1 = r3.LIZIZ
            if (r8 == 0) goto L6a
            X.04Zy r0 = r8.yo1()
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r0.getValue()
        L34:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L64
            java.lang.String r1 = r3.LIZJ
            if (r8 == 0) goto L48
            X.04Zy r0 = r8.zo1()
            if (r0 == 0) goto L48
            java.lang.Object r2 = r0.getValue()
        L48:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L64
            long r1 = r3.LJI
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L64
            java.lang.Integer r0 = r3.LJIIIIZZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L64
        L5c:
            r7.LIZ = r3
            java.lang.String r0 = "replace"
            r7.LJ(r0)
            return
        L64:
            com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveMarqueeProcessorContext r3 = new com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveMarqueeProcessorContext
            r3.<init>(r8, r9)
            goto L5c
        L6a:
            r0 = r2
            goto L34
        L6c:
            r4 = r2
            goto L26
        L6e:
            r5 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController.LJIIJ(com.bytedance.android.livesdk.chatroom.RoomContext, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x016c  */
    @Override // X.InterfaceC972710bJK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.live.room.discovery.drawer.processor.MARQUEE_TRIGGER_STYLE r21, java.util.Map<java.lang.String, java.lang.Object> r22) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController.LIZIZ(com.bytedance.android.live.room.discovery.drawer.processor.MARQUEE_TRIGGER_STYLE, java.util.Map):void");
    }
}
