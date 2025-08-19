package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380621I0z implements InterfaceC1192920h2V {
    public final C0Z8N LIZ;
    public List<C2380421I0f> LIZIZ;
    public List<C2380421I0f> LIZJ;
    public List<C2380421I0f> LIZLLL;
    public List<C2380421I0f> LJ;
    public List<C2380421I0f> LJFF;
    public boolean LJI;

    @Override // X.InterfaceC1192920h2V
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1192920h2V
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1192920h2V
    public final void LJ() {
    }

    public C2380621I0z(C0Z8N recorderHolder) {
        Intrinsics.checkNotNullParameter(recorderHolder, "recorderHolder");
        this.LIZ = recorderHolder;
    }

    @Override // X.InterfaceC1192920h2V
    public final void LJFF(long j, long j2) {
        List<C2380421I0f> list;
        if (j >= 10 && (list = this.LIZIZ) != null) {
            ((ArrayList) list).add(new C2380421I0f(j, j2));
        }
    }

    @Override // X.InterfaceC1192920h2V
    public final void LJI(long j, long j2) {
        List<C2380421I0f> list;
        if (j >= 10 && (list = this.LIZJ) != null) {
            ((ArrayList) list).add(new C2380421I0f(j, j2));
        }
    }

    @Override // X.InterfaceC1192920h2V
    public final void LIZ(long j, long j2, String str) {
        List<C2380421I0f> list;
        String str2 = str;
        if (j >= 5 && (list = this.LJFF) != null) {
            if (str2 == null) {
                str2 = "";
            }
            ((ArrayList) list).add(new C1G9V(str2, j, j2, null));
        }
    }

    @Override // X.InterfaceC1192920h2V
    public final void LIZIZ(long j, long j2, String str) {
        List<C2380421I0f> list;
        String str2 = str;
        if (j >= 5 && (list = this.LIZLLL) != null) {
            if (str2 == null) {
                str2 = "";
            }
            ((ArrayList) list).add(new C1G9V(str2, j, j2, null));
        }
    }

    @Override // X.InterfaceC1192920h2V
    public final void LJII(long j, long j2, String str) {
        List<C2380421I0f> list;
        String str2 = str;
        if (j >= 5 && (list = this.LJ) != null) {
            if (str2 == null) {
                str2 = "";
            }
            ((ArrayList) list).add(new C1G9V(str2, j, j2, null));
        }
    }
}
