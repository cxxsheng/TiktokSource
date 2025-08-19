package X;

import com.bytedance.keva.Keva;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mG7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393560mG7 {
    public final HashSet<String> LIZ = new HashSet<>();

    public final boolean LIZ(String resourceId, String str, List tags) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(tags, "tags");
        if (!tags.contains("new") || str == null) {
            return false;
        }
        Keva keva = C1392610mEa.LIZ;
        String string = C1392610mEa.LIZ.getString(resourceId, "0");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (str.compareTo(string) <= 0) {
            return false;
        }
        this.LIZ.add(resourceId);
        return true;
    }
}
