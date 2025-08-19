package X;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0Qvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690470Qvy {
    public final C692300Qyv<Pair<Boolean, Boolean>> LIZ;
    public final C692300Qyv<Boolean> LIZIZ;
    public final C692300Qyv<Boolean> LIZJ;
    public final C692300Qyv<Pair<Float, Float>> LIZLLL;
    public final C694510R5y<Void> LJ;
    public final C692300Qyv<Boolean> LJFF;
    public final C692300Qyv<AVMusic> LJI;
    public final C692300Qyv<Integer> LJII;
    public final C694510R5y<Boolean> LJIIIIZZ;
    public final C692300Qyv<Boolean> LJIIIZ;
    public final C694510R5y<Integer> LJIIJ;
    public final C694510R5y<String> LJIIJJI;
    public final C694510R5y<Boolean> LJIIL;

    public C690470Qvy() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C690470Qvy) {
            return CheckNpe.checkEqual(((C690470Qvy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChooseMusicStates:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C690470Qvy(Object obj) {
        Boolean bool = Boolean.FALSE;
        C692300Qyv<Pair<Boolean, Boolean>> c692300Qyv = new C692300Qyv<>(TuplesKt.to(bool, bool));
        C692300Qyv<Boolean> c692300Qyv2 = new C692300Qyv<>(bool);
        C692300Qyv<Boolean> c692300Qyv3 = new C692300Qyv<>(bool);
        C692300Qyv<Pair<Float, Float>> c692300Qyv4 = new C692300Qyv<>(null);
        C694510R5y<Void> c694510R5y = new C694510R5y<>();
        Boolean bool2 = Boolean.TRUE;
        C692300Qyv<Boolean> c692300Qyv5 = new C692300Qyv<>(bool2);
        C692300Qyv<AVMusic> c692300Qyv6 = new C692300Qyv<>(null);
        C692300Qyv<Integer> c692300Qyv7 = new C692300Qyv<>(Integer.MIN_VALUE);
        C694510R5y<Boolean> c694510R5y2 = new C694510R5y<>();
        C692300Qyv<Boolean> c692300Qyv8 = new C692300Qyv<>(bool2);
        C694510R5y<Integer> c694510R5y3 = new C694510R5y<>();
        C694510R5y<String> c694510R5y4 = new C694510R5y<>();
        C694510R5y<Boolean> c694510R5y5 = new C694510R5y<>();
        this.LIZ = c692300Qyv;
        this.LIZIZ = c692300Qyv2;
        this.LIZJ = c692300Qyv3;
        this.LIZLLL = c692300Qyv4;
        this.LJ = c694510R5y;
        this.LJFF = c692300Qyv5;
        this.LJI = c692300Qyv6;
        this.LJII = c692300Qyv7;
        this.LJIIIIZZ = c694510R5y2;
        this.LJIIIZ = c692300Qyv8;
        this.LJIIJ = c694510R5y3;
        this.LJIIJJI = c694510R5y4;
        this.LJIIL = c694510R5y5;
    }
}
