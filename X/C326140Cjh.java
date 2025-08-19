package X;

import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cjh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326140Cjh extends VOIdentifier {
    public final String b;
    public final Map<?, ?> c;

    public final Object[] LIZ() {
        return new Object[]{this.b, this.c};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C326140Cjh) {
            return CheckNpe.checkEqual(((C326140Cjh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshEpVO:%s,%s", LIZ());
    }

    public C326140Cjh(String name, Map<?, ?> data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        this.b = name;
        this.c = data;
    }
}
