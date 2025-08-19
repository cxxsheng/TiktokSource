package X;

import Y.ACallableS400S0100000_13;
import android.os.BaseBundle;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0MN8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MN8 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [T, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, android.os.BaseBundle, android.os.Bundle] */
    @JvmStatic
    public static void LIZ(Message message, BaseContent baseContent, Bundle bundle) {
        ShareUserContent shareUserContent;
        String uid;
        Bundle bundle2;
        String conversationId;
        Intrinsics.checkNotNullParameter(message, "message");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String secUid = null;
        if (baseContent instanceof ShareUserContent) {
            shareUserContent = (ShareUserContent) baseContent;
            int i = 0;
            if (shareUserContent != null) {
                if (shareUserContent.getType() == 2502) {
                    if (MsgExtKt.LIZIZ(message)) {
                        conversationId = MsgExtKt.getMergeShareCardConId(message);
                    } else {
                        conversationId = message.getConversationId();
                    }
                    C16ET c16etLIZ = C1726060uuP.LIZ("aweme://im/aidouble_profile", "ai_double_detail");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZJ.putExtra("bot_uid", shareUserContent.getUid());
                    if (C20456814uR.LIZIZ(message)) {
                        i = 2;
                    }
                    c16etLIZ.LIZJ.putExtra("type", i);
                    c16etLIZ.LIZJ.putExtra("conversation_id", conversationId);
                    c16etLIZ.LIZJ.putExtra("source", "chat_card");
                    c16etLIZ.LIZJ.putExtra("enter_from", "chat");
                    c16etLIZ.LIZJ.putExtra("enter_method", "ai_im_share_card");
                    c16etLIZ.LIZIZ();
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("card_type", shareUserContent.getSource());
                    c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "ai_role");
                    C1866710yZG.LJFF("im_share_card_click", c1849320y7D.builder());
                    return;
                }
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1849290y7A shopping = platformAbility.getShopping();
                String ecomShareTrackParams = shareUserContent.getEcomShareTrackParams();
                platformAbility.getShopping().LJJIFFI();
                int conversationType = message.getConversationType();
                String conversationId2 = message.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                shopping.LJI(conversationType, ecomShareTrackParams, "personal_detail", null, conversationId2);
                InterfaceC1849290y7A shopping2 = platformAbility.getShopping();
                String ecomShareTrackParams2 = shareUserContent.getEcomShareTrackParams();
                platformAbility.getShopping().LJJIFFI();
                String strLJJIIJ = shopping2.LJJIIJ(message.getConversationType(), ecomShareTrackParams2, "personal_detail", null, Long.valueOf(message.getSender()));
                if (strLJJIIJ != null) {
                    ?? bundle3 = new Bundle();
                    platformAbility.getShopping().LJJ();
                    bundle3.putString("ecom_share_track_params", strLJJIIJ);
                    objectRef.element = bundle3;
                }
                if (objectRef.element == 0) {
                    objectRef.element = new Bundle();
                }
                if (bundle != null && (bundle2 = (Bundle) objectRef.element) != null) {
                    bundle2.putAll(bundle);
                }
                BaseBundle baseBundle = (BaseBundle) objectRef.element;
                if (baseBundle != null) {
                    platformAbility.getRelation().LJJJ();
                    baseBundle.putString("im_share_user_source", shareUserContent.getSource());
                }
                BaseBundle baseBundle2 = (BaseBundle) objectRef.element;
                if (baseBundle2 != null) {
                    platformAbility.getRelation().LJJIJIL();
                    baseBundle2.putString("is_from_share_card", ProfileManager.VERSION);
                }
            }
        } else {
            shareUserContent = null;
        }
        C1748700vUv c1748700vUv = C1748700vUv.LIZ;
        if (shareUserContent != null) {
            uid = shareUserContent.getUid();
            secUid = shareUserContent.getSecUid();
        } else {
            uid = null;
        }
        c1748700vUv.LIZIZ((Bundle) objectRef.element, uid, secUid);
        Task.call(new ACallableS400S0100000_13(shareUserContent, 9), C1866710yZG.LIZ());
    }
}
