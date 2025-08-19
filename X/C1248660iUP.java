package X;

import androidx.collection.RenamedArrayMap;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.helios.binder.impl.BinderEvent;
import com.bytedance.helios.sdk.utils.GsonUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0iUP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248660iUP implements InterfaceC1247570iSe {
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0", GeckoXAdapter.INVALID_BUCKET_ID, "false", "null", "", "[]", "{}"});
    public InterfaceC1248590iUI LIZ;
    public InterfaceC1248080iTT LIZIZ;

    @Override // X.InterfaceC1247570iSe
    public final String LIZ() {
        return "BinderEvent";
    }

    public static boolean LIZJ(Map.Entry entry) {
        CharSequence charSequence;
        CharSequence charSequence2 = (CharSequence) entry.getKey();
        if (charSequence2 == null || charSequence2.length() == 0 || (charSequence = (CharSequence) entry.getValue()) == null || charSequence.length() == 0) {
            return false;
        }
        List<String> list = LIZJ;
        if (entry.getValue() == null) {
            Intrinsics.throwNpe();
        }
        return !list.contains(r0);
    }

    @Override // X.InterfaceC1247570iSe
    public final void LIZIZ(InterfaceC1247650iSm interfaceC1247650iSm) {
        Object obj;
        InterfaceC1248590iUI interfaceC1248590iUI;
        InterfaceC1248080iTT interfaceC1248080iTT;
        if (interfaceC1247650iSm instanceof BinderEvent) {
            BinderEvent binderEvent = (BinderEvent) interfaceC1247650iSm;
            if (binderEvent.n) {
                C1248670iUQ c1248670iUQ = new C1248670iUQ(binderEvent.a, binderEvent.b, binderEvent.c, binderEvent.d, binderEvent.e, String.valueOf(binderEvent.g), String.valueOf(System.currentTimeMillis()), binderEvent.j, binderEvent.k, binderEvent.i, binderEvent.h, binderEvent.f, C376801Rr.LIZ(binderEvent.l), binderEvent.f7558m, binderEvent.q, 16384);
                RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
                renamedArrayMap.put("EventType", c1248670iUQ.LIZ);
                renamedArrayMap.put("EventSubType", c1248670iUQ.LIZIZ);
                renamedArrayMap.put("EventName", c1248670iUQ.LIZJ);
                renamedArrayMap.put("EventCurrentPage", c1248670iUQ.LIZLLL);
                renamedArrayMap.put("EventPageStack", c1248670iUQ.LJ);
                renamedArrayMap.put("EventStartedTime", c1248670iUQ.LJFF);
                renamedArrayMap.put("EventReportTime", c1248670iUQ.LJI);
                renamedArrayMap.put("Target", c1248670iUQ.LJII);
                renamedArrayMap.put("EventUserRegion", c1248670iUQ.LJIIIZ);
                renamedArrayMap.put("SDKVersion", c1248670iUQ.LJIILJJIL);
                renamedArrayMap.put("ThreadName", c1248670iUQ.LJIIJJI);
                renamedArrayMap.put("monitorScene", c1248670iUQ.LJIIL);
                renamedArrayMap.put("permissionType", c1248670iUQ.LJIILIIL);
                renamedArrayMap.put("SharingData", c1248670iUQ.LJIIIIZZ);
                String str = "true";
                if (c1248670iUQ.LJIILL) {
                    obj = "true";
                } else {
                    obj = "false";
                }
                renamedArrayMap.put("isDowngrade", obj);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : renamedArrayMap.entrySet()) {
                    if (!LIZJ(entry)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    renamedArrayMap.remove(((Map.Entry) it.next()).getKey());
                }
                RenamedArrayMap renamedArrayMap2 = new RenamedArrayMap();
                renamedArrayMap2.put("EventType", c1248670iUQ.LIZ);
                renamedArrayMap2.put("EventSubType", c1248670iUQ.LIZIZ);
                renamedArrayMap2.put("EventName", c1248670iUQ.LIZJ);
                renamedArrayMap2.put("Target", c1248670iUQ.LJII);
                renamedArrayMap2.put("EventUserRegion", c1248670iUQ.LJIIIZ);
                renamedArrayMap2.put("monitorScene", c1248670iUQ.LJIIL);
                renamedArrayMap2.put("permissionType", c1248670iUQ.LJIILIIL);
                if (!c1248670iUQ.LJIILL) {
                    str = "false";
                }
                renamedArrayMap2.put("isDowngrade", str);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : renamedArrayMap2.entrySet()) {
                    if (!LIZJ(entry2)) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                Iterator it2 = linkedHashMap2.entrySet().iterator();
                while (it2.hasNext()) {
                    renamedArrayMap2.remove(((Map.Entry) it2.next()).getKey());
                }
                if (binderEvent.p && (interfaceC1248080iTT = this.LIZIZ) != null) {
                    interfaceC1248080iTT.LIZIZ(c1248670iUQ.LJIIJ, "PnS-" + c1248670iUQ.LJIILIIL, c1248670iUQ.LJIIJJI, renamedArrayMap, renamedArrayMap2);
                }
                if (binderEvent.o && (interfaceC1248590iUI = this.LIZ) != null) {
                    interfaceC1248590iUI.LIZ(new JSONObject(GsonUtils.LIZJ(renamedArrayMap)));
                }
                C1247770iSy.LIZIZ("Helios-Log-Monitor-Ability-Api-Call", "consumeSharingEvent: custom: " + renamedArrayMap);
                C1247770iSy.LIZIZ("Helios-Log-Monitor-Ability-Api-Call", "consumeSharingEvent: filters: " + renamedArrayMap2);
            }
        }
    }
}
