package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("comment_support_consume_multiple_images_new")
/* renamed from: X.0cz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037030cz4 {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "comment_support_consume_multiple_images_new", 31744, 3);

    public static boolean LIZ() {
        int i = LIZ;
        if (i == 1 || i == 3) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        int i = LIZ;
        if (i != 2 && i != 4) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        int i = LIZ;
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return true;
        }
        return false;
    }
}
