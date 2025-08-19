package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725170usy {
    public static boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Object contentObj = message.getContentObj();
        if (message.getMsgType() == 26 && (contentObj instanceof BaseContent) && ((BaseContent) contentObj).getType() == 2610 && !Intrinsics.areEqual(message.getLocalExt().get("key_ecommerce_gift_has_showed_ext"), "value_ecommerce_gift_showed_ext")) {
            return true;
        }
        return false;
    }
}
