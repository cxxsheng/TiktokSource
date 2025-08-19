package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.aspect.eventCenter.BaseRuntimeContext;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0peV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524000peV extends BaseRuntimeContext {
    public final BaseEventCenter LIZLLL = new BaseEventCenter(new InterfaceC1523980peT() { // from class: X.0pet
        @Override // X.InterfaceC1523980peT
        public final C1524000peV getContainerContext() {
            return this.LIZ;
        }
    });
    public String LJ;
    public Bundle LJFF;
    public Uri LJI;
    public String LJII;
    public String LJIIIIZZ;
    public Map<String, ? extends List<String>> LJIIIZ;
    public Map<String, String> LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public InterfaceC1523310pdO LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;

    @Override // com.bytedance.ies.argus.aspect.eventCenter.BaseRuntimeContext
    public final String LJIIIIZZ() {
        return "container";
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        C03BY.LIZJ("argus_cid", this.LIZIZ, jSONObject);
        C03BY.LIZJ("argus_scene_tag", this.LIZJ, jSONObject);
        C03BY.LIZJ("sec_link_scene", this.LJIILLIIL, jSONObject);
        C03BY.LIZJ("origin_sec_link_scene", this.LJIILL, jSONObject);
        C03BY.LIZIZ("open_container_class", this.LJ, jSONObject);
        C03BY.LIZIZ("container_class", this.LJII, jSONObject);
        C03BY.LIZIZ("router_source", this.LJIIJJI, jSONObject);
        C03BY.LIZIZ("last_ui_page", this.LJIIL, jSONObject);
        C03BY.LIZIZ("intent_extra", String.valueOf(this.LJIIJ), jSONObject);
        C03BY.LIZIZ("biz_scene_tag", this.LJIILIIL, jSONObject);
        return jSONObject;
    }

    @Override // X.AbstractC1524090pee
    public final Object LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -2122195899:
                if (!key.equals("open_container_class")) {
                    return null;
                }
                return this.LJ;
            case -2030165645:
                if (!key.equals("argus_cid")) {
                    return null;
                }
                return this.LIZIZ;
            case -1788819283:
                if (!key.equals("intent_extra")) {
                    return null;
                }
                return this.LJIIJ;
            case -907987551:
                if (!key.equals("schema")) {
                    return null;
                }
                Uri uri = this.LJI;
                if (uri != null) {
                    this.LJIIIIZZ = String.valueOf(uri);
                }
                return this.LJIIIIZZ;
            case -586505145:
                if (!key.equals("schema_query_map")) {
                    return null;
                }
                return this.LJIIIZ;
            case 134106289:
                if (!key.equals("last_ui_page")) {
                    return null;
                }
                return this.LJIIL;
            case 216360540:
                if (!key.equals("argus_scene_tag")) {
                    return null;
                }
                return this.LIZJ;
            case 294466741:
                if (!key.equals("sec_link_scene")) {
                    return null;
                }
                return this.LJIILLIIL;
            case 740176954:
                if (!key.equals("container_class")) {
                    return null;
                }
                return this.LJII;
            case 2004007377:
                if (!key.equals("router_source")) {
                    return null;
                }
                return this.LJIIJJI;
            default:
                return null;
        }
    }

    public final void LJIIJ(Uri uri) {
        List<String> listSplit$default;
        if (uri == null) {
            return;
        }
        if (this.LJIIIZ != null && Intrinsics.areEqual(this.LJI, uri)) {
            return;
        }
        this.LJI = uri;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String query = uri.getQuery();
        if (query != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) query, new String[]{"&"}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : listSplit$default) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                String lowerCase = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) lowerCase, new String[]{"="}, false, 0, 6, (Object) null);
                if (listSplit$default2.size() >= 2) {
                    arrayList.add(new Triple(listSplit$default2.get(0), listSplit$default2.get(1), str));
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Triple triple = (Triple) it.next();
                Object first = triple.getFirst();
                Object second = triple.getSecond();
                triple.getThird();
                Object arrayList2 = linkedHashMap.get(first);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(first, arrayList2);
                }
                ((List) arrayList2).add(second);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), CollectionsKt___CollectionsKt.toList((List) entry.getValue()));
        }
        this.LJIIIZ = linkedHashMap2;
    }

    public final void LJIIIZ(Bundle bundle, String str) {
        if (this.LJIIJ != null) {
            return;
        }
        if (str != null) {
            this.LJII = str;
        }
        HashMap map = new HashMap();
        if (bundle != null) {
            LJIIJJI(bundle, map);
        }
        Bundle bundle2 = this.LJFF;
        if (bundle2 != null) {
            LJIIJJI(bundle2, map);
        }
        this.LJIIJ = MapsKt__MapsKt.toMap(map);
    }

    @Override // X.AbstractC1524090pee
    public final boolean LJFF(Object value, String key) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        int iHashCode = key.hashCode();
        if (iHashCode != -2030165645) {
            if (iHashCode != 216360540) {
                if (iHashCode == 294466741 && key.equals("sec_link_scene") && (value instanceof String) && (str3 = (String) value) != null) {
                    this.LJIILLIIL = str3;
                    if (this.LIZJ == null) {
                        LJII(str3, "container sec_link_scene");
                        return true;
                    }
                    return true;
                }
                return true;
            }
            if (!key.equals("argus_scene_tag") || !(value instanceof String) || (str2 = (String) value) == null) {
                return true;
            }
            LJII(str2, "ttm set");
            return true;
        }
        if (!key.equals("argus_cid") || !(value instanceof String) || (str = (String) value) == null) {
            return true;
        }
        LJI(str, "ttm set");
        return true;
    }

    public final void LJIIJJI(Bundle bundle, Map map) {
        String strValueOf;
        for (String key : bundle.keySet()) {
            try {
                strValueOf = String.valueOf(bundle.get(key));
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                String lowerCase = strValueOf.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                ((HashMap) map).put(key, lowerCase);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ar.aspect.eventCenter.ContainerContext", "paex", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parseExtra key=");
                sb.append(key);
                sb.append(" got error: ");
                sb.append(e);
                C1524950pg2.LIZIZ("TTMStrategy", StringBuilderCache.release(sb), null, 12);
            }
            if (this.LJIIJJI == null && (Intrinsics.areEqual(key, "key_calling_context") || Intrinsics.areEqual(key, "key_d_calling_context"))) {
                this.LJIIJJI = strValueOf;
            } else if (this.LJIIL == null && Intrinsics.areEqual(key, "ui_action_last_page_name_source")) {
                this.LJIIL = strValueOf;
            } else if (Intrinsics.areEqual(key, "argus_cid")) {
                LJI(strValueOf, "parse extra get argus_cid");
            } else if (Intrinsics.areEqual(key, "argus_scene_tag")) {
                this.LJIILIIL = strValueOf;
            }
        }
    }
}
