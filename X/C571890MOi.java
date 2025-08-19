package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571890MOi {
    public static boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (!C366501Ns.LIZIZ.LIZ() || eachMsg.getMsgType() != 1) {
            return false;
        }
        BaseContent baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, SystemContent.class, true);
        if ((baseContent == null || baseContent.getType() != 229) && (!C016V.LIZ() || baseContent == null || baseContent.getType() != 235)) {
            return false;
        }
        return true;
    }
}
