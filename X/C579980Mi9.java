package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mi9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579980Mi9 {
    public static boolean LIZ(Message message) {
        String str;
        Map<String, String> ext;
        if (message != null && (ext = message.getExt()) != null) {
            str = ext.get("a:cf_status");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }
}
