package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.utility.UIUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v60, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1733250v60 implements InterfaceC1733270v62 {
    public static boolean LIZIZ(String messageText) {
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        if (TextUtils.isEmpty(messageText)) {
            return false;
        }
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (messageText.length() > Constants.LIZIZ) {
            UIUtils.displayToast(contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f11442a));
            return false;
        }
        return true;
    }

    public static SharePackage LIZJ(Aweme aweme, Map map, Bundle bundle) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SharePackage aweme2 = PlatformAbility.LIZIZ.getShare().parseAweme(C1740710vI2.LIZJ(), aweme, 1, "", "");
        if (aweme2 != null && map != null) {
            IImShareServiceKt.appendSendMsgParams(aweme2, map);
            IImShareServiceKt.appendSendMsgResponseParams(aweme2, map);
            String str = "";
            if (C1748690vUu.LIZ((String) map.get("share_id"))) {
                String str2 = (String) map.get("share_id");
                if (str2 == null) {
                    str2 = "";
                }
                IImShareServiceKt.LIZIZ(aweme2, "share_id", str2);
                String str3 = (String) map.get("share_id");
                if (str3 == null) {
                    str3 = "";
                }
                IImShareServiceKt.LIZJ(aweme2, "share_id", str3);
            }
            if (C1748690vUu.LIZ((String) map.get("previous_page"))) {
                String str4 = (String) map.get("previous_page");
                if (str4 == null) {
                    str4 = "";
                }
                IImShareServiceKt.LIZIZ(aweme2, "previous_page", str4);
                String str5 = (String) map.get("previous_page");
                if (str5 == null) {
                    str5 = "";
                }
                IImShareServiceKt.LIZJ(aweme2, "previous_page", str5);
            }
            if (C1748690vUu.LIZ((String) map.get("last_group_id"))) {
                aweme2.getExtras().putString("last_group_id", (String) map.get("last_group_id"));
            }
            if (C1748690vUu.LIZ((String) map.get("content_source"))) {
                aweme2.getExtras().putString("content_source", (String) map.get("content_source"));
            }
            if (C1748690vUu.LIZ((String) map.get("moment_privacy_status"))) {
                aweme2.getExtras().putString("moment_privacy_status", (String) map.get("moment_privacy_status"));
            }
            if (C1748690vUu.LIZ((String) map.get("enter_from"))) {
                aweme2.getExtras().putString("enter_from", (String) map.get("enter_from"));
            }
            if (C1748690vUu.LIZ((String) map.get("enter_method"))) {
                aweme2.getExtras().putString("enter_method", (String) map.get("enter_method"));
            }
            if (C1748690vUu.LIZ((String) map.get("fast_reply_type"))) {
                aweme2.getExtras().putString("fast_reply_type", (String) map.get("fast_reply_type"));
            }
            if (C1748690vUu.LIZ((String) map.get("pic_frame"))) {
                aweme2.getExtras().putString("pic_frame", (String) map.get("pic_frame"));
            }
            if (C1748690vUu.LIZ((String) map.get("to_mode"))) {
                aweme2.getExtras().putString("to_mode", (String) map.get("to_mode"));
            }
            if (C1748690vUu.LIZ((String) map.get("moment_type"))) {
                aweme2.getExtras().putString("moment_type", (String) map.get("moment_type"));
            }
            if (C1748690vUu.LIZ((String) map.get("content_source"))) {
                aweme2.getExtras().putString("content_source", (String) map.get("content_source"));
            }
            if (C1748690vUu.LIZ((String) map.get("share_success_right_tip"))) {
                aweme2.getExtras().putString("share_success_right_tip", (String) map.get("share_success_right_tip"));
            }
            if (C1748690vUu.LIZ((String) map.get("postscript_type"))) {
                aweme2.getExtras().putString("postscript_type", (String) map.get("postscript_type"));
            }
            if (C1748690vUu.LIZ((String) map.get("content_type"))) {
                String str6 = (String) map.get("content_type");
                if (str6 == null) {
                    str6 = "";
                }
                IImShareServiceKt.LIZIZ(aweme2, "content_type", str6);
                String str7 = (String) map.get("content_type");
                if (str7 == null) {
                    str7 = "";
                }
                IImShareServiceKt.LIZJ(aweme2, "content_type", str7);
                Bundle extras = aweme2.getExtras();
                String str8 = (String) map.get("content_type");
                if (str8 == null) {
                    str8 = "";
                }
                extras.putString("content_type", str8);
            }
            if (C1748690vUu.LIZ((String) map.get("is_share_to_story"))) {
                String str9 = (String) map.get("is_share_to_story");
                if (str9 == null) {
                    str9 = "";
                }
                IImShareServiceKt.LIZIZ(aweme2, "is_share_to_story", str9);
                String str10 = (String) map.get("is_share_to_story");
                if (str10 == null) {
                    str10 = "";
                }
                IImShareServiceKt.LIZJ(aweme2, "is_share_to_story", str10);
                Bundle extras2 = aweme2.getExtras();
                String str11 = (String) map.get("is_share_to_story");
                if (str11 == null) {
                    str11 = "";
                }
                extras2.putString("is_share_to_story", str11);
            }
            if (C1748690vUu.LIZ((String) map.get("author_id")) && C1708780uSX.LIZ()) {
                String str12 = (String) map.get("author_id");
                if (str12 == null) {
                    str12 = "";
                }
                IImShareServiceKt.LIZIZ(aweme2, "author_id", str12);
                String str13 = (String) map.get("author_id");
                if (str13 == null) {
                    str13 = "";
                }
                IImShareServiceKt.LIZJ(aweme2, "author_id", str13);
            }
            if (C1748690vUu.LIZ((String) map.get("light_interaction_type"))) {
                String str14 = (String) map.get("light_interaction_type");
                if (str14 == null) {
                    str14 = "";
                }
                IImShareServiceKt.LIZIZ(aweme2, PushMessageHelper.MESSAGE_TYPE, str14);
                String str15 = (String) map.get("light_interaction_type");
                if (str15 == null) {
                    str15 = "";
                }
                IImShareServiceKt.LIZJ(aweme2, PushMessageHelper.MESSAGE_TYPE, str15);
            }
            String str16 = (String) map.get("emoji_log_id");
            if (str16 != null && str16.length() > 0) {
                IImShareServiceKt.LIZJ(aweme2, "emoji_log_id", str16);
            }
            String str17 = (String) map.get("paste_input");
            if (str17 == null) {
                str17 = "";
            }
            IImShareServiceKt.LIZJ(aweme2, "paste_input", str17);
            String str18 = (String) map.get("typing_time");
            if (str18 == null) {
                str18 = "";
            }
            IImShareServiceKt.LIZ(aweme2, "typing_time", str18);
            String str19 = (String) map.get("speed");
            if (str19 != null) {
                str = str19;
            }
            IImShareServiceKt.LIZ(aweme2, "speed", str);
        }
        if (bundle != null) {
            aweme2.getExtras().putAll(bundle);
        }
        return aweme2;
    }
}
