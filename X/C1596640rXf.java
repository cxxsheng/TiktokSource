package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.panel.PanelSetting;
import com.bytedance.android.live.panel.panelobserver.PanelCoverObserver;
import com.bytedance.android.live.panel.panelobserver.PanelObserverType;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.live.room.api.panel.RemoveReason;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596640rXf extends C1627510sLS implements C07YI {
    public final CompositeDisposable b = new CompositeDisposable();
    public final C1596680rXj c = new C1596680rXj();
    public Map<PanelObserverType, InterfaceC1596650rXg> d;

    @Override // X.C07YI
    public final void Lx0(InterfaceC1596740rXp panelListener) {
        Intrinsics.checkNotNullParameter(panelListener, "panelListener");
        PZ0(panelListener, false);
    }

    @Override // X.C07YI
    public final void P40(InterfaceC1596740rXp panelListener) {
        PanelCoverObserver panelCoverObserver;
        InterfaceC1596740rXp interfaceC1596740rXpRemove;
        Intrinsics.checkNotNullParameter(panelListener, "panelListener");
        Map<PanelObserverType, InterfaceC1596650rXg> map = this.d;
        InterfaceC1596650rXg interfaceC1596650rXg = null;
        if (map != null) {
            interfaceC1596650rXg = map.get(PanelObserverType.CoverObserver);
        }
        if ((interfaceC1596650rXg instanceof PanelCoverObserver) && (panelCoverObserver = (PanelCoverObserver) interfaceC1596650rXg) != null) {
            String name = panelListener.getName();
            Map<String, InterfaceC1596740rXp> map2 = panelCoverObserver.LIZ;
            if (map2 != null && (interfaceC1596740rXpRemove = map2.remove(name)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unregisterPanelListener, listenerName = ");
                sb.append(name);
                ALogger.i("PanelCoverObserver", StringBuilderCache.release(sb));
                interfaceC1596740rXpRemove.LIZ(RemoveReason.UnRegister);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unregisterPanelListener, not find listenerName = ");
            sb2.append(name);
            ALogger.i("PanelCoverObserver", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.C07YI
    public final void HO0(PanelName panelName, InterfaceC1484970odY interfaceC1484970odY) {
        Map map;
        Object objRemove;
        Map<PanelObserverType, InterfaceC1596650rXg> map2;
        Map map3;
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        C1596680rXj c1596680rXj = this.c;
        c1596680rXj.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("panelClose, panelName = ");
        sb.append(panelName);
        sb.append(", panelInfoProvider = ");
        sb.append(interfaceC1484970odY);
        ALogger.i("PanelStore", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        if (interfaceC1484970odY == null) {
            Map<PanelName, Map<Integer, InterfaceC1484970odY>> map4 = c1596680rXj.LIZ;
            if (map4 != null && (map3 = (Map) ((LinkedHashMap) map4).get(panelName)) != null) {
                arrayList.addAll(map3.values());
                map3.clear();
            }
        } else {
            Map<PanelName, Map<Integer, InterfaceC1484970odY>> map5 = c1596680rXj.LIZ;
            if (map5 != null && (map = (Map) ((LinkedHashMap) map5).get(panelName)) != null && (objRemove = map.remove(Integer.valueOf(interfaceC1484970odY.getUnionId()))) != null) {
                arrayList.add(objRemove);
            }
        }
        if ((!arrayList.isEmpty()) && (map2 = this.d) != null) {
            Iterator it = ((LinkedHashMap) map2).entrySet().iterator();
            while (it.hasNext()) {
                ((InterfaceC1596650rXg) ((Map.Entry) it.next()).getValue()).LIZ(arrayList);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C07YI
    public final void Nl(PanelName panelName, InterfaceC1484970odY panelInfoProvider) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        Intrinsics.checkNotNullParameter(panelInfoProvider, "panelInfoProvider");
        Lazy lazy = PanelSetting.LIZ;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C1596760rXr.LIZ.getValue().getPanelBlockList());
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || value.isGameRoom() != 1) {
            mutableList.addAll(((C2061707vg) PanelSetting.LIZ.getValue()).LIZJ());
        }
        if (mutableList.contains(panelName.getPanelName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("panel: ");
            sb.append(panelName.getPanelName());
            sb.append(" in panel block list");
            ALogger.i("PanelManager", StringBuilderCache.release(sb));
            return;
        }
        if (panelName == PanelName.UnKnown) {
            ALogger.i("PanelManager", "panelName is UnKnown");
            return;
        }
        C1596680rXj c1596680rXj = this.c;
        c1596680rXj.getClass();
        int unionId = panelInfoProvider.getUnionId();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("panelOpen, panelName = ");
        sb2.append(panelName);
        sb2.append(", panelId = ");
        sb2.append(unionId);
        ALogger.i("PanelStore", StringBuilderCache.release(sb2));
        if (c1596680rXj.LIZ == null) {
            c1596680rXj.LIZ = new LinkedHashMap();
        }
        Map<PanelName, Map<Integer, InterfaceC1484970odY>> map = c1596680rXj.LIZ;
        if (map != 0) {
            Object linkedHashMap = ((LinkedHashMap) map).get(panelName);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                map.put(panelName, linkedHashMap);
            }
            ((Map) linkedHashMap).put(Integer.valueOf(unionId), panelInfoProvider);
        }
        Map<PanelObserverType, InterfaceC1596650rXg> map2 = this.d;
        if (map2 != null) {
            Iterator it = ((LinkedHashMap) map2).entrySet().iterator();
            while (it.hasNext()) {
                ((InterfaceC1596650rXg) ((Map.Entry) it.next()).getValue()).LIZIZ(panelInfoProvider);
            }
        }
    }

    @Override // X.C07YI
    public final void PZ0(InterfaceC1596740rXp panelListener, boolean z) {
        InterfaceC1596650rXg interfaceC1596650rXg;
        PanelCoverObserver panelCoverObserver;
        Map<PanelName, C1596670rXi> map;
        Map<PanelName, C1596670rXi> map2;
        Collection<C1596670rXi> collectionValues;
        Intrinsics.checkNotNullParameter(panelListener, "panelListener");
        Lazy lazy = PanelSetting.LIZ;
        if (C1596760rXr.LIZ.getValue().getListenerBlockList().contains(panelListener.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("panelListener: ");
            sb.append(panelListener.getName());
            sb.append(" in listener block list");
            ALogger.i("PanelManager", StringBuilderCache.release(sb));
            return;
        }
        Map<PanelObserverType, InterfaceC1596650rXg> map3 = this.d;
        Integer numValueOf = null;
        if (map3 != null) {
            interfaceC1596650rXg = (InterfaceC1596650rXg) ((LinkedHashMap) map3).get(PanelObserverType.CoverObserver);
        } else {
            interfaceC1596650rXg = null;
        }
        if ((interfaceC1596650rXg instanceof PanelCoverObserver) && (panelCoverObserver = (PanelCoverObserver) interfaceC1596650rXg) != null) {
            if (panelCoverObserver.LIZ == null) {
                panelCoverObserver.LIZ = new LinkedHashMap();
            }
            String name = panelListener.getName();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("registerPanelListener, listenerName = ");
            sb2.append(name);
            sb2.append(" , sticky = ");
            sb2.append(z);
            sb2.append(" , panels size ");
            Map<PanelName, C1596670rXi> map4 = panelCoverObserver.LIZIZ;
            if (map4 != null) {
                numValueOf = Integer.valueOf(map4.size());
            }
            sb2.append(numValueOf);
            ALogger.i("PanelCoverObserver", StringBuilderCache.release(sb2));
            Map<String, InterfaceC1596740rXp> map5 = panelCoverObserver.LIZ;
            if (map5 != null) {
                map5.put(name, panelListener);
            }
            if (z && (map = panelCoverObserver.LIZIZ) != null && (!map.isEmpty())) {
                Boolean bool = (Boolean) PanelSetting.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(bool, "<get-supportSticky>(...)");
                if (bool.booleanValue() && (map2 = panelCoverObserver.LIZIZ) != null && (collectionValues = ((LinkedHashMap) map2).values()) != null) {
                    for (C1596670rXi c1596670rXi : collectionValues) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onPanelOpen sticky , listener name = ");
                        sb3.append(name);
                        sb3.append(" , panel name = ");
                        sb3.append(c1596670rXi.LIZ);
                        sb3.append(", panel id = ");
                        sb3.append(c1596670rXi.LIZIZ);
                        ALogger.i("PanelCoverObserver", StringBuilderCache.release(sb3));
                        panelListener.LJ(c1596670rXi);
                    }
                }
            }
        }
    }
}
