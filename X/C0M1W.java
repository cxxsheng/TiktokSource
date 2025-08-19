package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M1W, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M1W {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    public C0M1W() {
        this("我再想想");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopupButtonConf:%s", this.LIZ);
    }

    public C0M1W(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0M1W)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0M1W) obj).LIZ}, new Object[]{this.LIZ});
    }
}
