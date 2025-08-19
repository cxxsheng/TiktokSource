package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16q5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20939416q5 extends C20899216jb {
    public static final /* synthetic */ int e = 0;

    public final void LJIIL() {
        C20881916go c20881916goK1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        AbstractC20964916uC abstractC20964916uCLIZ = null;
        if (interfaceC20901816k1 != null && (c20881916goK1 = interfaceC20901816k1.K1()) != null) {
            abstractC20964916uCLIZ = C20866916eO.LIZ(c20881916goK1);
        }
        linkedHashMap.put("match_status", String.valueOf(abstractC20964916uCLIZ));
        LIZ(linkedHashMap);
        LJFF(linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intercept_invite_when_multi_matching: ");
        sb.append(linkedHashMap);
        C20878916gK.LJIIIIZZ("ttlive_anchor_link_match", StringBuilderCache.release(sb));
    }

    public final void LJIILJJIL(int i, Throwable th) throws JSONException {
        C20939316q4 c20939316q4X1;
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZIZ(jSONObject, "match_type", i);
        C20899216jb.LJIIJJI(th, jSONObject);
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
            c20939316q4X1.LJJJJI("multi_random_match_error", th, jSONObject, null);
        }
    }

    public final void LJIILIIL(String str, Map<String, ? extends Object> map) {
        int iIntValue;
        String str2;
        C20939316q4 c20939316q4X1;
        Integer num;
        try {
            JSONObject jSONObject = new JSONObject(map);
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object obj = linkedHashMap.get("error_code");
            Unit unit = null;
            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Object obj2 = linkedHashMap.get("error_msg");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            InterfaceC20901816k1 interfaceC20901816k1 = this.d;
            if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
                c20939316q4X1.LJJIFFI(iIntValue, str, str2, jSONObject, null, null);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.di.mat3.mul75", "motra1e", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJIILL(int i, ILinkerMessage linkerMessage) {
        List list;
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("match_type", Integer.valueOf(i));
        linkedHashMap.put("msg_id", String.valueOf(linkerMessage.getMessageId()));
        linkedHashMap.put("msg_linker_id", Long.valueOf(linkerMessage.getLinkerId()));
        ILinkerInviteContent invite = linkerMessage.getInvite();
        if (invite != null) {
            String str = invite.get_fromUid();
            String strLJIIIZ = "";
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("from_user", str);
            linkedHashMap.put("from_room", Long.valueOf(invite.getFromRoomId()));
            List<IAnchorLinkUser> listLIZIZ = C0AXF.LIZIZ(invite);
            if (listLIZIZ != null && (list = CollectionsKt___CollectionsKt.toList(listLIZIZ)) != null) {
                strLJIIIZ = C20964416u7.LJIIIZ(list);
            }
            linkedHashMap.put("inviterUsers", strLJIIIZ);
        }
        LIZ(linkedHashMap);
        LJFF(linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive_multi_auto_invite: ");
        sb.append(linkedHashMap);
        C20878916gK.LIZIZ("ttlive_anchor_link_match", StringBuilderCache.release(sb), null);
        LJIILIIL("receive_multi_auto_invite", linkedHashMap);
    }

    public C20939416q5(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, C20900616jp c20900616jp) {
        super(interfaceC20896516jA, interfaceC1487320ohL, c20900616jp);
    }
}
