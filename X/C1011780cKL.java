package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardLinkType;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cKL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011780cKL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1011360cJf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("what", event.LIZ);
        jSONObject.put("int_value1", event.LIZIZ);
        jSONObject.put("string_value1", event.LIZJ);
        jSONObject.put("dcard_scene", (Object) null);
        jSONObject.put("aweme_type", event.LIZLLL);
        C1002310c54.LIZLLL("dcard_misc", jSONObject);
    }

    @JvmStatic
    public static final void LIZ(LifeServiceCardStatus status, Aweme aweme, String str, LifeServiceCardLinkType lifeServiceCardLinkType, String str2) {
        PoiDcardStruct poiDcardStruct;
        String aid;
        String linkType;
        String str3;
        String str4;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(status, "status");
        JSONObject jSONObject = new JSONObject();
        String str5 = null;
        if (aweme != null) {
            poiDcardStruct = aweme.poiDcardStruct;
        } else {
            poiDcardStruct = null;
        }
        jSONObject.put("enter_from", str);
        jSONObject.put("card_action", status.getStatus());
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("card_id", aid);
        if (lifeServiceCardLinkType != null) {
            linkType = lifeServiceCardLinkType.getLinkType();
        } else {
            linkType = null;
        }
        jSONObject.put("card_link_type", linkType);
        jSONObject.put("is_alien_card", 0);
        if (poiDcardStruct != null) {
            str3 = poiDcardStruct.scene;
        } else {
            str3 = null;
        }
        jSONObject.put("card_scene", str3);
        if (poiDcardStruct != null) {
            str4 = poiDcardStruct.subCardType;
        } else {
            str4 = null;
        }
        jSONObject.put("sub_card_type", str4);
        if (str2 != null) {
            jSONObject.put("error_msg", str2);
        }
        if (poiDcardStruct != null) {
            str5 = poiDcardStruct.eventTrack;
        }
        JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str5);
        if (jSONObjectOrNull != null && (itKeys = jSONObjectOrNull.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObjectOrNull.opt(next);
                if (objOpt != null) {
                    jSONObject.put(next, objOpt);
                }
            }
        }
        C1002310c54.LIZLLL("life_service_card_status", jSONObject);
    }
}
