package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301420Bkv {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public float LJIIJ;
    public boolean LJIIJJI;
    public final List<String> LJIIL;
    public int LJIILIIL;

    public C301420Bkv() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Float.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), this.LJIIL, Integer.valueOf(this.LJIILIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C301420Bkv) {
            return CheckNpe.checkEqual(((C301420Bkv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MirrorConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C301420Bkv(String url) {
        LinkedList linkedList = new LinkedList();
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = 1920;
        this.LIZJ = 1080;
        this.LIZLLL = true;
        this.LJ = 60;
        this.LJFF = 8000000;
        this.LJI = 6000000;
        this.LJII = 2000000;
        this.LJIIIIZZ = 7000;
        this.LJIIIZ = 1;
        this.LJIIJ = 1.0f;
        this.LJIIJJI = true;
        this.LJIIL = linkedList;
        this.LJIILIIL = 64414;
    }
}
