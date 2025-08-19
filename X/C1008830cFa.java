package X;

import android.os.Bundle;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008830cFa {
    public final transient int LIZ;

    @SerializedName("pull_type")
    public int LIZIZ;
    public transient String LIZJ;
    public final transient Map<String, String> LIZLLL;
    public final transient int LJ;
    public final transient Bundle LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF};
    }

    public final void LIZJ() {
        this.LIZIZ = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1008830cFa) {
            return CheckNpe.checkEqual(((C1008830cFa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FullFeedReqeust:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1008830cFa() {
        this(0, 0, "", new LinkedHashMap(), -1, new Bundle());
    }

    public C1008830cFa(int i, int i2, String path, Map<String, String> extra, int i3, Bundle arguments) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = path;
        this.LIZLLL = extra;
        this.LJ = i3;
        this.LJFF = arguments;
    }
}
