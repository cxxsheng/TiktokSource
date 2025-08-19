package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958790aws {

    @SerializedName("id")
    public int LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958790aws) {
            return CheckNpe.checkEqual(((C958790aws) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockWord:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C958790aws(int i, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = i;
        this.LIZIZ = content;
    }
}
