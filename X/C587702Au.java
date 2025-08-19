package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C587702Au {

    @SerializedName("producer")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("key")
    public final String LIZJ;

    @SerializedName("source")
    public final String LIZLLL;

    @SerializedName("ratio")
    public final int LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C587702Au) {
            return CheckNpe.checkEqual(((C587702Au) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentInfoData:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public C587702Au() {
        this("feed_aweme", "", "", "cloud", 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C587702Au(String name, String key, int i) {
        this("feed_aweme", name, key, "cloud", i);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
    }

    public C587702Au(String producer, String name, String key, String source, int i) {
        Intrinsics.checkNotNullParameter(producer, "producer");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = producer;
        this.LIZIZ = name;
        this.LIZJ = key;
        this.LIZLLL = source;
        this.LJ = i;
    }
}
