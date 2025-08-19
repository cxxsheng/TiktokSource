package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20923916na extends C20899216jb {
    public final C20939316q4 LJIILL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.x1();
        }
        return null;
    }

    public final void LJIILIIL(C20906116ki c20906116ki) {
        if (c20906116ki == null || c20906116ki.LJIILL == null || c20906116ki.LJIILJJIL == null) {
            C21223317um.LIZJ(4, "ttlive_anchor_connect", "empty rtc liveCore data when enter link", null);
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZLLL(jSONObject, "connection_context", String.valueOf(c20906116ki));
            C20939316q4 c20939316q4LJIILL = LJIILL();
            if (c20939316q4LJIILL != null) {
                c20939316q4LJIILL.LJJJJJ("empty_rtc_live_core_info_when_enter_link", jSONObject, true);
            }
        }
    }

    public final void LJIILJJIL(String source) {
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("empty forward room when join link, source=");
        sb.append(source);
        C21223317um.LIZJ(4, "ttlive_anchor_connect", StringBuilderCache.release(sb), null);
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k1.LJJZZIII()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) != null && c20991216yRLJLJLJ.isEngineOn()) {
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZLLL(jSONObject, "source", source);
            C20939316q4 c20939316q4LJIILL = LJIILL();
            if (c20939316q4LJIILL != null) {
                c20939316q4LJIILL.LJJJJJ("empty_forward_room_when_join_link", jSONObject, true);
            }
        }
    }

    public final void LJIIL(Map<Long, ? extends IPreRTCLinkUserInfo> preRtcInfoMap) {
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        C20991416yT c20991416yTLJJIFFI;
        List<C20991716yW> listLJIIIZ;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20941316qO interfaceC20941316qOI0;
        IAnchorLinkUser iAnchorLinkUserLLILLL;
        Intrinsics.checkNotNullParameter(preRtcInfoMap, "preRtcInfoMap");
        StringBuilder sb = new StringBuilder();
        Collection<? extends IPreRTCLinkUserInfo> collectionValues = preRtcInfoMap.values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((IPreRTCLinkUserInfo) it.next()).getLinkmicIdStr());
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.d;
        if (interfaceC20901816k12 != null) {
            interfaceC20862716diLJJZZIII = interfaceC20901816k12.LJJZZIII();
        } else {
            interfaceC20862716diLJJZZIII = null;
        }
        if (interfaceC20862716diLJJZZIII != null && (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) != null && (c20991416yTLJJIFFI = c20991216yRLJLJLJ.LJJIFFI()) != null && (listLJIIIZ = c20991416yTLJJIFFI.LJIIIZ()) != null) {
            for (C20991716yW c20991716yW : listLJIIIZ) {
                if (!arrayList.contains(c20991716yW.LIZ)) {
                    String str = c20991716yW.LIZ;
                    if (!((Boolean) C20940616qH.LIZ.getValue()).booleanValue() || (interfaceC20901816k1 = this.d) == null || (interfaceC20941316qOI0 = interfaceC20901816k1.I0()) == null || (iAnchorLinkUserLLILLL = interfaceC20941316qOI0.LLILLL(str, true)) == null || C267190ASk.LIZIZ(iAnchorLinkUserLLILLL) == null) {
                        if (!c20991716yW.LIZJ && Intrinsics.areEqual(c20991716yW.LJIIJ, Boolean.FALSE)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("rtc user not in preRtcInfo, ");
                            sb2.append(c20991716yW);
                            C21223317um.LIZJ(4, "ttlive_anchor_connect", StringBuilderCache.release(sb2), null);
                        } else {
                            sb.append(" ");
                            sb.append(c20991716yW.LIZ);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("rtc user not in preRtcInfo but rendered! ");
                            sb3.append(c20991716yW);
                            C21223317um.LIZJ(4, "ttlive_anchor_connect", StringBuilderCache.release(sb3), null);
                        }
                    }
                }
            }
        }
        if (sb.length() > 0) {
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZLLL(jSONObject, "errorInfo", sb.toString());
            C20939316q4 c20939316q4LJIILL = LJIILL();
            if (c20939316q4LJIILL != null) {
                c20939316q4LJIILL.LJJJJJ("unexpected_remote_render_status", jSONObject, true);
            }
        }
    }

    public C20923916na(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, C20900616jp c20900616jp) {
        super(interfaceC20896516jA, interfaceC1487320ohL, c20900616jp);
    }
}
