package X;

import com.bytedance.android.annie.param.GsonMap;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0syE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651550syE {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        Object objLJFF;
        if (C1646450sq0.LJIIJJI().LIZ()) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1647370srU.class);
            } else {
                objLJFF = null;
            }
            C1647370srU c1647370srU = (C1647370srU) objLJFF;
            if (c1647370srU == null || !c1647370srU.LJIIIIZZ()) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJ(IGiftMarketingInfo iGiftMarketingInfo) {
        Intrinsics.checkNotNullParameter(iGiftMarketingInfo, "<this>");
        return Lists.notEmpty(iGiftMarketingInfo.getMainTitle());
    }

    public static boolean LIZ(String str, boolean z) {
        Object objLJFF;
        if (str != null && C1646440spz.LJIILJJIL().contains(str) && z) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1647370srU.class);
            } else {
                objLJFF = null;
            }
            C1647370srU c1647370srU = (C1647370srU) objLJFF;
            if ((c1647370srU == null || !c1647370srU.LJIIIIZZ()) && C1646760sqV.LIZLLL()) {
                return true;
            }
        }
        return false;
    }

    public static Map LIZIZ(IGift gift, IGiftMarketingInfo giftMarketingInfo, Integer num, ReceiverType receiverType, Map map, IGiftMarketingInfo iGiftMarketingInfo) {
        JsonObject jsonObject;
        GsonMap gsonMapLJIIIIZZ;
        JsonObject jsonObject2;
        GsonMap gsonMapLJIIIIZZ2;
        int i;
        JsonObject jsonObject3;
        Intrinsics.checkNotNullParameter(gift, "gift");
        Intrinsics.checkNotNullParameter(giftMarketingInfo, "giftMarketingInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            try {
                linkedHashMap.put("related_gift_map", GsonHelper.get().toJson(map));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.h.gif27", "gmar1p", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Gson gson = C0E5W.LIZJ;
        JsonElement jsonTree = gson.toJsonTree(gift);
        GsonMap gsonMapLJIIIIZZ3 = null;
        if (jsonTree instanceof JsonObject) {
            jsonObject = (JsonObject) jsonTree;
        } else {
            jsonObject = null;
        }
        if (jsonObject == null) {
            gsonMapLJIIIIZZ = null;
        } else {
            gsonMapLJIIIIZZ = UtilsKt.LJIIIIZZ(jsonObject);
        }
        linkedHashMap.put("gift", gsonMapLJIIIIZZ);
        JsonElement jsonTree2 = gson.toJsonTree(giftMarketingInfo);
        if (jsonTree2 instanceof JsonObject) {
            jsonObject2 = (JsonObject) jsonTree2;
        } else {
            jsonObject2 = null;
        }
        if (jsonObject2 == null) {
            gsonMapLJIIIIZZ2 = null;
        } else {
            gsonMapLJIIIIZZ2 = UtilsKt.LJIIIIZZ(jsonObject2);
        }
        linkedHashMap.put("gift_marketing_info", gsonMapLJIIIIZZ2);
        if (C1646760sqV.LIZLLL()) {
            i = 1;
        } else {
            i = 0;
        }
        linkedHashMap.put("panel_new_architecture", Integer.valueOf(i));
        JsonElement jsonTree3 = gson.toJsonTree(iGiftMarketingInfo);
        if (jsonTree3 instanceof JsonObject) {
            jsonObject3 = (JsonObject) jsonTree3;
        } else {
            jsonObject3 = null;
        }
        if (jsonObject3 != null) {
            gsonMapLJIIIIZZ3 = UtilsKt.LJIIIIZZ(jsonObject3);
        }
        linkedHashMap.put("scene_marketing_info", gsonMapLJIIIIZZ3);
        if (num != null) {
            linkedHashMap.put("page_type", Integer.valueOf(num.intValue()));
        }
        if (receiverType != null) {
            linkedHashMap.put("receiver_type", Integer.valueOf(receiverType.getValue()));
            return linkedHashMap;
        }
        return linkedHashMap;
    }
}
