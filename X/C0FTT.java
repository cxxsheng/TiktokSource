package X;

import android.os.Build;
import android.view.View;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTT {
    public static final WeakHashMap<View, C0FTT> LJIJJ = new WeakHashMap<>();
    public final C0FTP LIZ = new C0FTP(4, "captionBar");
    public final C0FTP LIZIZ;
    public final C0FTP LIZJ;
    public final C0FTP LIZLLL;
    public final C0FTP LJ;
    public final C0FTP LJFF;
    public final C0FTP LJI;
    public final C0FTP LJII;
    public final C0FTP LJIIIIZZ;
    public final C0FTQ LJIIIZ;
    public final C0FTQ LJIIJ;
    public final C0FTQ LJIIJJI;
    public final C0FTQ LJIIL;
    public final C0FTQ LJIILIIL;
    public final C0FTQ LJIILJJIL;
    public final C0FTQ LJIILL;
    public final C0FTQ LJIILLIIL;
    public final boolean LJIIZILJ;
    public int LJIJ;
    public final C0FTU LJIJI;

    public final void LIZIZ(WindowInsetsCompat windowInsetsCompat) {
        this.LJIILLIIL.LJFF(C0FTO.LIZIZ(windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime())));
    }

    public C0FTT(View view) {
        boolean zBooleanValue;
        Boolean bool;
        View view2;
        final C0FTP c0ftp = new C0FTP(128, "displayCutout");
        this.LIZIZ = c0ftp;
        final C0FTP c0ftp2 = new C0FTP(WindowInsetsCompat.Type.ime(), "ime");
        this.LIZJ = c0ftp2;
        final C0FTP c0ftp3 = new C0FTP(32, "mandatorySystemGestures");
        this.LIZLLL = c0ftp3;
        this.LJ = new C0FTP(WindowInsetsCompat.Type.navigationBars(), "navigationBars");
        this.LJFF = new C0FTP(WindowInsetsCompat.Type.statusBars(), "statusBars");
        final C0FTP c0ftp4 = new C0FTP(WindowInsetsCompat.Type.systemBars(), "systemBars");
        this.LJI = c0ftp4;
        final C0FTP c0ftp5 = new C0FTP(16, "systemGestures");
        this.LJII = c0ftp5;
        final C0FTP c0ftp6 = new C0FTP(64, "tappableElement");
        this.LJIIIIZZ = c0ftp6;
        final C0FTQ c0ftq = new C0FTQ(C0FTO.LIZIZ(Insets.LIZ), "waterfall");
        this.LJIIIZ = c0ftq;
        final C0F6Z c0f6z = new C0F6Z(c0ftp4, c0ftp2) { // from class: X.0F5t
            public final C0F6Z LIZIZ;
            public final C0F6Z LIZJ;

            public final int hashCode() {
                return this.LIZIZ.hashCode() + (this.LIZJ.hashCode() * 31);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('(');
                sb.append(this.LIZIZ);
                sb.append(" ∪ ");
                sb.append(this.LIZJ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            @Override // X.C0F6Z
            public final int LIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
                return Math.max(this.LIZIZ.LIZ(interfaceC371120Ea3), this.LIZJ.LIZ(interfaceC371120Ea3));
            }

            @Override // X.C0F6Z
            public final int LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
                return Math.max(this.LIZIZ.LIZIZ(interfaceC371120Ea3), this.LIZJ.LIZIZ(interfaceC371120Ea3));
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C388700F5t)) {
                    return false;
                }
                C388700F5t c388700F5t = (C388700F5t) obj;
                if (Intrinsics.areEqual(c388700F5t.LIZIZ, this.LIZIZ) && Intrinsics.areEqual(c388700F5t.LIZJ, this.LIZJ)) {
                    return true;
                }
                return false;
            }

            {
                this.LIZIZ = c0ftp4;
                this.LIZJ = c0ftp2;
            }

            @Override // X.C0F6Z
            public final int LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
                return Math.max(this.LIZIZ.LIZJ(interfaceC371120Ea3, layoutDirection), this.LIZJ.LIZJ(interfaceC371120Ea3, layoutDirection));
            }

            @Override // X.C0F6Z
            public final int LIZLLL(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
                return Math.max(this.LIZIZ.LIZLLL(interfaceC371120Ea3, layoutDirection), this.LIZJ.LIZLLL(interfaceC371120Ea3, layoutDirection));
            }
        };
        new C0F6Z(c0f6z, c0ftp) { // from class: X.0F5t
            public final C0F6Z LIZIZ;
            public final C0F6Z LIZJ;

            public final int hashCode() {
                return this.LIZIZ.hashCode() + (this.LIZJ.hashCode() * 31);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('(');
                sb.append(this.LIZIZ);
                sb.append(" ∪ ");
                sb.append(this.LIZJ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            @Override // X.C0F6Z
            public final int LIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
                return Math.max(this.LIZIZ.LIZ(interfaceC371120Ea3), this.LIZJ.LIZ(interfaceC371120Ea3));
            }

            @Override // X.C0F6Z
            public final int LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
                return Math.max(this.LIZIZ.LIZIZ(interfaceC371120Ea3), this.LIZJ.LIZIZ(interfaceC371120Ea3));
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C388700F5t)) {
                    return false;
                }
                C388700F5t c388700F5t = (C388700F5t) obj;
                if (Intrinsics.areEqual(c388700F5t.LIZIZ, this.LIZIZ) && Intrinsics.areEqual(c388700F5t.LIZJ, this.LIZJ)) {
                    return true;
                }
                return false;
            }

            {
                this.LIZIZ = c0f6z;
                this.LIZJ = c0ftp;
            }

            @Override // X.C0F6Z
            public final int LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
                return Math.max(this.LIZIZ.LIZJ(interfaceC371120Ea3, layoutDirection), this.LIZJ.LIZJ(interfaceC371120Ea3, layoutDirection));
            }

            @Override // X.C0F6Z
            public final int LIZLLL(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
                return Math.max(this.LIZIZ.LIZLLL(interfaceC371120Ea3, layoutDirection), this.LIZJ.LIZLLL(interfaceC371120Ea3, layoutDirection));
            }
        };
        final C0F6Z c0f6z2 = new C0F6Z(c0ftp6, c0ftp3) { // from class: X.0F5t
            public final C0F6Z LIZIZ;
            public final C0F6Z LIZJ;

            public final int hashCode() {
                return this.LIZIZ.hashCode() + (this.LIZJ.hashCode() * 31);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('(');
                sb.append(this.LIZIZ);
                sb.append(" ∪ ");
                sb.append(this.LIZJ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            @Override // X.C0F6Z
            public final int LIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
                return Math.max(this.LIZIZ.LIZ(interfaceC371120Ea3), this.LIZJ.LIZ(interfaceC371120Ea3));
            }

            @Override // X.C0F6Z
            public final int LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
                return Math.max(this.LIZIZ.LIZIZ(interfaceC371120Ea3), this.LIZJ.LIZIZ(interfaceC371120Ea3));
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C388700F5t)) {
                    return false;
                }
                C388700F5t c388700F5t = (C388700F5t) obj;
                if (Intrinsics.areEqual(c388700F5t.LIZIZ, this.LIZIZ) && Intrinsics.areEqual(c388700F5t.LIZJ, this.LIZJ)) {
                    return true;
                }
                return false;
            }

            {
                this.LIZIZ = c0ftp6;
                this.LIZJ = c0ftp3;
            }

            @Override // X.C0F6Z
            public final int LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
                return Math.max(this.LIZIZ.LIZJ(interfaceC371120Ea3, layoutDirection), this.LIZJ.LIZJ(interfaceC371120Ea3, layoutDirection));
            }

            @Override // X.C0F6Z
            public final int LIZLLL(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
                return Math.max(this.LIZIZ.LIZLLL(interfaceC371120Ea3, layoutDirection), this.LIZJ.LIZLLL(interfaceC371120Ea3, layoutDirection));
            }
        };
        final C0F6Z c0f6z3 = new C0F6Z(c0f6z2, c0ftp5) { // from class: X.0F5t
            public final C0F6Z LIZIZ;
            public final C0F6Z LIZJ;

            public final int hashCode() {
                return this.LIZIZ.hashCode() + (this.LIZJ.hashCode() * 31);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('(');
                sb.append(this.LIZIZ);
                sb.append(" ∪ ");
                sb.append(this.LIZJ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            @Override // X.C0F6Z
            public final int LIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
                return Math.max(this.LIZIZ.LIZ(interfaceC371120Ea3), this.LIZJ.LIZ(interfaceC371120Ea3));
            }

            @Override // X.C0F6Z
            public final int LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
                return Math.max(this.LIZIZ.LIZIZ(interfaceC371120Ea3), this.LIZJ.LIZIZ(interfaceC371120Ea3));
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C388700F5t)) {
                    return false;
                }
                C388700F5t c388700F5t = (C388700F5t) obj;
                if (Intrinsics.areEqual(c388700F5t.LIZIZ, this.LIZIZ) && Intrinsics.areEqual(c388700F5t.LIZJ, this.LIZJ)) {
                    return true;
                }
                return false;
            }

            {
                this.LIZIZ = c0f6z2;
                this.LIZJ = c0ftp5;
            }

            @Override // X.C0F6Z
            public final int LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
                return Math.max(this.LIZIZ.LIZJ(interfaceC371120Ea3, layoutDirection), this.LIZJ.LIZJ(interfaceC371120Ea3, layoutDirection));
            }

            @Override // X.C0F6Z
            public final int LIZLLL(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
                return Math.max(this.LIZIZ.LIZLLL(interfaceC371120Ea3, layoutDirection), this.LIZJ.LIZLLL(interfaceC371120Ea3, layoutDirection));
            }
        };
        new C0F6Z(c0f6z3, c0ftq) { // from class: X.0F5t
            public final C0F6Z LIZIZ;
            public final C0F6Z LIZJ;

            public final int hashCode() {
                return this.LIZIZ.hashCode() + (this.LIZJ.hashCode() * 31);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('(');
                sb.append(this.LIZIZ);
                sb.append(" ∪ ");
                sb.append(this.LIZJ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            @Override // X.C0F6Z
            public final int LIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
                return Math.max(this.LIZIZ.LIZ(interfaceC371120Ea3), this.LIZJ.LIZ(interfaceC371120Ea3));
            }

            @Override // X.C0F6Z
            public final int LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3) {
                return Math.max(this.LIZIZ.LIZIZ(interfaceC371120Ea3), this.LIZJ.LIZIZ(interfaceC371120Ea3));
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C388700F5t)) {
                    return false;
                }
                C388700F5t c388700F5t = (C388700F5t) obj;
                if (Intrinsics.areEqual(c388700F5t.LIZIZ, this.LIZIZ) && Intrinsics.areEqual(c388700F5t.LIZJ, this.LIZJ)) {
                    return true;
                }
                return false;
            }

            {
                this.LIZIZ = c0f6z3;
                this.LIZJ = c0ftq;
            }

            @Override // X.C0F6Z
            public final int LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
                return Math.max(this.LIZIZ.LIZJ(interfaceC371120Ea3, layoutDirection), this.LIZJ.LIZJ(interfaceC371120Ea3, layoutDirection));
            }

            @Override // X.C0F6Z
            public final int LIZLLL(InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection) {
                return Math.max(this.LIZIZ.LIZLLL(interfaceC371120Ea3, layoutDirection), this.LIZJ.LIZLLL(interfaceC371120Ea3, layoutDirection));
            }
        };
        this.LJIIJ = C0FTS.LIZ(4, "captionBarIgnoringVisibility");
        this.LJIIJJI = C0FTS.LIZ(WindowInsetsCompat.Type.navigationBars(), "navigationBarsIgnoringVisibility");
        this.LJIIL = C0FTS.LIZ(WindowInsetsCompat.Type.statusBars(), "statusBarsIgnoringVisibility");
        this.LJIILIIL = C0FTS.LIZ(WindowInsetsCompat.Type.systemBars(), "systemBarsIgnoringVisibility");
        this.LJIILJJIL = C0FTS.LIZ(64, "tappableElementIgnoringVisibility");
        this.LJIILL = C0FTS.LIZ(WindowInsetsCompat.Type.ime(), "imeAnimationTarget");
        this.LJIILLIIL = C0FTS.LIZ(WindowInsetsCompat.Type.ime(), "imeAnimationSource");
        Object parent = view.getParent();
        Object tag = null;
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            tag = view2.getTag(R.id.exw);
        }
        if ((tag instanceof Boolean) && (bool = (Boolean) tag) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.LJIIZILJ = zBooleanValue;
        this.LJIJI = new C0FTU(this);
    }

    public static void LIZ(C0FTT c0ftt, WindowInsetsCompat windowInsetsCompat) {
        Insets insetsLIZJ;
        c0ftt.LIZ.LJFF(windowInsetsCompat, 0);
        c0ftt.LIZJ.LJFF(windowInsetsCompat, 0);
        c0ftt.LIZIZ.LJFF(windowInsetsCompat, 0);
        c0ftt.LJ.LJFF(windowInsetsCompat, 0);
        c0ftt.LJFF.LJFF(windowInsetsCompat, 0);
        c0ftt.LJI.LJFF(windowInsetsCompat, 0);
        c0ftt.LJII.LJFF(windowInsetsCompat, 0);
        c0ftt.LJIIIIZZ.LJFF(windowInsetsCompat, 0);
        c0ftt.LIZLLL.LJFF(windowInsetsCompat, 0);
        c0ftt.LJIIJ.LJFF(C0FTO.LIZIZ(windowInsetsCompat.getInsetsIgnoringVisibility(4)));
        c0ftt.LJIIJJI.LJFF(C0FTO.LIZIZ(windowInsetsCompat.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.navigationBars())));
        c0ftt.LJIIL.LJFF(C0FTO.LIZIZ(windowInsetsCompat.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.statusBars())));
        c0ftt.LJIILIIL.LJFF(C0FTO.LIZIZ(windowInsetsCompat.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars())));
        c0ftt.LJIILJJIL.LJFF(C0FTO.LIZIZ(windowInsetsCompat.getInsetsIgnoringVisibility(64)));
        C1CFC displayCutout = windowInsetsCompat.getDisplayCutout();
        if (displayCutout != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                insetsLIZJ = Insets.LIZJ(C0FTW.LIZIZ(displayCutout.LIZ));
            } else {
                insetsLIZJ = Insets.LIZ;
            }
            c0ftt.LJIIIZ.LJFF(C0FTO.LIZIZ(insetsLIZJ));
        }
        C0FQP.LIZLLL();
    }
}
