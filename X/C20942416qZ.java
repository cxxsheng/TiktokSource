package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16qZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20942416qZ {
    public final InterfaceC20901816k1 LIZ;
    public final List<C20944116qq> LIZIZ = new ArrayList();
    public boolean LIZJ;
    public int LIZLLL;

    public final int LIZLLL() {
        C20876516fw c20876516fwD1;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20876516fwD1 = interfaceC20901816k1.d1()) != null) {
            return c20876516fwD1.i;
        }
        return 0;
    }

    public final InterfaceC20923716nY LJFF() {
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 == null || (interfaceC20862716diLJJZZIII = interfaceC20901816k1.LJJZZIII()) == null) {
            return null;
        }
        return interfaceC20862716diLJJZZIII.LJLJLJ();
    }

    public final long LJ() {
        C20880916ge c20880916geLLLLZLL;
        IRoom iRoomLIZ;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null && (iRoomLIZ = c20880916geLLLLZLL.LIZ()) != null) {
            return iRoomLIZ.getId();
        }
        return 0L;
    }

    public C20942416qZ(InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20901816k1;
    }

    public final C20944116qq LIZJ(String bindID) {
        Intrinsics.checkNotNullParameter(bindID, "bindID");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            C20944116qq c20944116qq = (C20944116qq) it.next();
            if (Intrinsics.areEqual(c20944116qq.LJI, bindID) && bindID.length() > 0) {
                return c20944116qq;
            }
        }
        return null;
    }

    public final C20944116qq LJI(String newFrame) throws JSONException {
        String self;
        C20903816kL c20903816kLN;
        C20893516ig c20893516igU2;
        C20939316q4 c20939316q4X1;
        C20944116qq c20944116qq = null;
        if (((ArrayList) this.LIZIZ).isEmpty()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            C20944116qq c20944116qq2 = (C20944116qq) it.next();
            long j = jCurrentTimeMillis - c20944116qq2.LIZJ;
            C20892416iV.LIZ.getClass();
            if (j > ((Number) C20892416iV.LJ.getValue(r6, C20892416iV.LIZIZ[2])).intValue()) {
                it.remove();
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("connect_build_role", c20944116qq2.LIZIZ.LIZIZ);
                    jSONObject.put("connection_id", c20944116qq2.LIZLLL);
                    jSONObject.put("from_status", !c20944116qq2.LJ ? 1 : 0);
                    jSONObject.put("opposite_status", !c20944116qq2.LJFF ? 1 : 0);
                    StringBuilder sb = new StringBuilder("[");
                    for (String str : c20944116qq2.LJIIIZ) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        sb.append(str);
                        if (i != c20944116qq2.LJIIIZ.size() - 1) {
                            sb.append(", ");
                        }
                        i = i2;
                    }
                    sb.append("]");
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    jSONObject.put("frame_info", string);
                    c20939316q4X1.LJJIFFI(c20944116qq2.LIZIZ.LIZIZ, "multi_anchor_invalid_connect", null, jSONObject, null, null);
                }
                this.LIZLLL++;
            }
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 == null || (c20893516igU2 = interfaceC20901816k12.u2()) == null || (self = c20893516igU2.LIZJ()) == null) {
            InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
            if (interfaceC20901816k13 != null && (c20903816kLN = interfaceC20901816k13.N()) != null) {
                self = c20903816kLN.LJ();
            } else {
                self = "";
            }
        }
        Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
        while (it2.hasNext()) {
            C20944116qq c20944116qq3 = (C20944116qq) it2.next();
            c20944116qq3.getClass();
            Intrinsics.checkNotNullParameter(self, "self");
            c20944116qq3.LJIIIZ.remove(self);
        }
        Iterator it3 = CollectionsKt___CollectionsKt.reversed(this.LIZIZ).iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            C20944116qq c20944116qq4 = (C20944116qq) it3.next();
            c20944116qq4.getClass();
            Intrinsics.checkNotNullParameter(newFrame, "newFrame");
            for (String str2 : c20944116qq4.LJIIIZ) {
                Intrinsics.checkNotNullExpressionValue(str2, "next(...)");
                if (Intrinsics.areEqual(str2, newFrame)) {
                    c20944116qq4.LJIIIZ.remove(str2);
                    c20944116qq4.LJIIIIZZ++;
                    c20944116qq = c20944116qq4;
                    if (!(!c20944116qq.LJIIIZ.isEmpty())) {
                        ((ArrayList) this.LIZIZ).remove(c20944116qq);
                    }
                }
            }
        }
        return c20944116qq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C20944116qq c20944116qq, List<C20991716yW> list) {
        String strLLIFFJFJJ;
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        C20880916ge c20880916geLLLLZLL;
        IRoom iRoomLIZ;
        String strLLJJIJI;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C20991716yW) it.next()).LIZ);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (c20944116qq.LJIIIZ.contains(str)) {
                LJI(str);
                JSONObject jSONObject = new JSONObject();
                C20881316gi.LIZIZ(jSONObject, "is_first_frame_optimize", C20940616qH.LIZ(this.LIZ) ? 1 : 0);
                C20881316gi.LIZLLL(jSONObject, "frame_uid", str);
                C20881316gi.LIZIZ(jSONObject, "is_pk_to_multi", c20944116qq.LJII ? 1 : 0);
                C20881316gi.LIZLLL(jSONObject, "connection_id", c20944116qq.LIZLLL);
                C20881316gi.LIZIZ(jSONObject, "connect_build_role", c20944116qq.LIZIZ.LIZIZ);
                C20881316gi.LIZIZ(jSONObject, "first_frame_index", c20944116qq.LJIIIIZZ);
                C20881316gi.LIZJ(jSONObject, "first_frame_duration", System.currentTimeMillis() - c20944116qq.LIZJ);
                C20881316gi.LIZIZ(jSONObject, "connect_build_success", (!c20944116qq.LJIIIZ.isEmpty() ? 1 : 0) ^ 1);
                C20881316gi.LIZIZ(jSONObject, "from_status", !c20944116qq.LJ ? 1 : 0);
                C20881316gi.LIZIZ(jSONObject, "opposite_status", !c20944116qq.LJFF ? 1 : 0);
                C20881316gi.LIZIZ(jSONObject, "wait_frame_total_count", c20944116qq.LJIIJ);
                C20881316gi.LIZIZ(jSONObject, "is_not_match_connect", 0);
                InterfaceC20923716nY interfaceC20923716nYLJFF = LJFF();
                String str2 = "";
                if (interfaceC20923716nYLJFF == null || (strLLIFFJFJJ = interfaceC20923716nYLJFF.LLIFFJFJJ()) == null) {
                    strLLIFFJFJJ = "";
                }
                C20881316gi.LIZLLL(jSONObject, "channel_id", strLLIFFJFJJ);
                C20881316gi.LIZLLL(jSONObject, "event_session_id", strLLIFFJFJJ);
                InterfaceC20923716nY interfaceC20923716nYLJFF2 = LJFF();
                if (interfaceC20923716nYLJFF2 != null && (strLLJJIJI = interfaceC20923716nYLJFF2.LLJJIJI()) != null) {
                    str2 = strLLJJIJI;
                }
                C20881316gi.LIZLLL(jSONObject, "linker_session_id", str2);
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null && (iRoomLIZ = c20880916geLLLLZLL.LIZ()) != null && C20946316rC.LIZ(iRoomLIZ)) {
                    C20881316gi.LIZLLL(jSONObject, "room_id", iRoomLIZ.getIdStr());
                    C20881316gi.LIZLLL(jSONObject, "anchor_id", String.valueOf(C1639270seQ.LIZ(iRoomLIZ.getOwner())));
                }
                InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
                if (interfaceC20901816k12 != null && (interfaceC20920216mzLJZ = interfaceC20901816k12.LJZ()) != null && (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
                    C20881316gi.LIZLLL(jSONObject, "connect_state", abstractC20956016sl.toString());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report frame has rendered ");
                sb.append(jSONObject);
                C21223317um.LIZLLL("ttlive_anchor_connect", StringBuilderCache.release(sb));
                HashMap map = new HashMap();
                map.put("business_api_name", "frame_has_rendered");
                map.put("android_event_key", "frame_has_rendered");
                InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
                if (interfaceC20901816k13 != null && (interfaceC20945216r1LLFII = interfaceC20901816k13.LLFII()) != null) {
                    interfaceC20945216r1LLFII.LJ("ttlive_multilinker_business_api_call", LiveTracingMonitorKt.EventModule.MULTI_LINKER, 0, "", map, jSONObject);
                }
            }
        }
    }

    public final Map<String, Object> LIZIZ(String linkId, Map<String, ? extends Object> common) throws JSONException {
        C20902216k5 c20902216k5A2;
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        Intrinsics.checkNotNullParameter(common, "common");
        if (!C20892416iV.LIZ.LIZ()) {
            return common;
        }
        C20944116qq c20944116qqLJI = LJI(linkId);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((HashMap) common).entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        if (c20944116qqLJI != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            linkedHashMap.put("is_pk_to_multi", Integer.valueOf(c20944116qqLJI.LJII ? 1 : 0));
            linkedHashMap.put("connection_id", c20944116qqLJI.LIZLLL);
            linkedHashMap.put("connect_build_role", Integer.valueOf(c20944116qqLJI.LIZIZ.LIZIZ));
            linkedHashMap.put("first_frame_index", Integer.valueOf(c20944116qqLJI.LJIIIIZZ));
            linkedHashMap.put("first_frame_duration", Long.valueOf(jCurrentTimeMillis - c20944116qqLJI.LIZJ));
            linkedHashMap.put("connect_build_success", Integer.valueOf((!c20944116qqLJI.LJIIIZ.isEmpty() ? 1 : 0) ^ 1));
            linkedHashMap.put("from_status", Integer.valueOf(!c20944116qqLJI.LJ ? 1 : 0));
            linkedHashMap.put("opposite_status", Integer.valueOf(!c20944116qqLJI.LJFF ? 1 : 0));
            linkedHashMap.put("wait_frame_total_count", Integer.valueOf(c20944116qqLJI.LJIIJ));
            linkedHashMap.put("is_not_match_connect", 0);
        } else {
            linkedHashMap.put("is_not_match_connect", 1);
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
            if (interfaceC20901816k1 == null || (c20902216k5A2 = interfaceC20901816k1.A2()) == null || !c20902216k5A2.LJFF()) {
                linkedHashMap.put("is_pk_to_multi", Integer.valueOf(this.LIZJ ? 1 : 0));
            }
        }
        if (Intrinsics.areEqual(linkedHashMap.get("connect_build_success"), (Object) 1)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("logFilter firstVideoFrameRender ");
            sb.append(linkId);
            sb.append(' ');
            sb.append(c20944116qqLJI);
            sb.append(' ');
            sb.append(linkedHashMap);
            C21223317um.LIZLLL("ttlive_anchor_connect", StringBuilderCache.release(sb));
        }
        return linkedHashMap;
    }
}
