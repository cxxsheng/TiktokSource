package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571310MMc {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Message currentMessage) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        if (!C195400iL.LIZ) {
            return null;
        }
        return currentMessage.getLocalExt().get("a:share_user_name");
    }

    public static void LIZIZ(Message currentMessage, ShareUserContent content, IMUser imUser) {
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(content, "content");
        if (!C195400iL.LIZ) {
            return;
        }
        String nickname = imUser.getNickname();
        String name = content.getName();
        if (nickname != null && !TextUtils.equals(nickname, name)) {
            Map<String, String> localExt = currentMessage.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("a:share_user_name", nickname);
            C1736770vBg.LJJII(currentMessage);
        }
    }
}
