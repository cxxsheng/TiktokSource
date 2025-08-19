package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K4W, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K4W {
    public static void LIZ(Message message, boolean z, boolean z2) {
        String str;
        if (message == null) {
            return;
        }
        if (C20456814uR.LIZJ(message)) {
            Map<String, String> localExt = message.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            localExt.put("a:pic_for_pic_enlight", str);
        }
        if (z2) {
            UpdateMessageParam.LJIIIIZZ.getClass();
            CommonExtKt.LJJLIIIJ(message, UpdateMessageParam.LJIIJJI);
        }
    }
}
