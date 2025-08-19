package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07IZ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07IZ {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZ;

    @SerializedName(alternate = {"create_time"}, value = "createtime")
    public final long LIZIZ;

    @SerializedName("duration")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C07IZ) {
            return CheckNpe.checkEqual(((C07IZ) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdminSendPrompt:%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C07IZ(String content, long j, int i) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
