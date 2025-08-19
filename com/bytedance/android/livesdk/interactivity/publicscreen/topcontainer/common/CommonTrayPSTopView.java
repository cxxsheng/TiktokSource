package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.common;

import X.AbstractC1597600rZD;
import X.C1597780rZV;
import X.C1597880rZf;
import X.C1597910rZi;
import X.C1610470rty;
import X.C1963307fo;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597630rZG;
import X.InterfaceC1597740rZR;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.ITrayEffectMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.CleanStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ConflictStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.DiscardReason;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.PSTopContainer;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CommonTrayPSTopView extends AbstractC1597600rZD<ITrayEffectMessage> {
    public final C1597780rZV LJIILIIL;
    public final TransmitHandler LJIILJJIL;
    public C1597880rZf LJIILL;
    public ManyAnimator.Controller LJIILLIIL;
    public ManyAnimator.Controller LJIIZILJ;

    public final void LJIILL(String str) {
        ALogger.i("CommonTrayPSTopView", str);
    }

    @Override // X.InterfaceC1597630rZG
    public final void LIZIZ(DiscardReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDiscard. reason=");
        sb.append(reason);
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LIZ(InterfaceC1597590rZC container) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowFinish id=");
        sb.append(this.LIZ);
        LJIILL(StringBuilderCache.release(sb));
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIILL = null;
        return CleanStrategy.REMOVE_WRAP_VIEW;
    }

    @Override // X.AbstractC1597600rZD, X.InterfaceC1597630rZG
    public final boolean LJI(InterfaceC1597630rZG view) {
        ITrayEffectMessage.ComboInfo comboInfo;
        List<Long> list;
        List<Long> list2;
        Integer numValueOf;
        Integer numValueOf2;
        ITrayEffectMessage.ComboInfo comboInfo2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof CommonTrayPSTopView)) {
            return false;
        }
        ITrayEffectMessage.DynamicConfig dynamicConfig = ((ITrayEffectMessage) ((AbstractC1597600rZD) view).LJIIL).getDynamicConfig();
        Long lValueOf = null;
        if (dynamicConfig == null || (comboInfo = dynamicConfig.comboInfo) == null || (list = comboInfo.numList) == null || list.isEmpty() || (list2 = comboInfo.durationList) == null || list2.isEmpty()) {
            return false;
        }
        List<Long> list3 = comboInfo.numList;
        if (list3 != null) {
            numValueOf = Integer.valueOf(list3.size());
        } else {
            numValueOf = null;
        }
        List<Long> list4 = comboInfo.durationList;
        if (list4 != null) {
            numValueOf2 = Integer.valueOf(list4.size());
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            return false;
        }
        Long lValueOf2 = Long.valueOf(comboInfo.seqId);
        ITrayEffectMessage.DynamicConfig dynamicConfig2 = ((ITrayEffectMessage) this.LJIIL).getDynamicConfig();
        if (dynamicConfig2 != null && (comboInfo2 = dynamicConfig2.comboInfo) != null) {
            lValueOf = Long.valueOf(comboInfo2.seqId);
        }
        if (!Intrinsics.areEqual(lValueOf2, lValueOf)) {
            return false;
        }
        return true;
    }

    public final void LJIILLIIL(InterfaceC1597590rZC interfaceC1597590rZC) {
        ManyAnimator.Controller controllerLIZIZ;
        Integer numValueOf;
        ALambdaS557S0200000_32 aLambdaS557S0200000_32 = new ALambdaS557S0200000_32(this, interfaceC1597590rZC, 61);
        C1597880rZf c1597880rZf = this.LJIILL;
        if (c1597880rZf != null) {
            ITrayEffectMessage.DynamicConfig dynamicConfig = ((ITrayEffectMessage) this.LJIIL).getDynamicConfig();
            if (dynamicConfig != null && (numValueOf = Integer.valueOf(dynamicConfig.displayEffectType)) != null && numValueOf.intValue() == 2) {
                ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(c1597880rZf, (C1597880rZf) aLambdaS557S0200000_32, (Function0<Unit>) 229);
                ManyAnimator.Companion.getClass();
                controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS505S0200000_32, C1610470rty.LIZ());
            } else {
                ALambdaS505S0200000_32 aLambdaS505S0200000_322 = new ALambdaS505S0200000_32(c1597880rZf, (C1597880rZf) aLambdaS557S0200000_32, (Function0<Unit>) 231);
                ManyAnimator.Companion.getClass();
                controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS505S0200000_322, C1610470rty.LIZ());
            }
            if (controllerLIZIZ != null) {
                this.LJIIZILJ = controllerLIZIZ;
                controllerLIZIZ.LIZJ();
                return;
            }
        }
        LJIILL("exitAnim is null");
        interfaceC1597590rZC.LJ(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018a  */
    @Override // X.InterfaceC1597630rZG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.InterfaceC1597590rZC r18) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.common.CommonTrayPSTopView.LJII(X.0rZC):void");
    }

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LJIIL(InterfaceC1597590rZC container, InterfaceC1597630rZG interfaceC1597630rZG) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterrupt id=");
        sb.append(this.LIZ);
        LJIILL(StringBuilderCache.release(sb));
        ManyAnimator.Controller controller = this.LJIILLIIL;
        if (controller != null) {
            controller.LIZ();
        }
        this.LJIILLIIL = null;
        ManyAnimator.Controller controller2 = this.LJIIZILJ;
        if (controller2 != null) {
            controller2.LIZ();
        }
        this.LJIIZILJ = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJIILJJIL, null);
        C1597880rZf c1597880rZf = this.LJIILL;
        if (c1597880rZf != null) {
            c1597880rZf.LIZIZ();
        }
        this.LJIILL = null;
        return CleanStrategy.REMOVE_WRAP_VIEW;
    }

    @Override // X.AbstractC1597600rZD, X.InterfaceC1597630rZG
    public final void LJIIIZ(PSTopContainer container, InterfaceC1597630rZG view) {
        ITrayEffectMessage.ComboInfo comboInfo;
        List<Long> list;
        List<Long> list2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(container, "container");
        if (view instanceof CommonTrayPSTopView) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAssemble. msgId=");
            AbstractC1597600rZD abstractC1597600rZD = (AbstractC1597600rZD) view;
            sb.append(((IMessage) abstractC1597600rZD.LJIIL).getMessageId());
            LJIILL(StringBuilderCache.release(sb));
            C1597880rZf c1597880rZf = this.LJIILL;
            if (c1597880rZf != null) {
                ITrayEffectMessage.DynamicConfig dynamicConfig = ((ITrayEffectMessage) abstractC1597600rZD.LJIIL).getDynamicConfig();
                if (dynamicConfig != null) {
                    comboInfo = dynamicConfig.comboInfo;
                } else {
                    comboInfo = null;
                }
                if (c1597880rZf.g && comboInfo != null && comboInfo.seqId == c1597880rZf.e && c1597880rZf.f < ((ArrayList) c1597880rZf.h).size() && (list = comboInfo.numList) != null && (list2 = comboInfo.durationList) != null && !list.isEmpty() && list.size() == list2.size()) {
                    if (!((ArrayList) c1597880rZf.h).isEmpty() && list.get(0).longValue() < ((Number) CollectionsKt___CollectionsKt.last((List) c1597880rZf.h)).longValue()) {
                        int size = ((ArrayList) c1597880rZf.h).size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                break;
                            }
                            if (((Number) ((ArrayList) c1597880rZf.h).get(i)).longValue() > list.get(0).longValue()) {
                                ((ArrayList) c1597880rZf.h).addAll(i, list);
                                ((ArrayList) c1597880rZf.i).addAll(i, list2);
                                break;
                            }
                            i++;
                        }
                    } else {
                        ((ArrayList) c1597880rZf.h).addAll(list);
                        ((ArrayList) c1597880rZf.i).addAll(list2);
                    }
                    C1597780rZV c1597780rZV = c1597880rZf.f3486m;
                    if (c1597780rZV != null) {
                        c1597780rZV.LIZIZ = ((Number) CollectionsKt___CollectionsKt.last((List) c1597880rZf.h)).longValue();
                    }
                }
            }
        }
    }

    public CommonTrayPSTopView(String id, ITrayEffectMessage msg, C1597780rZV comboStats) {
        final int i;
        long j;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(comboStats, "comboStats");
        final String scene = msg.getScene();
        final String subScene = msg.getSubScene();
        ITrayEffectMessage.PriorityConfig priorityConfig = msg.getPriorityConfig();
        if (priorityConfig != null) {
            i = priorityConfig.priority;
        } else {
            i = 0;
        }
        InterfaceC1597740rZR interfaceC1597740rZR = new InterfaceC1597740rZR(scene, subScene, i) { // from class: X.0Fqs
            public final String a;
            public final int b;
            public final String c;

            @Override // X.InterfaceC1597740rZR
            public final int getPriority() {
                return this.b;
            }

            public final int hashCode() {
                String str = this.a;
                if (str != null) {
                    return str.hashCode();
                }
                return 0;
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommonTrayType(desc=");
                sb.append(this.c);
                sb.append(", priority=");
                sb.append(this.b);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof C407030Fqs) && Intrinsics.areEqual(((C407030Fqs) obj).a, this.a)) {
                    return true;
                }
                return false;
            }

            {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(scene);
                sb.append('-');
                sb.append(subScene);
                String desc = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(desc, "desc");
                this.a = scene;
                this.b = i;
                this.c = desc;
            }
        };
        ITrayEffectMessage.DynamicConfig dynamicConfig = msg.getDynamicConfig();
        if (dynamicConfig != null) {
            j = dynamicConfig.startTimestamp;
        } else {
            j = 0;
        }
        ITrayEffectMessage.DynamicConfig dynamicConfig2 = msg.getDynamicConfig();
        if (dynamicConfig2 != null) {
            i2 = (int) dynamicConfig2.allowExceedTime;
        } else {
            i2 = 0;
        }
        ITrayEffectMessage.DynamicConfig dynamicConfig3 = msg.getDynamicConfig();
        if (dynamicConfig3 != null) {
            i3 = dynamicConfig3.delayTime;
        } else {
            i3 = 0;
        }
        ITrayEffectMessage.PriorityConfig priorityConfig2 = msg.getPriorityConfig();
        if (priorityConfig2 != null) {
            i4 = priorityConfig2.priorityLowerStrategy;
        } else {
            i4 = 0;
        }
        ConflictStrategy conflictStrategyLIZ = C1597910rZi.LIZ(i4);
        ITrayEffectMessage.PriorityConfig priorityConfig3 = msg.getPriorityConfig();
        if (priorityConfig3 != null) {
            i5 = priorityConfig3.priorityEqualStrategy;
        } else {
            i5 = 1;
        }
        ConflictStrategy conflictStrategyLIZ2 = C1597910rZi.LIZ(i5);
        ITrayEffectMessage.PriorityConfig priorityConfig4 = msg.getPriorityConfig();
        if (priorityConfig4 != null) {
            i6 = priorityConfig4.priorityHigherStrategy;
        } else {
            i6 = 2;
        }
        ConflictStrategy conflictStrategyLIZ3 = C1597910rZi.LIZ(i6);
        ITrayEffectMessage.DynamicConfig dynamicConfig4 = msg.getDynamicConfig();
        if (dynamicConfig4 != null) {
            z = dynamicConfig4.isAssemble;
        } else {
            z = false;
        }
        super(id, interfaceC1597740rZR, j, i2, i3, 0, 0L, conflictStrategyLIZ, conflictStrategyLIZ2, conflictStrategyLIZ3, z, msg.getHighlightAreaPriorityConfig(), msg);
        this.LJIILIIL = comboStats;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommonTrayPSTopView_<init>_handler");
        this.LJIILJJIL = transmitHandler;
    }
}
