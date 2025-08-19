package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859720yNz {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual(message.getExt().get("s:bottom_conversation"), ProfileManager.VERSION);
    }

    public static boolean LIZIZ(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual(message.getExt().get("s:do_not_delivery_unread"), ProfileManager.VERSION);
    }
}
