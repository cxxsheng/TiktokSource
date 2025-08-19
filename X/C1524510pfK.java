package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524510pfK extends C1524290pey {
    public static final /* synthetic */ int LIZIZ = 0;
    public final JSONObject LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GlobalConfigModel:%s", this.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1524510pfK(JSONObject data) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524510pfK)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1524510pfK) obj).LIZ}, new Object[]{this.LIZ});
    }
}
