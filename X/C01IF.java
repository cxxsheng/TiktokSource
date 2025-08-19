package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01IF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IF {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> LIZ;

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BannerGiftInfoExtra:%s", this.LIZ);
    }

    public C01IF(Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = extra;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01IF)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01IF) obj).LIZ}, new Object[]{this.LIZ});
    }
}
