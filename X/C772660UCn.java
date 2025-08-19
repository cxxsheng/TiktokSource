package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772660UCn implements InterfaceC1373650lk0 {
    public final String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1373650lk0
    public final void LJ() {
        this.LIZJ = true;
    }

    @Override // X.InterfaceC1373650lk0
    public final String LJI() {
        return "none-none";
    }

    @Override // X.InterfaceC1373650lk0
    public final String LJIIIIZZ() {
        return "";
    }

    @Override // X.InterfaceC1373650lk0
    public final String getAuthorName() {
        return "";
    }

    @Override // X.InterfaceC1373650lk0
    public final String getCoverUrl() {
        return "";
    }

    @Override // X.InterfaceC1373650lk0
    public final String getId() {
        return "none";
    }

    @Override // X.InterfaceC1373650lk0
    public final String getRequestId() {
        return "";
    }

    @Override // X.InterfaceC1373650lk0
    public final long getSubType() {
        return -1L;
    }

    @Override // X.InterfaceC1373650lk0
    public final long getType() {
        return -1L;
    }

    @Override // X.InterfaceC1373650lk0
    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1373650lk0
    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1373650lk0
    public final boolean LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC1373650lk0
    public final boolean LJIIIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1373650lk0
    public final String getName() {
        return C772110UAk.LIZ();
    }

    @Override // X.InterfaceC1373650lk0
    public final void LIZ(boolean z) {
        this.LIZIZ = z;
    }

    @Override // X.InterfaceC1373650lk0
    public final void LJFF(boolean z) {
        this.LJ = z;
    }

    @Override // X.InterfaceC1373650lk0
    public final void LJII(boolean z) {
        this.LIZLLL = z;
    }

    public C772660UCn(String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        this.LIZ = musicId;
    }
}
