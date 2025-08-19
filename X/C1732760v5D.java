package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0v5D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732760v5D {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZLLL(Message message) {
        ShareAwemeContent shareAwemeContent;
        if (message == null) {
            return false;
        }
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (baseContentLIZ instanceof ShareAwemeContent) {
            shareAwemeContent = (ShareAwemeContent) baseContentLIZ;
        } else {
            shareAwemeContent = null;
        }
        return LIZ(message, shareAwemeContent);
    }

    @JvmStatic
    public static final boolean LIZ(Message message, ShareAwemeContent shareAwemeContent) {
        ShareAwemeContent.ContentAnchorInfo anchorInfo;
        if (shareAwemeContent == null || message == null) {
            return false;
        }
        String localExtValue = message.getLocalExtValue("l:aweme_share_anchor_commerce_info_valid");
        ShareAwemeContent.ContentAnchorInfo anchorInfo2 = shareAwemeContent.getAnchorInfo();
        if (anchorInfo2 == null || anchorInfo2.getAnchorType() != 3 || TextUtils.equals(localExtValue, "0") || (anchorInfo = shareAwemeContent.getAnchorInfo()) == null || anchorInfo.getCommerceInfo() == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo LIZJ(Message message, ShareAwemeContent shareAwemeContent) {
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo anchorCommerceInfo;
        if (message == null) {
            return null;
        }
        String str = message.getLocalExt().get("l:aweme_share_anchor_commerce_info");
        if (TextUtils.isEmpty(str) || (anchorCommerceInfo = (ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo) C0K4F.LIZIZ(ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo.class, str)) == null) {
            if (shareAwemeContent == null) {
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                if (!(baseContentLIZ instanceof ShareAwemeContent) || (shareAwemeContent = (ShareAwemeContent) baseContentLIZ) == null) {
                    return null;
                }
            }
            ShareAwemeContent.ContentAnchorInfo anchorInfo = shareAwemeContent.getAnchorInfo();
            if (anchorInfo == null) {
                return null;
            }
            return anchorInfo.getCommerceInfo();
        }
        return anchorCommerceInfo;
    }

    @JvmStatic
    public static final String LIZIZ(ShareAwemeContent shareAwemeContent, C1732780v5F c1732780v5F, Message message, String str) {
        JSONObject jSONObject;
        String str2;
        boolean z;
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo commerceInfo;
        String str3 = "";
        if (shareAwemeContent == null) {
            return "";
        }
        String ecomShareTrackParams = shareAwemeContent.getEcomShareTrackParams();
        if (ecomShareTrackParams != null) {
            str3 = ecomShareTrackParams;
        }
        try {
            if (!TextUtils.isEmpty(str3)) {
                jSONObject = new JSONObject(str3);
            } else {
                jSONObject = new JSONObject();
            }
            ShareAwemeContent.ContentAnchorInfo anchorInfo = shareAwemeContent.getAnchorInfo();
            if (anchorInfo != null && (commerceInfo = anchorInfo.getCommerceInfo()) != null) {
                str2 = commerceInfo.productId;
            } else {
                str2 = null;
            }
            jSONObject.put("product_id", str2);
            if (c1732780v5F != null && c1732780v5F.getVisibility() == 0) {
                jSONObject.put("ecom_chat_video_show_area", "product");
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("ecom_share_video_click_area", str);
            }
            if (message != null && message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                jSONObject.put("im_group_id", message.getConversationId());
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.sha100", "gecshtrap", "java/lang/Exception", ProfileManager.VERSION);
            return shareAwemeContent.getEcomShareTrackParams();
        }
    }
}
