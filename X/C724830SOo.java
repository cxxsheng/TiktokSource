package X;

import Y.AComparatorS70S0000000_17;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NodeChangeInfo;
import com.bytedance.ies.nle.editor_jni.NodeChangeType;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.NLELinkageChangeType;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.NLETrackSlotLinkageType;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724830SOo extends LogicComponent<InterfaceC723850SKu> implements InterfaceC723850SKu, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final Map<NLETrackSlotLinkageType, AbsNLETrackSlotLinkageConfig> b;
    public final Map<NLETrackSlotLinkageType, AbsNLETrackSlotLinkageConfig> c;
    public NLEModel d;
    public final List<InterfaceC724870SOs> e;
    public final String f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // X.InterfaceC723850SKu
    public final void oG0(C724800SOl factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (((ArrayList) this.e).contains(factory)) {
            return;
        }
        ToolsLogUtil.i(C724880SOt.LIZIZ, "registerFactory");
        ((ArrayList) this.e).add(factory);
    }

    public C724830SOo(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new EnumMap(NLETrackSlotLinkageType.class);
        this.c = new EnumMap(NLETrackSlotLinkageType.class);
        this.e = new ArrayList();
        this.f = "InfiniNLEMainTrackLinkageLogicComponent";
    }

    @Override // X.InterfaceC723850SKu
    public final void Pz(NLEModel modelToBeModified, Set<? extends NLETrackSlotLinkageType> linkageTypes) {
        Intrinsics.checkNotNullParameter(modelToBeModified, "modelToBeModified");
        Intrinsics.checkNotNullParameter(linkageTypes, "linkageTypes");
        ToolsLogUtil.i(C724880SOt.LIZIZ, "buildLinkage");
        this.d = NLEModel.LJJJJ(modelToBeModified.getStage());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (NLETrackSlotLinkageType nLETrackSlotLinkageType : linkageTypes) {
            Object obj = ((EnumMap) this.b).get(nLETrackSlotLinkageType);
            if (obj == null) {
                Iterator it = ((ArrayList) this.e).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    AbsNLETrackSlotLinkageConfig absNLETrackSlotLinkageConfigLIZ = ((InterfaceC724870SOs) it.next()).LIZ(nLETrackSlotLinkageType);
                    if (absNLETrackSlotLinkageConfigLIZ != null) {
                        linkedHashMap.put(nLETrackSlotLinkageType, absNLETrackSlotLinkageConfigLIZ);
                        ((EnumMap) this.b).put((EnumMap) nLETrackSlotLinkageType, (NLETrackSlotLinkageType) absNLETrackSlotLinkageConfigLIZ);
                        break;
                    }
                }
            } else {
                linkedHashMap.put(nLETrackSlotLinkageType, obj);
            }
        }
        ((EnumMap) this.c).clear();
        ((EnumMap) this.c).putAll(linkedHashMap);
    }

    @Override // X.InterfaceC723850SKu
    public final void wT(NLEModel modelModified, String actionName) {
        NLETrack nLETrackLJJJLL;
        int i;
        NLELinkageChangeType nLELinkageChangeType;
        Intrinsics.checkNotNullParameter(modelModified, "modelModified");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        C724880SOt c724880SOt = C724880SOt.LIZIZ;
        ToolsLogUtil.i(c724880SOt, "dispatchMainTrackLinkage");
        NLEModel nLEModel = this.d;
        if (nLEModel != null && (nLETrackLJJJLL = nLEModel.LJJJLL()) != null) {
            NLETrack nLETrackLJJJLL2 = NLEModel.LJJJJ(modelModified).LJJJLL();
            ArrayList arrayListNLEDiffCalculator_diffNLETrackSlot = NLEMediaPublicJniJNI.NLEDiffCalculator_diffNLETrackSlot(nLETrackLJJJLL.LJJLIIJ(), nLETrackLJJJLL2.LJJLIIJ());
            StringBuilder sb = new StringBuilder("Linkage main track modify diff result: ");
            Intrinsics.checkNotNull(arrayListNLEDiffCalculator_diffNLETrackSlot);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListNLEDiffCalculator_diffNLETrackSlot, 10));
            Iterator it = arrayListNLEDiffCalculator_diffNLETrackSlot.iterator();
            while (it.hasNext()) {
                NodeChangeInfo nodeChangeInfo = (NodeChangeInfo) it.next();
                arrayList.add(TuplesKt.to(nodeChangeInfo.LIZJ().getUUID(), nodeChangeInfo.LIZ().name()));
            }
            sb.append(arrayList);
            ToolsLogUtil.d(c724880SOt, sb.toString());
            if (!arrayListNLEDiffCalculator_diffNLETrackSlot.isEmpty()) {
                Intrinsics.checkNotNull(nLETrackLJJJLL2);
                NLEModel nLEModel2 = this.d;
                Intrinsics.checkNotNull(nLEModel2);
                for (Map.Entry entry : ((EnumMap) this.c).entrySet()) {
                    Set<NLETrackSlot> setLJ = ((AbsNLETrackSlotLinkageConfig) entry.getValue()).LJ(nLETrackLJJJLL, nLEModel2);
                    if (!setLJ.isEmpty()) {
                        C724880SOt c724880SOt2 = C724880SOt.LIZIZ;
                        StringBuilder sb2 = new StringBuilder("Track Linkage triggered: config type: ");
                        sb2.append(entry.getKey());
                        sb2.append("\nleader: ");
                        sb2.append(nLETrackLJJJLL2.getUUID());
                        sb2.append("\nfollowers: ");
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLJ, 10));
                        Iterator<T> it2 = setLJ.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((NLENode) it2.next()).getUUID());
                        }
                        sb2.append(arrayList2);
                        ToolsLogUtil.d(c724880SOt2, sb2.toString());
                        ((AbsNLETrackSlotLinkageConfig) entry.getValue()).LIZIZ(nLETrackLJJJLL, nLETrackLJJJLL2, setLJ, nLEModel2);
                    }
                }
            }
            for (NodeChangeInfo nodeChangeInfo2 : CollectionsKt___CollectionsKt.sortedWith(arrayListNLEDiffCalculator_diffNLETrackSlot, new AComparatorS70S0000000_17(0))) {
                NLETrackSlot nLETrackSlotLJJJJL = NLETrackSlot.LJJJJL(nodeChangeInfo2.LIZJ());
                NLETrackSlot nLETrackSlotLJJJJL2 = NLETrackSlot.LJJJJL(nodeChangeInfo2.LIZIZ());
                if (nLETrackSlotLJJJJL != null && nLETrackSlotLJJJJL2 != null) {
                    NodeChangeType nodeChangeTypeLIZ = nodeChangeInfo2.LIZ();
                    if (nodeChangeTypeLIZ != null && (i = C0SMJ.LIZ[nodeChangeTypeLIZ.ordinal()]) != -1) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    nLELinkageChangeType = NLELinkageChangeType.ADD;
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                nLELinkageChangeType = NLELinkageChangeType.UPDATE;
                            }
                        } else {
                            nLELinkageChangeType = NLELinkageChangeType.REMOVE;
                        }
                        NLEModel nLEModel3 = this.d;
                        Intrinsics.checkNotNull(nLEModel3);
                        for (Map.Entry entry2 : ((EnumMap) this.c).entrySet()) {
                            Set<? extends NLETrackSlot> setLIZLLL = ((AbsNLETrackSlotLinkageConfig) entry2.getValue()).LIZLLL(nLEModel3, nLETrackSlotLJJJJL);
                            if (!setLIZLLL.isEmpty()) {
                                C724880SOt c724880SOt3 = C724880SOt.LIZIZ;
                                StringBuilder sb3 = new StringBuilder("Slot Linkage triggered: config type: ");
                                sb3.append(entry2.getKey());
                                sb3.append("\nleader: ");
                                sb3.append(nLETrackSlotLJJJJL2.getUUID());
                                sb3.append("\nfollowers: ");
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZLLL, 10));
                                Iterator it3 = setLIZLLL.iterator();
                                while (it3.hasNext()) {
                                    arrayList3.add(((NLENode) it3.next()).getUUID());
                                }
                                sb3.append(arrayList3);
                                sb3.append("\nleaderChangeType type: ");
                                sb3.append(nLELinkageChangeType.name());
                                ToolsLogUtil.d(c724880SOt3, sb3.toString());
                                ((AbsNLETrackSlotLinkageConfig) entry2.getValue()).LIZJ(nLETrackSlotLJJJJL, nLETrackSlotLJJJJL2, setLIZLLL, nLEModel3, nLELinkageChangeType, actionName);
                            }
                        }
                    } else {
                        throw new IllegalStateException("NLEDiffCalculator change type is null");
                    }
                }
            }
            if (!arrayListNLEDiffCalculator_diffNLETrackSlot.isEmpty()) {
                Iterator it4 = ((EnumMap) this.c).entrySet().iterator();
                while (it4.hasNext()) {
                    ((AbsNLETrackSlotLinkageConfig) ((Map.Entry) it4.next()).getValue()).LIZ();
                }
            }
        }
    }
}
