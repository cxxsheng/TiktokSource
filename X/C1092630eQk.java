package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("jingxuan_auto_play_enable")
/* renamed from: X.0eQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092630eQk {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "jingxuan_auto_play_enable", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
