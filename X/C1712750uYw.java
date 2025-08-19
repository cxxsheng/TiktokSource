package X;

import android.text.TextUtils;
import com.bytedance.ies.im.core.send.MessageTask;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMB2CSuggestedQuestionsSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712750uYw {
    public static boolean LIZ(SessionInfo sessionInfo) {
        IMUser fromUser;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (((Number) IMB2CSuggestedQuestionsSetting.LIZ.getValue()).intValue() != 1 || !(sessionInfo instanceof SingleSessionInfo) || (fromUser = ((SingleSessionInfo) sessionInfo).getFromUser()) == null || !fromUser.isEnterprise() || !C1719980ukb.LJFF(sessionInfo) || PlatformAbility.LIZIZ.getAccount().getCurUser().isBusinessAccount()) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(String question, String str, String from) {
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(from, "from");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TextContent textContentObtain = TextContent.obtain(question);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("a:cs:tool_id", "501"));
        C1724660us9 c1724660us9 = new C1724660us9();
        c1724660us9.LJIIJJI.put("is_suggested_question", from);
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        c1743650vMmLIZIZ.LJIIJ(textContentObtain);
        MessageTask messageTask = c1743650vMmLIZIZ.LIZ;
        messageTask.LIZIZ = str;
        messageTask.LJFF = mapMutableMapOf;
        c1743650vMmLIZIZ.LJI(c1724660us9);
        c1743650vMmLIZIZ.LJII();
    }
}
