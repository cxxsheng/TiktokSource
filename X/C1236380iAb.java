package X;

import android.content.Intent;
import android.net.Uri;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Future;

/* renamed from: X.0iAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236380iAb {
    public final String LIZ;
    public final Intent LIZIZ;
    public final long LIZJ;
    public String LIZLLL;
    public final String LJ;
    public C1236740iBB LJFF;
    public C1236200iAJ LJI;
    public C1236830iBK LJII;
    public String LJIIIIZZ;
    public Throwable LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public Long LJIILIIL;
    public Map<String, ? extends Object> LJIILJJIL;
    public Uri LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public final Map<String, Object> LJIJJ;
    public final Map<String, Long> LJIJJLI;
    public String LJIL;
    public String LJJ;
    public Future<List<String>> LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public final String LJJIII;

    public C1236380iAb() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIJJ, this.LJIJJLI, this.LJIL, this.LJJ, this.LJJI, this.LJJIFFI, this.LJJII, this.LJJIII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236380iAb) {
            return CheckNpe.checkEqual(((C1236380iAb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JumpEvent:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1236380iAb(Intent intent, long j, String str, String str2, String str3, String str4, String str5, String str6) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = "launch_activity";
        this.LIZIZ = intent;
        this.LIZJ = j;
        this.LIZLLL = "";
        this.LJ = str;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = null;
        this.LJIIJ = str3;
        this.LJIIJJI = "";
        this.LJIIL = "binder_hook";
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIJJ = null;
        this.LJIJJLI = linkedHashMap;
        this.LJIL = "internal";
        this.LJJ = "not_pop";
        this.LJJI = null;
        this.LJJIFFI = str4;
        this.LJJII = str5;
        this.LJJIII = str6;
    }
}
