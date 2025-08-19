package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789270wYM implements InterfaceC348701Gw {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1789270wYM) {
            return CheckNpe.checkEqual(((C1789270wYM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PzServiceConfigEntity:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1789270wYM(String key, String hash, String content, String domain) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.LIZ = key;
        this.LIZIZ = 1;
        this.LIZJ = hash;
        this.LIZLLL = content;
        this.LJ = domain;
        this.LJFF = "";
    }
}
