package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0QG7, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QG7 {
    public static final LiveTracingMonitor.EventModule LIZ = LiveTracingMonitor.EventModule.MULTI_LINK_GIFT;

    public static void LIZIZ(C0QGD param) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!((Boolean) C0Q6W.Q3.getValue(null, C0Q6W.LIZ[481])).booleanValue()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C625202Pf.LIZ("result", "failed", jSONObject);
        LIZJ(jSONObject, param);
        GiftMetaInfo giftMetaInfo = param.LJ;
        if (giftMetaInfo != null && (str = giftMetaInfo.LIZ) != null) {
            C625202Pf.LIZ("event_session_id", str, jSONObject);
        }
        ILiteGiftProtocol iLiteGiftProtocol = param.LIZIZ;
        if (iLiteGiftProtocol != null) {
            LIZ(jSONObject, iLiteGiftProtocol);
        }
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.PlayFlymicAnimationEvent, jSONObject, LIZ, 0, null, false, null, 120);
    }

    public static void LIZLLL(C0QGD param) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!((Boolean) C0Q6W.Q3.getValue(null, C0Q6W.LIZ[481])).booleanValue()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C625202Pf.LIZ("result", "success", jSONObject);
        LIZJ(jSONObject, param);
        C625202Pf.LIZ("duration", Long.valueOf(param.LIZLLL), jSONObject);
        C625202Pf.LIZ("time_cost", Long.valueOf(param.LIZLLL), jSONObject);
        GiftMetaInfo giftMetaInfo = param.LJ;
        if (giftMetaInfo != null && (str = giftMetaInfo.LIZ) != null) {
            C625202Pf.LIZ("event_session_id", str, jSONObject);
        }
        ILiteGiftProtocol iLiteGiftProtocol = param.LIZIZ;
        if (iLiteGiftProtocol != null) {
            LIZ(jSONObject, iLiteGiftProtocol);
        }
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.PlayFlymicAnimationEvent, jSONObject, LIZ, 0, null, false, null, 120);
    }

    public static void LIZ(JSONObject jSONObject, ILiteGiftProtocol iLiteGiftProtocol) {
        C625202Pf.LIZ("gift_name", iLiteGiftProtocol.getName(), jSONObject);
        C625202Pf.LIZ("gift_id", Long.valueOf(iLiteGiftProtocol.getId()), jSONObject);
        C625202Pf.LIZ("gift_type", Integer.valueOf(iLiteGiftProtocol.getType()), jSONObject);
        C625202Pf.LIZ("asset_ids", CollectionsKt___CollectionsKt.joinToString$default(iLiteGiftProtocol.getAssetIds(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), jSONObject);
    }

    public static void LIZJ(JSONObject jSONObject, C0QGD c0qgd) {
        String str;
        int size;
        C625202Pf.LIZ(MiPushCommandMessage.KEY_REASON, c0qgd.LIZ, jSONObject);
        C625202Pf.LIZ("flymic_type", c0qgd.LIZJ, jSONObject);
        String strLIZJ = C307660Buz.LIZJ();
        GiftMetaInfo giftMetaInfo = c0qgd.LJ;
        if (giftMetaInfo != null) {
            boolean zAreEqual = Intrinsics.areEqual(strLIZJ, giftMetaInfo.getSenderUid());
            boolean zContains = giftMetaInfo.getReceiverUids().contains(strLIZJ);
            if (zAreEqual) {
                str = "pay_master";
            } else if (zContains) {
                str = "receiver";
            } else {
                str = "audience";
            }
            C625202Pf.LIZ("gift_role", str, jSONObject);
            if (giftMetaInfo.getReceiverUids().isEmpty()) {
                size = 1;
            } else {
                size = giftMetaInfo.getReceiverUids().size();
            }
            C625202Pf.LIZ("receiver_count", Integer.valueOf(size), jSONObject);
            if (c0qgd.LIZJ.length() == 0) {
                C625202Pf.LIZ("flymic_type", giftMetaInfo.getGiftEngineType(), jSONObject);
            }
        }
    }
}
