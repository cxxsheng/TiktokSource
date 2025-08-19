package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Mgu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579210Mgu {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Conversation conversation, int i, long j, String from) {
        Map<String, String> ext;
        String str;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(from, "from");
        ConversationSettingInfo settingInfo = conversation.getSettingInfo();
        if (settingInfo == null || (ext = settingInfo.getExt()) == null || (str = ext.get("a:milestone")) == null) {
            return false;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return false;
        }
        int iLIZIZ = C522410KUa.LIZIZ(-1, (String) listSplit$default.get(0));
        long jLJ = C522410KUa.LJ((String) listSplit$default.get(1));
        if (System.currentTimeMillis() > 518400000 + jLJ || jLJ != j || i != iLIZIZ) {
            return false;
        }
        return true;
    }
}
