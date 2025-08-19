package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07aB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1928407aB {

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public final Number LIZ;

    @SerializedName("expire")
    public final Number LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1928407aB) {
            return CheckNpe.checkEqual(((C1928407aB) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ToolbarTipConfig:%s,%s", LIZJ());
    }

    public final Number LIZ() {
        return this.LIZIZ;
    }

    public final Number LIZIZ() {
        return this.LIZ;
    }

    public C1928407aB() {
        this(-1, -1);
    }

    public C1928407aB(Number messageType, Number expire) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(expire, "expire");
        this.LIZ = messageType;
        this.LIZIZ = expire;
    }
}
