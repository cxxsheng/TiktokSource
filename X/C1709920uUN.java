package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uUN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709920uUN {
    public static final Map<String, String> LIZ = new LinkedHashMap();

    @Deprecated(message = "仅限单聊使用，优先使用SingleSessionInfo?.getRoleTagStyle()")
    @JvmStatic
    public static final int LIZ(IMUser iMUser) {
        List<Long> roleIds;
        if (IMUserExtKt.LJFF(iMUser, true)) {
            return 3;
        }
        if (ConversationExtKt.LLJJJIL(iMUser) && IMAbAIChatFoundationSetting.LIZJ().LJFF() == 1) {
            return 2;
        }
        if (iMUser != null && (roleIds = iMUser.getRoleIds()) != null && roleIds.contains(33L)) {
            return 1;
        }
        return 0;
    }

    @JvmStatic
    public static final void LIZIZ(String str, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (str != null) {
            Map<String, String> map = LIZ;
            if (!TextUtils.equals((CharSequence) ((LinkedHashMap) map).get(str), tag)) {
                map.put(str, tag);
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "message");
                c1849320y7D.LJJIFFI("logo_type", tag);
                c1849320y7D.LJJIFFI("to_user_id", str);
                C1866710yZG.LJFF("icon_logo_show", c1849320y7D.builder());
            }
        }
    }
}
