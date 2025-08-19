package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.jvm.JvmStatic;

@NoCache
@ABKey("back_recommend_feed")
/* renamed from: X.13vW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20208713vW {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ() {
        int intValue = ABManager.getInstance().getIntValue(false, "back_recommend_feed", 31744, 1);
        if (intValue == 2) {
            return 0;
        }
        if (intValue != 3) {
            return -1;
        }
        return 1;
    }
}
