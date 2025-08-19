package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.06qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1776106qi {
    public final int LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1776106qi) {
            return CheckNpe.checkEqual(((C1776106qi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BannerH5RoomStatusChangeEvent:%s,%s,%s", LIZ());
    }

    public C1776106qi(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = 1;
        this.LIZIZ = "cny_task_reward";
        this.LIZJ = data;
    }
}
