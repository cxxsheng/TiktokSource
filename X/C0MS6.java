package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MS6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MS6 {
    public static final C1776510wDm LIZ(Message currentMessage, boolean z) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        if (!C20456814uR.LIZIZ(currentMessage) && !currentMessage.isSelf()) {
            zAreEqual = Intrinsics.areEqual(currentMessage.getLocalExt().get("a:pic_for_pic_enlight"), ProfileManager.VERSION);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual || z) {
            return null;
        }
        return new C1776510wDm(Bitmap.Config.RGB_565, 0.9f);
    }
}
