package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641230sha {
    public static final void LIZLLL(IGift gift) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        JSONObject jSONObject = new JSONObject();
        LJFF(jSONObject, "gift_ids", String.valueOf(gift.getId()));
        LJ("ttlive_blind_box_gift_send", 0, jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_blind_box_gift_send");
        sb.append(' ');
        sb.append(jSONObject);
        C21223317um.LIZ("ttlive_blind_box", StringBuilderCache.release(sb));
    }

    public static final String LIZ(C0AYD c0ayd) {
        String strRelease;
        String strRelease2;
        String strRelease3 = "null";
        if (c0ayd == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftBanner(text=");
        IText iText = c0ayd.a;
        if (iText != null) {
            List<ITextPiece> pieces = iText.getPieces();
            String strJoinToString$default = null;
            if (pieces != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(pieces, 10));
                for (ITextPiece iTextPiece : pieces) {
                    if (iTextPiece != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("TextPiece(");
                        if (iTextPiece.getType() == PieceType.STRING.getPieceType()) {
                            strRelease2 = iTextPiece.getStringValue();
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("type=");
                            sb3.append(iTextPiece.getType());
                            strRelease2 = StringBuilderCache.release(sb3);
                        }
                        sb2.append(strRelease2);
                        sb2.append(')');
                        strRelease = StringBuilderCache.release(sb2);
                    } else {
                        strRelease = null;
                    }
                    arrayList.add(strRelease);
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, "[", "]", 0, null, null, 57, null);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Text(key=");
            sb4.append(iText.getKey());
            sb4.append(", pattern=");
            sb4.append(iText.getDefaultPattern());
            sb4.append(", pieces=");
            sb4.append(strJoinToString$default);
            sb4.append(')');
            strRelease3 = StringBuilderCache.release(sb4);
        }
        sb.append(strRelease3);
        sb.append(", textBgColor=");
        sb.append(c0ayd.b);
        sb.append(", boxImage=");
        sb.append(c0ayd.c);
        sb.append(", bgImage=");
        sb.append(c0ayd.d);
        sb.append(", uri=");
        sb.append(c0ayd.e);
        sb.append(", animate=");
        sb.append(c0ayd.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final void LIZIZ(Long l, String str) {
        JSONObject jSONObject = new JSONObject();
        LJFF(jSONObject, "uri", String.valueOf(str));
        LJ("ttlive_blind_box_banner_click", 0, jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_blind_box_banner_click");
        sb.append(' ');
        sb.append(jSONObject);
        C21223317um.LIZ("ttlive_blind_box", StringBuilderCache.release(sb));
        Comparable comparable = l;
        if (l == null) {
            comparable = "";
        }
        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("blind_box_gift_id", comparable.toString()));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_blind_box_entrance_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void LJFF(JSONObject jSONObject, String key, Object value) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            jSONObject.put(key, value);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.bli.bli3", "safpu", "org/json/JSONException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            C21223317um.LIZJ(4, "BindBoxTracing", message, null);
        }
    }

    public static final void LJ(String eventName, int i, JSONObject extras) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extras, "extras");
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.GIFT);
        c1641780siT.LIZJ(i);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        Iterator<String> itKeys = extras.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            Object obj = extras.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            c406200FpX.LIZ(next, obj);
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(eventName, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public static final void LIZJ(C0AYD c0ayd, Long l, boolean z) {
        long jLongValue;
        JSONObject jSONObject = new JSONObject();
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        LJFF(jSONObject, "gift_id", Long.valueOf(jLongValue));
        LJFF(jSONObject, "gift_banner", LIZ(c0ayd));
        LJFF(jSONObject, "visible", Boolean.valueOf(z));
        LJ("ttlive_blind_box_banner_status", 0, jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_blind_box_banner_status");
        sb.append(' ');
        sb.append(jSONObject);
        C21223317um.LIZ("ttlive_blind_box", StringBuilderCache.release(sb));
        if (z) {
            Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("blind_box_gift_id", String.valueOf(l)));
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMapOf);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_blind_box_entrance_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }
}
