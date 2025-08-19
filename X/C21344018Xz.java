package X;

import Y.ARunnableS17S2100000_44;
import Y.ARunnableS380S0100000_44;
import Y.ARunnableS54S1100000_44;
import android.content.Context;
import com.bytedance.keva.Keva;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS169S1200000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21344018Xz implements C18Y0 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final C18Y0 LIZLLL;
    public final ExecutorService LJ;
    public final Lazy LJFF;

    public final C18Y0 LIZLLL() {
        return (C18Y0) this.LJFF.getValue();
    }

    @Override // X.C18Y0
    public final void apply() {
        this.LIZLLL.apply();
        C18Y0 c18y0LIZLLL = LIZLLL();
        if (c18y0LIZLLL != null) {
            this.LJ.execute(new ARunnableS380S0100000_44(c18y0LIZLLL, 9));
        }
    }

    @Override // X.C18Y0
    public final void commit() {
        this.LIZLLL.commit();
        C18Y0 c18y0LIZLLL = LIZLLL();
        if (c18y0LIZLLL != null) {
            this.LJ.execute(new ARunnableS380S0100000_44(c18y0LIZLLL, 10));
        }
    }

    @Override // X.C18Y0
    public final boolean getBoolean(String str) {
        return this.LIZLLL.getBoolean(str);
    }

    @Override // X.C18Y0
    public final int getInt(String str) {
        return this.LIZLLL.getInt(str);
    }

    @Override // X.C18Y0
    public final C18Y0 erase(String str) {
        this.LIZLLL.erase(str);
        C18Y0 c18y0LIZLLL = LIZLLL();
        if (c18y0LIZLLL != null) {
            this.LJ.execute(new ARunnableS54S1100000_44(c18y0LIZLLL, str, 1));
        }
        return this;
    }

    public C21344018Xz(Context context) {
        boolean z;
        C18Y0 c21399618i7;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = C18WZ.LIZLLL().LJII;
        this.LIZ = z2;
        if (z2 && Keva.isRepoPorted("splash_ad_sp")) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        this.LIZJ = C18WZ.LIZLLL().LJIIIIZZ;
        if (z2 && z) {
            c21399618i7 = new C792400Uvz(context, "splash_ad_sp", false);
        } else {
            c21399618i7 = new C21399618i7(context, "splash_ad_sp");
        }
        this.LIZLLL = c21399618i7;
        this.LJ = C18WZ.LIZIZ();
        this.LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS169S1200000_44(this, context, "splash_ad_sp", 0));
    }

    @Override // X.C18Y0
    public final long getLong(String str, long j) {
        return this.LIZLLL.getLong(str, j);
    }

    @Override // X.C18Y0
    public final String getString(String str, String str2) {
        return this.LIZLLL.getString(str, str2);
    }

    @Override // X.C18Y0
    public final C18Y0 LIZ(final int i, final String str) {
        this.LIZLLL.LIZ(i, str);
        final C18Y0 c18y0LIZLLL = LIZLLL();
        if (c18y0LIZLLL != null) {
            this.LJ.execute(new Runnable() { // from class: X.18Y3
                @Override // java.lang.Runnable
                public final void run() {
                    C18Y0 it = c18y0LIZLLL;
                    String str2 = str;
                    int i2 = i;
                    Intrinsics.checkNotNullParameter(it, "$it");
                    it.LIZ(i2, str2);
                }
            });
        }
        return this;
    }

    @Override // X.C18Y0
    public final C18Y0 LIZIZ(final long j, final String str) {
        this.LIZLLL.LIZIZ(j, str);
        final C18Y0 c18y0LIZLLL = LIZLLL();
        if (c18y0LIZLLL != null) {
            this.LJ.execute(new Runnable() { // from class: X.18Y1
                @Override // java.lang.Runnable
                public final void run() {
                    C18Y0 it = c18y0LIZLLL;
                    String str2 = str;
                    long j2 = j;
                    Intrinsics.checkNotNullParameter(it, "$it");
                    it.LIZIZ(j2, str2);
                }
            });
        }
        return this;
    }

    @Override // X.C18Y0
    public final C18Y0 LIZJ(final String str, final boolean z) {
        this.LIZLLL.LIZJ(str, z);
        final C18Y0 c18y0LIZLLL = LIZLLL();
        if (c18y0LIZLLL != null) {
            this.LJ.execute(new Runnable() { // from class: X.18Y2
                @Override // java.lang.Runnable
                public final void run() {
                    C18Y0 it = c18y0LIZLLL;
                    String str2 = str;
                    boolean z2 = z;
                    Intrinsics.checkNotNullParameter(it, "$it");
                    it.LIZJ(str2, z2);
                }
            });
        }
        return this;
    }

    @Override // X.C18Y0
    public final C18Y0 storeString(String str, String str2) {
        this.LIZLLL.storeString(str, str2);
        C18Y0 c18y0LIZLLL = LIZLLL();
        if (c18y0LIZLLL != null) {
            this.LJ.execute(new ARunnableS17S2100000_44(c18y0LIZLLL, str, str2, 0));
        }
        return this;
    }
}
