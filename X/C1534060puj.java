package X;

import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitLifecycleListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "to be deleted, do not use this class")
/* renamed from: X.0puj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534060puj implements IPoiPageLynxKitManager {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public HashMap<String, IPoiLynxKitDelegate> LIZIZ = new HashMap<>();
    public Map<String, List<IPoiLynxKitDelegate>> LIZJ = new LinkedHashMap();
    public Map<String, Object> LIZLLL = new LinkedHashMap();

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final Map<String, IPoiLynxKitDelegate> getAllLynxKitDelegate() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final Map<String, List<IPoiLynxKitDelegate>> getEventMap() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final HashMap<String, IPoiLynxKitDelegate> getLynxKitDelegateMap() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final Map<String, Object> getStorageMap() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void release() {
        HashMap<String, IPoiLynxKitDelegate> map = this.LIZIZ;
        if (map != null) {
            Iterator<Map.Entry<String, IPoiLynxKitDelegate>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().destroy();
            }
        }
        HashMap<String, IPoiLynxKitDelegate> map2 = this.LIZIZ;
        if (map2 != null) {
            map2.clear();
        }
        this.LIZIZ = null;
        Map<String, List<IPoiLynxKitDelegate>> map3 = this.LIZJ;
        if (map3 != null) {
            Iterator<Map.Entry<String, List<IPoiLynxKitDelegate>>> it2 = map3.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().clear();
            }
        }
        Map<String, List<IPoiLynxKitDelegate>> map4 = this.LIZJ;
        if (map4 != null) {
            map4.clear();
        }
        this.LIZJ = null;
        String session = this.LIZ;
        Intrinsics.checkNotNullParameter(session, "session");
        C1534090pum.LIZJ.remove(session);
        Map<String, Object> map5 = this.LIZLLL;
        if (map5 != null) {
            map5.clear();
        }
        this.LIZLLL = null;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void setEventMap(Map<String, List<IPoiLynxKitDelegate>> map) {
        this.LIZJ = map;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void setLynxKitDelegateMap(HashMap<String, IPoiLynxKitDelegate> map) {
        this.LIZIZ = map;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void setStorageMap(Map<String, Object> map) {
        this.LIZLLL = map;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void addAllLynxKitDelegate(Map<String, IPoiLynxKitDelegate> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        HashMap<String, IPoiLynxKitDelegate> map = this.LIZIZ;
        if (map != null) {
            map.putAll(delegates);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final Object readData(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Object> map = this.LIZLLL;
        if (map != null) {
            return map.get(key);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void removeLynxKitDelegate(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        HashMap<String, IPoiLynxKitDelegate> map = this.LIZIZ;
        if (map != null) {
            map.remove(id);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void storeAllData(Map<String, Object> dataMap) {
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        Map<String, Object> map = this.LIZLLL;
        if (map != null) {
            map.putAll(dataMap);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final IPoiLynxKitDelegate getLynxKitDelegate(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        HashMap<String, IPoiLynxKitDelegate> map = this.LIZIZ;
        if (map != null) {
            return map.get(id);
        }
        return null;
    }

    public C1534060puj(String session) {
        this.LIZ = session;
        Intrinsics.checkNotNullParameter(session, "session");
        registerDestroyListener(new IPoiLynxKitLifecycleListener() { // from class: X.0pul
            @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitLifecycleListener
            public final void onDestroy(IPoiLynxKitDelegate delegate) {
                Intrinsics.checkNotNullParameter(delegate, "delegate");
                Object key = null;
                for (Map.Entry entry : ((LinkedHashMap) C1534090pum.LIZ).entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue(), delegate)) {
                        key = entry.getKey();
                    }
                }
                if (key != null) {
                    C1534090pum.LIZ.remove(key);
                }
                Iterator it = ((LinkedHashMap) C1534090pum.LIZIZ).entrySet().iterator();
                while (it.hasNext()) {
                    ((List) ((Map.Entry) it.next()).getValue()).remove(delegate);
                }
            }
        });
        C1534090pum.LIZJ.put(session, this);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void registerDestroyListener(final IPoiLynxKitLifecycleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        HashMap<String, IPoiLynxKitDelegate> map = this.LIZIZ;
        if (map != null) {
            for (final Map.Entry<String, IPoiLynxKitDelegate> entry : map.entrySet()) {
                entry.getValue().addLynxViewClient(new IPoiLynxViewClient.Base() { // from class: X.0puk
                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient.Base, com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient
                    public final void onDestroy() {
                        HashMap<String, IPoiLynxKitDelegate> map2 = this.LIZ.LIZIZ;
                        if (map2 != null) {
                            map2.remove(entry.getKey());
                        }
                        Map<String, List<IPoiLynxKitDelegate>> map3 = this.LIZ.LIZJ;
                        if (map3 != null) {
                            Map.Entry<String, IPoiLynxKitDelegate> entry2 = entry;
                            Iterator<Map.Entry<String, List<IPoiLynxKitDelegate>>> it = map3.entrySet().iterator();
                            while (it.hasNext()) {
                                it.next().getValue().remove(entry2.getValue());
                            }
                        }
                        listener.onDestroy(entry.getValue());
                    }
                });
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void addLynxKitDelegate(String id, IPoiLynxKitDelegate delegate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        HashMap<String, IPoiLynxKitDelegate> map = this.LIZIZ;
        if (map != null) {
            map.put(id, delegate);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void storeData(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, Object> map = this.LIZLLL;
        if (map != null) {
            map.put(key, value);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void unregisterEvent(String eventName, IPoiLynxKitDelegate lynxDelegate) {
        List<IPoiLynxKitDelegate> list;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(lynxDelegate, "lynxDelegate");
        Map<String, List<IPoiLynxKitDelegate>> map = this.LIZJ;
        if (map != null && (list = map.get(eventName)) != null) {
            list.remove(lynxDelegate);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void registerEvent(String eventName, IPoiLynxKitDelegate lynxDelegate) {
        List<IPoiLynxKitDelegate> list;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(lynxDelegate, "lynxDelegate");
        Map<String, List<IPoiLynxKitDelegate>> map = this.LIZJ;
        if (map != null && (list = map.get(eventName)) != null) {
            list.add(lynxDelegate);
            return;
        }
        List<IPoiLynxKitDelegate> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(lynxDelegate);
        Map<String, List<IPoiLynxKitDelegate>> map2 = this.LIZJ;
        if (map2 == null) {
            return;
        }
        map2.put(eventName, listMutableListOf);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager
    public final void sendEvent(String eventName, JSONObject jSONObject) {
        List<IPoiLynxKitDelegate> list;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Map<String, List<IPoiLynxKitDelegate>> map = this.LIZJ;
        if (map != null && (list = map.get(eventName)) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((IPoiLynxKitDelegate) it.next()).sendEvent(eventName, jSONObject);
            }
        }
    }
}
