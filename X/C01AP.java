package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_mix_photo_album_quick_strategy")
/* renamed from: X.01AP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AP {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_mix_photo_album_quick_strategy", 31744, 1) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
