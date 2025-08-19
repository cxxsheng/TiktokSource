package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.security.PrivateKey;
import java.security.PublicKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529380Kij {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("client_public_key")
    public final String LIZ;
    public final transient PrivateKey LIZIZ;
    public final transient PublicKey LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529380Kij)) {
            return false;
        }
        C529380Kij c529380Kij = (C529380Kij) obj;
        return Intrinsics.areEqual(this.LIZ, c529380Kij.LIZ) && Intrinsics.areEqual(this.LIZIZ, c529380Kij.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c529380Kij.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecretKeyRequest(clientPublicKey=");
        sb.append(this.LIZ);
        sb.append(", first=");
        sb.append(this.LIZIZ);
        sb.append(", second=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C529380Kij(String str, PrivateKey first, PublicKey second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        this.LIZ = str;
        this.LIZIZ = first;
        this.LIZJ = second;
    }
}
