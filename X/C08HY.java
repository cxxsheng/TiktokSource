package X;

import com.ss.android.ugc.aweme.im.group.api.model.common.GroupUserCapability;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08HY, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HY {
    public static final C08HY LIZ = new C08HY();

    public final boolean LIZ(GroupUserCapability capability) {
        String str;
        Intrinsics.checkNotNullParameter(capability, "capability");
        Map<String, String> map = C0FQE.LIZIZ().groupShowConfig;
        if (map != null) {
            str = map.get(capability.getKey());
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, capability.getExpectedValue());
    }
}
