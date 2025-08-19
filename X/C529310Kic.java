package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529310Kic {

    @SerializedName("namespace")
    public final String LIZ;

    @SerializedName(MiPushCommandMessage.KEY_COMMAND)
    public final String LIZIZ;

    @SerializedName("key")
    public final String LIZJ;

    @SerializedName("value")
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C529310Kic) {
            return CheckNpe.checkEqual(((C529310Kic) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonKVStorageReq:%s,%s,%s,%s", LIZ());
    }

    public C529310Kic() {
        this("", "", "", "");
    }

    public C529310Kic(String namespace, String command, String key, String value) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = namespace;
        this.LIZIZ = command;
        this.LIZJ = key;
        this.LIZLLL = value;
    }
}
