package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10GH, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10GH {
    public static final C10GG LJ = new C10GH() { // from class: X.10GG
        @Override // X.C10GH
        public final void LJ() {
        }
    };
    public C10GH LIZ;
    public C10GH LIZIZ;
    public C10GH LIZJ;
    public C10GH LIZLLL;

    public abstract void LJ();

    public C10GH LIZIZ() {
        return this.LIZJ;
    }

    public C10GH LIZJ() {
        return this.LIZLLL;
    }

    public C10GH LIZLLL() {
        return this.LIZ;
    }

    public static Activity LIZ() {
        return AppMonitor.INSTANCE.getCurrentActivity();
    }

    public C10GH() {
        C10GG c10gg = LJ;
        this.LIZ = c10gg;
        this.LIZIZ = c10gg;
        this.LIZJ = c10gg;
        this.LIZLLL = c10gg;
    }

    public void LJFF(C10GH c10gh) {
        Intrinsics.checkNotNullParameter(c10gh, "<set-?>");
        this.LIZJ = c10gh;
    }

    public void LJI(C10GH c10gh) {
        Intrinsics.checkNotNullParameter(c10gh, "<set-?>");
        this.LIZLLL = c10gh;
    }

    public void LJII(C10GH c10gh) {
        Intrinsics.checkNotNullParameter(c10gh, "<set-?>");
        this.LIZ = c10gh;
    }
}
