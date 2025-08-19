package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.exp.EntFromGroupIdOptEnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1697240u9v implements InterfaceC1697150u9m {
    public final String LIZ;
    public final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, String> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, String> LIZLLL = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, String> LJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, String> LJFF = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, String> LJI = new ConcurrentHashMap<>();
    public final String LJII = "last_page_sub_entrance";
    public final C1700320uEt LJIIIIZZ = new C1700320uEt(true);
    public final List<String> LJIIIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "previous_page", "third_enter_from", "sub_enter_from", "third_enter_method", "sub_enter_method", "innerplay_enter_method"});
    public final List<String> LJIIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"from_ce_item_id", "is_barge_in_playlet", "from_group_type", "first_page", "from_group_item_index", "from_group_item_panytype", "from_group_item_succtype", "is_natural_slide", "from_group_material_type", "from_group_content_subtype", "long_video_from_album_id", "from_group_id", "play_video_type", "from_content_id", "from_content_type", "first_page_openway", "first_page_openway_ofday", "sub_entrance", "sub_enter_method", "native_playlet_trigger_reqid", "native_playlet_trigger_cid", "playlet_origin_ad_id", "biz_param"});

    @Override // X.InterfaceC1697150u9m
    public EnterData LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1697150u9m
    public InterfaceC1697150u9m LJFF(InterfaceC1697150u9m newContext) {
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        return newContext;
    }

    @Override // X.InterfaceC1697200u9r
    public InterfaceC1697150u9m LJIIIIZZ() {
        return null;
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJIILL(HashMap errorMap, C1697180u9p mobConfig) {
        Intrinsics.checkNotNullParameter(errorMap, "errorMap");
        Intrinsics.checkNotNullParameter(mobConfig, "mobConfig");
    }

    @Override // X.InterfaceC1697150u9m
    public boolean LJIILLIIL() {
        return this instanceof C1697260u9x;
    }

    @Override // X.InterfaceC1697150u9m
    public InterfaceC1697150u9m LJIJ() {
        return null;
    }

    @Override // X.InterfaceC1697200u9r
    public void LJIJJ(InterfaceC1697150u9m interfaceC1697150u9m) {
    }

    @Override // X.InterfaceC1697150u9m
    public void onBind() {
    }

    @Override // X.InterfaceC1697150u9m
    public void onUnBind() {
    }

    @Override // X.InterfaceC1697150u9m
    public final Map<String, String> LJIIJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1697150u9m
    public final Map<String, String> LJIILIIL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1697150u9m
    public String LJIIZILJ() {
        return key();
    }

    @Override // X.InterfaceC1697150u9m
    public String key() {
        String str = this.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1697150u9m
    public final String LJII() {
        return this.LIZJ.get("playlet_from_group_id");
    }

    @Override // X.InterfaceC1697150u9m
    public final Map<String, String> LJIL() {
        Map<String, String> mapLJIIL = LJIIL(false, false);
        if (mapLJIIL != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : mapLJIIL.entrySet()) {
                if (this.LJIIJ.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
        return null;
    }

    public final Map<String, String> LJJI() {
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ;
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ2 = LJIIIIZZ();
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ3 = LJIIIIZZ();
        Map<String, String> mapLJIIL = null;
        if (interfaceC1697150u9mLJIIIIZZ3 != null) {
            interfaceC1697150u9mLJIIIIZZ = interfaceC1697150u9mLJIIIIZZ3.LJIIIIZZ();
        } else {
            interfaceC1697150u9mLJIIIIZZ = null;
        }
        if (interfaceC1697150u9mLJIIIIZZ2 != null) {
            HashMap map = new HashMap();
            String extraParams = getExtraParams(this.LJII);
            if ((extraParams == null || extraParams.length() == 0) && (this instanceof C1697260u9x)) {
                StringBuilder sb = new StringBuilder(interfaceC1697150u9mLJIIIIZZ2.key());
                if (interfaceC1697150u9mLJIIIIZZ != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('_');
                    sb2.append(interfaceC1697150u9mLJIIIIZZ.key());
                    sb.append(StringBuilderCache.release(sb2));
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                LJIJI("sub_entrance", string);
            }
            Map<String, String> mapLJIIL2 = interfaceC1697150u9mLJIIIIZZ2.LJIIL(false, false);
            if (interfaceC1697150u9mLJIIIIZZ != null) {
                mapLJIIL = interfaceC1697150u9mLJIIIIZZ.LJIIL(false, false);
            }
            if (mapLJIIL2 != null) {
                map.putAll(mapLJIIL2);
            }
            if (mapLJIIL != null) {
                map.putAll(mapLJIIL);
            }
            return map;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1697150u9m
    public final void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ.remove(key);
    }

    @Override // X.InterfaceC1697150u9m
    public final String LJIIIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZLLL.get(key);
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJIILJJIL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZJ.remove(key);
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJIJJLI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJ.remove(key);
    }

    @Override // X.InterfaceC1697150u9m
    public final String getExtraParams(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LJ.get(key);
    }

    public final void LJJIFFI(InterfaceC1697150u9m newContext) {
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        Iterator<T> it = this.LJIIJ.iterator();
        while (it.hasNext()) {
            LJJII(newContext, (String) it.next(), true);
        }
    }

    @Override // X.InterfaceC1697150u9m
    public final String getParams(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(LJJI(), this.LIZLLL), this.LIZIZ).get(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1697150u9m
    public final void LIZIZ(Map<String, String> map) {
        Set<Map.Entry<String, String>> setEntrySet;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                this.LJFF.put(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1697150u9m
    public final void LJ(Map<String, String> map) {
        Set<Map.Entry<String, String>> setEntrySet;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                this.LJI.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public AbstractC1697240u9v(String str) {
        this.LIZ = str;
    }

    public final void LJJIII(InterfaceC1697150u9m newContext) {
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        String strLJIIIZ = LJIIIZ("enter_from");
        String strLJIIIZ2 = newContext.LJIIIZ("previous_page");
        if (strLJIIIZ != null && strLJIIIZ.length() != 0 && strLJIIIZ2 == null) {
            newContext.LIZLLL("previous_page", strLJIIIZ);
        }
        String strRelease = "";
        if (Intrinsics.areEqual(strLJIIIZ, newContext.key()) && Intrinsics.areEqual(strLJIIIZ, "personal_homepage")) {
            newContext.LIZLLL("previous_page", "");
        }
        String strLJIIIZ3 = newContext.LJIIIZ("sub_enter_method");
        String params = getParams("sub_enter_from");
        String params2 = getParams("third_enter_from");
        newContext.LJIIIZ("previous_page");
        if (params != null && params.length() != 0 && (strLJIIIZ3 == null || strLJIIIZ3.length() == 0)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(params);
            if (params2 != null && params2.length() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('_');
                sb2.append(params2);
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            newContext.LIZLLL("sub_enter_method", StringBuilderCache.release(sb));
        }
        newContext.LIZLLL("is_landscape_status", "0");
        LJJIFFI(newContext);
        String params3 = newContext.getParams("is_natural_slide");
        if (params3 == null || params3.length() == 0) {
            newContext.LJIJI("is_natural_slide", "0");
        }
    }

    @Override // X.InterfaceC1697150u9m
    public final void LIZLLL(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZLLL;
        if (str == null) {
            str = "";
        }
        concurrentHashMap.put(key, str);
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJIIJJI(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZJ;
        if (str == null) {
            str = "";
        }
        concurrentHashMap.put(key, str);
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJIJI(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZIZ;
        if (str == null) {
            str = "";
        }
        concurrentHashMap.put(key, str);
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, String> concurrentHashMap = this.LJ;
        if (str == null) {
            str = "";
        }
        concurrentHashMap.put(key, str);
    }

    @Override // X.InterfaceC1697150u9m
    public Map<String, String> LJIIL(boolean z, boolean z2) {
        Map mapEmptyMap;
        Map<String, String> map;
        Map mapEmptyMap2;
        Map<String, String> map2;
        if (!z) {
            Map<String, String> mapLJJI = LJJI();
            if (z2) {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            } else {
                mapEmptyMap2 = this.LIZLLL;
            }
            Map mapPlus = MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(mapLJJI, mapEmptyMap2), this.LIZIZ);
            InterfaceC1697150u9m interfaceC1697150u9mLJIJ = LJIJ();
            if (interfaceC1697150u9mLJIJ == null || (map2 = interfaceC1697150u9mLJIJ.LJIIL(false, false)) == null) {
                map2 = new HashMap<>();
            }
            return MapsKt__MapsKt.plus(mapPlus, map2);
        }
        Map<String, String> mapLJJI2 = LJJI();
        if (z2) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        } else {
            mapEmptyMap = this.LIZLLL;
        }
        Map mapPlus2 = MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(mapLJJI2, mapEmptyMap), this.LIZIZ), this.LIZJ);
        InterfaceC1697150u9m interfaceC1697150u9mLJIJ2 = LJIJ();
        if (interfaceC1697150u9mLJIJ2 == null || (map = interfaceC1697150u9mLJIJ2.LJIIL(false, false)) == null) {
            map = new HashMap<>();
        }
        return MapsKt__MapsKt.plus(mapPlus2, map);
    }

    public final void LJJII(InterfaceC1697150u9m newContext, String key, boolean z) {
        Map<String, Object> initalMap;
        Map<String, Object> initalMap2;
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        Intrinsics.checkNotNullParameter(key, "key");
        String params = getParams(key);
        if (z) {
            if (params == null || params.length() == 0) {
                return;
            }
        } else if (params == null) {
            return;
        }
        Object obj = null;
        if (1 == 0 || params == null) {
            return;
        }
        EnterData enterDataLIZJ = newContext.LIZJ();
        if (enterDataLIZJ != null && (initalMap = enterDataLIZJ.getInitalMap()) != null && initalMap.containsKey(key) && ((Boolean) EntFromGroupIdOptEnable.LIZ.getValue()).booleanValue()) {
            EnterData enterDataLIZJ2 = newContext.LIZJ();
            if (enterDataLIZJ2 != null && (initalMap2 = enterDataLIZJ2.getInitalMap()) != null) {
                obj = initalMap2.get(key);
            }
            newContext.LJIJI(key, String.valueOf(obj));
            return;
        }
        newContext.LJIJI(key, params);
    }
}
