package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16kA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20902716kA {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;
    public long LIZJ = System.currentTimeMillis();
    public long LIZLLL;

    public final void LIZ(String type) {
        C20902216k5 c20902216k5A2;
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (c20902216k5A2 = interfaceC20901816k1.A2()) != null && c20902216k5A2.LIZJ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("error_msg", type);
            LIZJ("abnormal_reset_data_holder", linkedHashMap);
        }
    }

    public final void LIZIZ(String refreshInfo) {
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
        if (interfaceC1487320ohL == null || (roomContext = interfaceC1487320ohL.getRoomContext()) == null || !roomContext.Qv()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("audience_");
            sb.append(refreshInfo);
            refreshInfo = StringBuilderCache.release(sb);
        }
        linkedHashMap.put("error_msg", refreshInfo);
        LIZJ("invalid_channel_id_request_during_link", linkedHashMap);
    }

    public C20902716kA(C20900616jp c20900616jp, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = c20900616jp;
    }

    public final void LIZJ(String event, Map<String, Object> map) {
        String str;
        C20939316q4 c20939316q4X1;
        C20939316q4 c20939316q4X12;
        C20939316q4 c20939316q4X13;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(map, "map");
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (c20939316q4X13 = interfaceC20901816k1.x1()) != null) {
            c20939316q4X13.LIZ(map);
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
        if (interfaceC20901816k12 != null && (c20939316q4X12 = interfaceC20901816k12.x1()) != null) {
            c20939316q4X12.LJFF(map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(event);
        sb.append(": ");
        sb.append(map);
        Unit unit = null;
        C20878916gK.LIZIZ("ttlive_anchor_link_checker", StringBuilderCache.release(sb), null);
        try {
            JSONObject jSONObject = new JSONObject(new HashMap(map));
            Object obj = ((LinkedHashMap) map).get("error_msg");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            InterfaceC20901816k1 interfaceC20901816k13 = this.LIZIZ;
            if (interfaceC20901816k13 != null && (c20939316q4X1 = interfaceC20901816k13.x1()) != null) {
                c20939316q4X1.LJJIFFI(0, event, str, jSONObject, null, null);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.ut.anc89", "re", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
