package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("aweme_feed_more_xigua_video")
/* renamed from: X.01Jz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C356801Jz {
    public static Integer LIZ;

    static {
        new C356801Jz();
    }

    @JvmStatic
    public static final int LIZ() {
        if (LIZ == null) {
            LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "aweme_feed_more_xigua_video", 31744, 3));
        }
        Integer num = LIZ;
        Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
        return num.intValue();
    }
}
