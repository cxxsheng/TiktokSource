package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.uicomponent.UIComponentHideResource;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.uicomponent.UIComponentShowResult;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.uicomponent.UIComponentState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ue1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C781260Ue1 implements InterfaceC781700Uej {
    public int LIZJ;
    public final Map<String, Map<String, C781280Ue3>> LIZ = new LinkedHashMap();
    public final C1021803sL LIZIZ = new InterfaceC781290Ue4() { // from class: X.03sL
        @Override // X.InterfaceC781290Ue4
        public final int LIZ() {
            return 1;
        }

        @Override // X.InterfaceC781290Ue4
        public final Set<String> LIZIZ() {
            return SetsKt__SetsKt.setOf((Object[]) new String[]{"dialog", "bubble"});
        }

        @Override // X.InterfaceC781290Ue4
        public final Set<String> LIZJ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (Intrinsics.areEqual(type, "dialog")) {
                return SetsKt__SetsJVMKt.setOf("dialog");
            }
            if (Intrinsics.areEqual(type, "bubble")) {
                return SetsKt__SetsKt.setOf((Object[]) new String[]{"dialog", "bubble"});
            }
            return SetsKt__SetsKt.emptySet();
        }
    };
    public final ArrayList<String> LIZLLL = new ArrayList<>();

    public InterfaceC781290Ue4 LJFF() {
        return this.LIZIZ;
    }

    public boolean LJI(String type) {
        Collection collectionValues;
        Intrinsics.checkNotNullParameter(type, "type");
        Map map = (Map) ((LinkedHashMap) this.LIZ).get(type);
        if (map == null || (collectionValues = map.values()) == null || collectionValues.isEmpty()) {
            return false;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((C781280Ue3) it.next()).LIZJ == UIComponentState.SHOW) {
                return true;
            }
        }
        return false;
    }

    public final List<String> LJ(UIComponentState uIComponentState) {
        Collection collectionValues = ((LinkedHashMap) this.LIZ).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((Map) it.next()).values());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((C781280Ue3) next).LIZJ == uIComponentState) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((C781280Ue3) it3.next()).LIZ);
        }
        return CollectionsKt___CollectionsKt.toList(arrayList3);
    }

    @Override // X.InterfaceC781700Uej
    public void LIZ(String type, String id) {
        C781280Ue3 c781280Ue3;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id, "id");
        Map map = (Map) ((LinkedHashMap) this.LIZ).get(type);
        if (map != null && (c781280Ue3 = (C781280Ue3) map.get(id)) != null) {
            UIComponentState uIComponentState = UIComponentState.HIDE;
            Intrinsics.checkNotNullParameter(uIComponentState, "<set-?>");
            c781280Ue3.LIZJ = uIComponentState;
        }
        C781240Udz.LIZJ(type, id, UIComponentHideResource.NORMAL);
    }

    @Override // X.InterfaceC781700Uej
    public void LIZJ(Boolean bool, String type, String id) {
        boolean z;
        Map map;
        C781280Ue3 c781280Ue3;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id, "id");
        C781280Ue3 c781280Ue32 = new C781280Ue3(id, type, UIComponentState.SHOW, false);
        if (!this.LIZ.containsKey(type)) {
            this.LIZ.put(type, new LinkedHashMap());
        }
        if (this.LIZ.containsKey(type) && (map = (Map) ((LinkedHashMap) this.LIZ).get(type)) != null && (c781280Ue3 = (C781280Ue3) map.get(id)) != null && c781280Ue3.LIZLLL) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE) || z) {
            this.LIZLLL.add(id);
            this.LIZJ++;
        }
        Map map2 = (Map) ((LinkedHashMap) this.LIZ).get(type);
        if (map2 != null) {
            map2.put(id, c781280Ue32);
        }
        C1002310c54.LIZJ("atomic_ui_component_action", MapsKt__MapsKt.mapOf(TuplesKt.to("component_type", type), TuplesKt.to("component_id", id), TuplesKt.to("action", "show"), TuplesKt.to("result", ProfileManager.VERSION)));
    }

    @Override // X.InterfaceC781700Uej
    public final boolean LIZIZ(String type, String id, Set<String> set, Boolean bool) {
        Set<String> setLIZJ = set;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id, "id");
        if (TextUtils.isEmpty(type)) {
            return false;
        }
        if (setLIZJ == null) {
            setLIZJ = LJFF().LIZJ(type);
        }
        Boolean bool2 = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(bool, bool2);
        if (!LIZLLL(type, id, setLIZJ, Boolean.valueOf(zAreEqual), bool2).LIZ) {
            return false;
        }
        final C781280Ue3 c781280Ue3 = new C781280Ue3(id, type, UIComponentState.REQUEST_SHOW, zAreEqual);
        if (!this.LIZ.containsKey(type)) {
            this.LIZ.put(type, new LinkedHashMap());
        }
        Map map = (Map) ((LinkedHashMap) this.LIZ).get(type);
        if (map != null) {
            map.put(id, c781280Ue3);
        }
        C783450UhY.LIZJ.postDelayed(new Runnable() { // from class: X.0Ue2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C781280Ue3 c781280Ue32;
                Map map2 = (Map) ((LinkedHashMap) this.a.LIZ).get(c781280Ue3.LIZIZ);
                if (map2 != null && (c781280Ue32 = (C781280Ue3) map2.get(c781280Ue3.LIZ)) != null) {
                    C781280Ue3 c781280Ue33 = c781280Ue3;
                    C781260Ue1 c781260Ue1 = this.a;
                    if (c781280Ue32.LIZJ == UIComponentState.REQUEST_SHOW && Intrinsics.areEqual(c781280Ue32, c781280Ue33)) {
                        C781240Udz.LIZJ(c781280Ue32.LIZIZ, c781280Ue32.LIZ, UIComponentHideResource.FROM_OVERTIME);
                        c781260Ue1.LIZ(c781280Ue32.LIZIZ, c781280Ue32.LIZ);
                    }
                }
            }
        }, 2000L);
        return true;
    }

    @Override // X.InterfaceC781700Uej
    public C781300Ue5 LIZLLL(String type, String str, Set<String> set, Boolean bool, Boolean bool2) {
        Collection collectionValues;
        Intrinsics.checkNotNullParameter(type, "type");
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool3) && this.LIZJ >= LJFF().LIZ()) {
            C781240Udz.LIZ(type, str, bool2, UIComponentShowResult.FAILED_BY_COLD_LIMIT, null, this.LIZLLL.toString());
            return new C781300Ue5(false, null, null, bool3, null, null, 54);
        }
        if (set == null) {
            set = LJFF().LIZJ(type);
        }
        for (String type2 : set) {
            String str2 = null;
            if (LJI(type2)) {
                List<String> listLJ = LJ(UIComponentState.SHOW);
                C781240Udz.LIZ(type, str, bool2, UIComponentShowResult.FAILED_BY_AVOID_COMPONENT, type, listLJ.toString());
                if (!listLJ.isEmpty()) {
                    str2 = listLJ.get(0);
                }
                return new C781300Ue5(false, str2, type, null, null, null, 56);
            }
            if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                Intrinsics.checkNotNullParameter(type2, "type");
                Map map = (Map) ((LinkedHashMap) this.LIZ).get(type2);
                if (map != null && (collectionValues = map.values()) != null && !collectionValues.isEmpty()) {
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        if (((C781280Ue3) it.next()).LIZJ == UIComponentState.REQUEST_SHOW) {
                            List<String> listLJ2 = LJ(UIComponentState.REQUEST_SHOW);
                            C781240Udz.LIZ(type, str, bool2, UIComponentShowResult.FAILED_BY_AVOID_COMPONENT, type, listLJ2.toString());
                            if (!listLJ2.isEmpty()) {
                                str2 = listLJ2.get(0);
                            }
                            return new C781300Ue5(false, str2, type, null, null, null, 56);
                        }
                    }
                }
            }
        }
        C781240Udz.LIZ(type, str, bool2, UIComponentShowResult.SUCCESS, null, null);
        return new C781300Ue5(true, null, null, null, null, null, 62);
    }
}
