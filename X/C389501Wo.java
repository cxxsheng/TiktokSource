package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Deprecated;

@Deprecated(message = "和author沟通，此实验预期下线，后续可以删除")
@ABKey("search_mix_quick_performance_opt")
/* renamed from: X.01Wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C389501Wo {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_mix_quick_performance_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
