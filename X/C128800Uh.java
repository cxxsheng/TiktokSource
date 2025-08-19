package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("notice_entrance_merge_shuffle_with_im_flame")
/* renamed from: X.00Uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C128800Uh {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "notice_entrance_merge_shuffle_with_im", 31744, false) && ABManager.getInstance().getBooleanValue(true, "notice_entrance_merge_shuffle_with_im_flame", 31744, false)) {
            return true;
        }
        return false;
    }
}
