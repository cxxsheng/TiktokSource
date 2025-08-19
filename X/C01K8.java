package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01K8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01K8 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECMallFeedTitleVO:%s", this.LIZ);
    }

    public C01K8(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01K8)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01K8) obj).LIZ}, new Object[]{this.LIZ});
    }
}
