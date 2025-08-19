package com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust;

import X.C061G;
import X.C1587380rIj;
import X.C1593280rSF;
import X.C1593310rSI;
import X.C1593340rSL;
import X.C1593350rSM;
import X.C1593380rSP;
import X.C1593530rSe;
import X.C1593730rSy;
import X.C1593740rSz;
import X.C1598090ra0;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1587280rIZ;
import X.InterfaceC1593290rSG;
import X.InterfaceC1593330rSK;
import X.InterfaceC1593360rSN;
import X.InterfaceC1593370rSO;
import X.InterfaceC1593390rSQ;
import X.InterfaceC1593410rSS;
import X.InterfaceC1593430rSU;
import X.InterfaceC1702506eq;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.commonui.LIVE_COMMUNITY_FOLD_FIX_CONFIG;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.InteractivityContext;
import com.bytedance.android.livesdk.interactivity.api.monitor.PublicScreenTraceMonitor;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdk.interactivity.common.adjuster.logical.CommentLpHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class TextMessageAdjuster implements InterfaceC1587280rIZ {
    public final C1593280rSF a;
    public final LiveRoomEnvStateHolder b;

    @Override // X.InterfaceC1587280rIZ
    public final void LJIJJ() {
        LJJJIL();
        LJJJI();
    }

    @Override // X.InterfaceC1587330rIe
    public final void unloadModel() {
        this.b.unloadModel();
    }

    @Override // X.InterfaceC1587280rIZ
    public final void LJJJI() {
        InterfaceC1593390rSQ interfaceC1593390rSQ;
        Object next;
        boolean z;
        C1593280rSF c1593280rSF = this.a;
        c1593280rSF.getClass();
        C1587380rIj.LIZ.LIZJ("start process width change");
        if (PadConfigUtils.LIZJ()) {
            interfaceC1593390rSQ = C1593730rSy.LIZ;
        } else {
            interfaceC1593390rSQ = C1593740rSz.LIZ;
        }
        LiveRoomEnvStateHolder liveRoomEnvStateHolder = c1593280rSF.LIZ;
        List<InterfaceC1593370rSO> listLIZIZ = interfaceC1593390rSQ.LIZIZ(liveRoomEnvStateHolder, liveRoomEnvStateHolder);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        for (InterfaceC1593370rSO interfaceC1593370rSO : listLIZIZ) {
            C1587380rIj c1587380rIj = C1587380rIj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("find proper width strategy ");
            sb.append(interfaceC1593370rSO.LIZLLL());
            c1587380rIj.LIZJ(StringBuilderCache.release(sb));
            c1593280rSF.LIZLLL.getWidth();
            c1593280rSF.LIZLLL.LIZJ();
            C1593350rSM c1593350rSMLIZIZ = interfaceC1593370rSO.LIZIZ(c1593280rSF.LIZIZ, c1593280rSF.LIZJ, c1593280rSF.LIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getwidth info ");
            sb2.append(c1593350rSMLIZIZ);
            c1587380rIj.LIZJ(StringBuilderCache.release(sb2));
            arrayList.add(new Pair(c1593350rSMLIZIZ, interfaceC1593370rSO));
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int i = ((C1593350rSM) ((Pair) next).getFirst()).LIZJ;
                do {
                    Object next2 = it.next();
                    int i2 = ((C1593350rSM) ((Pair) next2).getFirst()).LIZJ;
                    if (i < i2) {
                        next = next2;
                        i = i2;
                    }
                } while (it.hasNext());
            }
        }
        Pair pair = (Pair) next;
        if (pair != null) {
            C1593350rSM c1593350rSM = (C1593350rSM) pair.getFirst();
            String strLIZLLL = ((InterfaceC1593410rSS) pair.getSecond()).LIZLLL();
            int i3 = c1593350rSM.LIZIZ;
            if (i3 != -10086) {
                c1593280rSF.LIZLLL.LJII(i3);
            }
            int i4 = c1593350rSM.LIZJ;
            if (i4 != -10086) {
                c1593280rSF.LIZLLL.LJFF(i4);
            }
            int i5 = c1593350rSM.LIZ;
            if (i5 != -10086) {
                c1593280rSF.LIZLLL.setWidth(i5);
                RxBus.LIZJ().LIZ(new Object() { // from class: X.0rST
                });
            }
            c1593280rSF.LIZLLL.LJ();
            C1593530rSe.A.getClass();
            C1593530rSe c1593530rSeLIZ = C061G.LIZ();
            if (c1593530rSeLIZ != null) {
                ((InterfaceC1162304Zu) c1593530rSeLIZ.v.LIZ(c1593530rSeLIZ, C1593530rSe.B[20])).setValue(Integer.valueOf(c1593280rSF.LIZLLL.LIZ()));
                c1593530rSeLIZ.il1().setValue(Integer.valueOf(c1593280rSF.LIZLLL.LIZJ()));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("leftMargin:");
            sb3.append(c1593350rSM.LIZIZ);
            sb3.append(",rightMargin:");
            sb3.append(c1593350rSM.LIZJ);
            PublicScreenTraceMonitor.LJFF(strLIZLLL, Boolean.TRUE, Boolean.FALSE, PublicScreenTraceMonitor.AdjustStep.RESULT, StringBuilderCache.release(sb3));
            C1587380rIj c1587380rIj2 = C1587380rIj.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("right margin: ");
            sb4.append(c1593350rSM.LIZJ);
            sb4.append(", width: ");
            sb4.append(c1593350rSM.LIZ);
            c1587380rIj2.LIZ(StringBuilderCache.release(sb4));
            int iLIZJ = c1593280rSF.LIZLLL.LIZJ();
            C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
            if (c1593530rSeLIZ2 != null && !c1593530rSeLIZ2.isCleared()) {
                InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) c1593530rSeLIZ2.z.LIZ(c1593530rSeLIZ2, C1593530rSe.B[24]);
                if (!PadConfigUtils.LIZJ() && iLIZJ >= C1593280rSF.LJFF) {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC1162304Zu.setValue(Boolean.valueOf(z));
            }
        }
    }

    @Override // X.InterfaceC1587280rIZ
    public final void LJJJIL() {
        InterfaceC1593390rSQ interfaceC1593390rSQ;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtDl1;
        C1593280rSF c1593280rSF = this.a;
        c1593280rSF.getClass();
        C1587380rIj.LIZ.LIZJ("start process height intercept");
        InterfaceC1593330rSK.LIZ.getClass();
        Object next = null;
        Object obj = null;
        for (Object obj2 : ((HashMap) C1593340rSL.LIZIZ).entrySet()) {
            if (((InterfaceC1593330rSK) ((Map.Entry) obj2).getValue()).LIZJ(c1593280rSF.LIZ) && !c1593280rSF.LIZJ.isCompoundScene()) {
                obj = obj2;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            if (new SettingKey<Boolean>() { // from class: X.082O
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                C1593530rSe.A.getClass();
                C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                if (c1593530rSeLIZ != null && (interfaceC1162204ZtDl1 = c1593530rSeLIZ.dl1()) != null) {
                    interfaceC1162204ZtDl1.setValue(CommentLpHelper.LJFF);
                }
            }
            c1593280rSF.LIZ(((InterfaceC1593330rSK) entry.getValue()).LIZ(c1593280rSF.LIZLLL.getHeight(), c1593280rSF.LIZLLL.getBottomMargin(), c1593280rSF.LIZIZ, c1593280rSF.LIZJ, c1593280rSF.LIZ), ((InterfaceC1593410rSS) entry.getValue()).LIZLLL(), true);
            C1587380rIj c1587380rIj = C1587380rIj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercepted by ");
            sb.append(((InterfaceC1593410rSS) entry.getValue()).LIZLLL());
            c1587380rIj.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        C1587380rIj.LIZ.LIZJ("start process height change");
        if (PadConfigUtils.LIZJ()) {
            interfaceC1593390rSQ = C1593730rSy.LIZ;
        } else {
            interfaceC1593390rSQ = C1593740rSz.LIZ;
        }
        LiveRoomEnvStateHolder liveRoomEnvStateHolder = c1593280rSF.LIZ;
        List<InterfaceC1593360rSN> listLIZ = interfaceC1593390rSQ.LIZ(liveRoomEnvStateHolder, liveRoomEnvStateHolder);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        for (InterfaceC1593360rSN interfaceC1593360rSN : listLIZ) {
            C1593310rSI c1593310rSILIZ = interfaceC1593360rSN.LIZ(c1593280rSF.LIZLLL.getHeight(), c1593280rSF.LIZLLL.getBottomMargin(), c1593280rSF.LIZIZ, c1593280rSF.LIZJ, c1593280rSF.LIZ);
            C1587380rIj c1587380rIj2 = C1587380rIj.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("find proper height strategy ");
            sb2.append(interfaceC1593360rSN.LIZLLL());
            c1587380rIj2.LIZJ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getHeightInfo: ");
            sb3.append(c1593310rSILIZ);
            c1587380rIj2.LIZJ(StringBuilderCache.release(sb3));
            arrayList.add(new Pair(c1593310rSILIZ, interfaceC1593360rSN));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next2 = it.next();
            Pair pair = (Pair) next2;
            if (LIVE_COMMUNITY_FOLD_FIX_CONFIG.INSTANCE.getValue().getEnableInteractivity() && C1593380rSP.LIZ.getValue().LIZ && ((C1593310rSI) pair.getFirst()).LIZ < C1593280rSF.LJI) {
                C1587380rIj.LIZ.LIZIZ((C1593310rSI) pair.getFirst(), c1593280rSF.LIZJ, ((InterfaceC1593410rSS) pair.getSecond()).LIZLLL());
                PublicScreenTraceMonitor.LJFF(((InterfaceC1593410rSS) pair.getSecond()).LIZLLL(), Boolean.FALSE, Boolean.TRUE, PublicScreenTraceMonitor.AdjustStep.DROP, ((C1593310rSI) pair.getFirst()).toString());
            } else {
                arrayList2.add(next2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int i = ((C1593310rSI) ((Pair) next).getFirst()).LIZ;
                do {
                    Object next3 = it2.next();
                    int i2 = ((C1593310rSI) ((Pair) next3).getFirst()).LIZ;
                    if (i > i2) {
                        next = next3;
                        i = i2;
                    }
                } while (it2.hasNext());
            }
        }
        Pair pair2 = (Pair) next;
        if (pair2 == null) {
            return;
        }
        c1593280rSF.LIZ((C1593310rSI) pair2.getFirst(), ((InterfaceC1593410rSS) pair2.getSecond()).LIZLLL(), false);
    }

    @Override // X.InterfaceC1587330rIe
    public final void LJJJJJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b.LJJJJJ(dataCenter);
    }

    public TextMessageAdjuster(DataCenter dataCenter, RoomContext roomDataContext, InterfaceC1593430rSU iInteractUIContext, InterfaceC1593290rSG publicScreenContainer) {
        InteractivityContext interactivityContext;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomDataContext, "roomDataContext");
        Intrinsics.checkNotNullParameter(iInteractUIContext, "iInteractUIContext");
        Intrinsics.checkNotNullParameter(publicScreenContainer, "publicScreenContainer");
        LiveRoomEnvStateHolder liveRoomEnvStateHolder = new LiveRoomEnvStateHolder(dataCenter, roomDataContext, iInteractUIContext);
        this.b = liveRoomEnvStateHolder;
        this.a = new C1593280rSF(liveRoomEnvStateHolder, iInteractUIContext, DataCenterExtensionsKt.room(dataCenter), publicScreenContainer, roomDataContext);
        ViewModel value = roomDataContext.Sl1().getValue();
        if ((value instanceof InteractivityContext) && (interactivityContext = (InteractivityContext) value) != null) {
            C951570alE c951570alE = interactivityContext.V0;
            KProperty<?>[] kPropertyArr = InteractivityContext.v1;
            if (((InterfaceC1702506eq) c951570alE.LIZ(interactivityContext, kPropertyArr[14])).getValue() == null) {
                ((InterfaceC1702506eq) interactivityContext.V0.LIZ(interactivityContext, kPropertyArr[14])).LIZJ(new ALambdaS863S0100000_32(this, 256));
            }
        }
    }
}
