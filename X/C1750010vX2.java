package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vX2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750010vX2 {
    public static final void LIZ(C1750020vX3 c1750020vX3) {
        String str;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(c1750020vX3, "<this>");
        HashMap map = new HashMap();
        String str2 = "0";
        if (c1750020vX3.LJIILL) {
            map.put("is_auto_share", ProfileManager.VERSION);
        } else {
            map.put("is_auto_share", "0");
        }
        map.put("video_type", c1750020vX3.LJIILLIIL);
        if (c1750020vX3.LJIIZILJ) {
            map.put("is_story", ProfileManager.VERSION);
        } else {
            map.put("is_story", "0");
        }
        map.put("chat_type", c1750020vX3.LIZIZ);
        map.put("is_co_play", c1750020vX3.LJIILJJIL);
        map.put("card_state", c1750020vX3.LIZJ);
        map.put("conversation_id", c1750020vX3.LIZLLL);
        if (c1750020vX3.LJFF) {
            str = "sender";
        } else {
            str = "receiver";
        }
        map.put("user_role", str);
        map.put("video_source", c1750020vX3.LJ);
        map.put("to_user_id", c1750020vX3.LJI);
        map.put("server_message_id", c1750020vX3.LJII);
        if (Intrinsics.areEqual(c1750020vX3.LJ, "share_video")) {
            if (!c1750020vX3.LJIIIIZZ) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("is_with_text", obj2);
        }
        String str3 = c1750020vX3.LJIIIZ;
        if (str3 != null) {
            map.put("group_id", str3);
        }
        map.put("from_user_id", c1750020vX3.LJIIJ);
        map.put("group_type", C1854550yFe.LJJIII(c1750020vX3.LJIIJJI));
        map.put("private_type", C1854550yFe.LJJIIJZLJL(c1750020vX3.LJIIJJI));
        map.put("group_owner_type", C1854550yFe.LJJII(c1750020vX3.LJIIJJI));
        ShareAwemeContent.PoiTrackParams poiTrackParams = c1750020vX3.LJIIL;
        if (poiTrackParams != null) {
            if (!TextUtils.isEmpty(poiTrackParams.poiId)) {
                map.put("poi_id", poiTrackParams.poiId);
            }
            if (!TextUtils.isEmpty(poiTrackParams.poiCity)) {
                String str4 = poiTrackParams.poiCity;
                map.put("poi_city", str4);
                if (PlatformAbility.LIZIZ.getPoi().LIZ(str4)) {
                    map.put("poi_device_samecity", ProfileManager.VERSION);
                } else {
                    map.put("poi_device_samecity", "0");
                }
            }
            if (!TextUtils.isEmpty(poiTrackParams.poiBackendType)) {
                map.put("poi_backend_type", poiTrackParams.poiBackendType);
            }
            if (!TextUtils.isEmpty(poiTrackParams.productType)) {
                map.put("product_type", poiTrackParams.productType);
            }
            if (!TextUtils.isEmpty(poiTrackParams.productBizLine)) {
                map.put("product_bizline", poiTrackParams.productBizLine);
            }
        }
        map.put("shape", "intact");
        Integer num = c1750020vX3.LJIJ;
        if (num != null) {
            map.put("relation_tag", String.valueOf(num));
        }
        Boolean bool = c1750020vX3.LJIJI;
        if (bool != null) {
            if (!bool.booleanValue()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_mask", obj);
        }
        Map<String, String> map2 = c1750020vX3.LJIJJ;
        if (map2 != null) {
            map.putAll(map2);
        }
        if (!c1750020vX3.LJFF) {
            if (c1750020vX3.LJIJJLI) {
                str2 = ProfileManager.VERSION;
            }
            map.put("show_badge", str2);
        }
        map.put("last_update_duration", String.valueOf(c1750020vX3.LJIL));
        if (c1750020vX3.LJJ) {
            map.put("is_ai_pet_msg", ProfileManager.VERSION);
            Map<String, String> mapLJIILIIL = C20553215Nv.LIZIZ.LJIJJLI().LJIILIIL(c1750020vX3.LIZLLL);
            if (mapLJIILIIL != null) {
                map.putAll(mapLJIILIIL);
            }
        }
        C1866710yZG.LJFF(c1750020vX3.LIZ, map);
    }
}
