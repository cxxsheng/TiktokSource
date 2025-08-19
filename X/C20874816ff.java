package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreAnchorInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.16ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20874816ff {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;

    public final String LIZ() {
        Object objLJ;
        C17G4 roomContext;
        C20880916ge c20880916geLLLLZLL;
        C20875616fn c20875616fnI2;
        InterfaceC1162704Zy<Map<String, IProfitInteractionScoreAnchorInfo>> interfaceC1162704ZyFl1;
        Map<String, IProfitInteractionScoreAnchorInfo> value;
        C17G4 roomContext2;
        IRoomBase iRoomBaseSF0;
        IBaseUser owner;
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
        ArrayList arrayList = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        if (interfaceC1487320ohL == null || (roomContext2 = interfaceC1487320ohL.getRoomContext()) == null || (iRoomBaseSF0 = roomContext2.sF0()) == null || (owner = iRoomBaseSF0.getOwner()) == null || (objLJ = owner.getIdString()) == null) {
            InterfaceC1487320ohL interfaceC1487320ohL2 = this.LIZ;
            if (interfaceC1487320ohL2 != null && (roomContext = interfaceC1487320ohL2.getRoomContext()) != null && roomContext.Qv()) {
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
                if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
                    objLJ = c20880916geLLLLZLL.LJ();
                } else {
                    objLJ = null;
                }
            } else {
                objLJ = 0;
            }
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
        if (interfaceC20901816k12 != null && (c20875616fnI2 = interfaceC20901816k12.i2()) != null && (interfaceC1162704ZyFl1 = c20875616fnI2.fl1()) != null && (value = interfaceC1162704ZyFl1.getValue()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, IProfitInteractionScoreAnchorInfo> entry : value.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), objLJ)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            arrayList = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((IProfitInteractionScoreAnchorInfo) ((Map.Entry) it.next()).getValue()).getScoreStr());
            }
        }
        Collection collectionEmptyList = arrayList;
        if (arrayList == null) {
            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String string = new JSONArray(collectionEmptyList).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZIZ(Map<String, String> map) {
        Long lValueOf;
        Long lValueOf2;
        C20900016jj c20900016jjS0;
        String strLIZJ;
        C20902216k5 c20902216k5A2;
        InterfaceC20941316qO interfaceC20941316qOLIZ;
        C20903816kL c20903816kLN;
        C20903316kG c20903316kGLLLIIII;
        C20903816kL c20903816kLN2;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        C20902216k5 c20902216k5A22 = null;
        if (interfaceC20901816k1 != null && (c20903816kLN2 = interfaceC20901816k1.N()) != null) {
            lValueOf = Long.valueOf(c20903816kLN2.LIZJ());
        } else {
            lValueOf = null;
        }
        map.put("channel_id", String.valueOf(lValueOf));
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
        if (interfaceC20901816k12 != null && (c20903316kGLLLIIII = interfaceC20901816k12.LLLIIII()) != null) {
            lValueOf2 = Long.valueOf(c20903316kGLLLIIII.LJIIJJI());
        } else {
            lValueOf2 = null;
        }
        map.put("pk_id", String.valueOf(lValueOf2));
        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZIZ;
        if (interfaceC20901816k13 != null) {
            c20900016jjS0 = interfaceC20901816k13.s0();
        } else {
            c20900016jjS0 = null;
        }
        String strLJII = "";
        if (c20900016jjS0 == null) {
            strLIZJ = "";
        } else {
            strLIZJ = c20900016jjS0.LIZJ();
        }
        map.put("connection_type", strLIZJ);
        InterfaceC20901816k1 interfaceC20901816k14 = this.LIZIZ;
        if (interfaceC20901816k14 != null) {
            c20902216k5A22 = interfaceC20901816k14.A2();
        }
        int iLLILZ = 0;
        if (c20902216k5A22 != null && c20902216k5A22.LJFF()) {
            iLLILZ = 2;
        } else {
            InterfaceC20901816k1 interfaceC20901816k15 = this.LIZIZ;
            if (interfaceC20901816k15 != null && (c20902216k5A2 = interfaceC20901816k15.A2()) != null && (interfaceC20941316qOLIZ = c20902216k5A2.LIZ()) != null) {
                iLLILZ = interfaceC20941316qOLIZ.LLILZ();
            }
        }
        map.put("anchor_connect_status", String.valueOf(iLLILZ));
        InterfaceC20901816k1 interfaceC20901816k16 = this.LIZIZ;
        if (interfaceC20901816k16 != null && (c20903816kLN = interfaceC20901816k16.N()) != null) {
            strLJII = c20903816kLN.LJII();
        }
        map.put("invitee_list", strLJII);
    }

    public C20874816ff(C20900616jp c20900616jp, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = c20900616jp;
    }
}
