package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C587802Av {

    @SerializedName("producer")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("key")
    public final String LIZJ;

    @SerializedName("source")
    public final String LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C587802Av) {
            return CheckNpe.checkEqual(((C587802Av) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentInfoDataV2:%s,%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public C587802Av() {
        this("feed_aweme", "", "", "cloud");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C587802Av(String name, String key) {
        this("feed_aweme", name, key, "cloud");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
    }

    public C587802Av(String producer, String name, String key, String source) {
        Intrinsics.checkNotNullParameter(producer, "producer");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = producer;
        this.LIZIZ = name;
        this.LIZJ = key;
        this.LIZLLL = source;
    }
}
