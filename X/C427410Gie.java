package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("ban_music_change_use_new_process")
/* renamed from: X.0Gie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427410Gie {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ban_music_change_use_new_process", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
