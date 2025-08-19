package X;

import com.bytedance.android.live.revlink.link.biz.component.MultiMuteManager;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16s4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20951716s4 implements InterfaceC20951616s3 {
    public final InterfaceC20951616s3 a;

    @Override // X.InterfaceC20951616s3
    public final void LIZ() {
        this.a.LIZ();
    }

    @Override // X.InterfaceC20951616s3
    public final void LIZJ(boolean z, C20909416lF source, boolean z2) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.a.LIZJ(z, source, z2);
    }

    @Override // X.InterfaceC20951616s3
    public final Disposable LIZLLL(InterfaceC20950116ro listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.a.LIZLLL(listener);
    }

    @Override // X.InterfaceC20951616s3
    public final void LJ(boolean z, boolean z2) {
        this.a.LJ(z, z2);
    }

    @Override // X.InterfaceC20951616s3
    public final void LJFF(String str, String str2, boolean z, AbstractC20909216lD source, boolean z2) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.a.LJFF(str, str2, z, source, z2);
    }

    @Override // X.InterfaceC20951616s3
    public final boolean LJI(String str, String str2) {
        return this.a.LJI(str, str2);
    }

    @Override // X.InterfaceC20951616s3
    public final void LJII(InterfaceC20950116ro listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.LJII(listener);
    }

    @Override // X.InterfaceC20951616s3
    public final void LJIIIIZZ(InterfaceC20950116ro listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.LJIIIIZZ(listener);
    }

    @Override // X.InterfaceC20951616s3
    public final void LJIIIZ(String str) {
        this.a.LJIIIZ(str);
    }

    @Override // X.InterfaceC20951616s3
    public final boolean LJIIJ(String linkMicId) {
        Intrinsics.checkNotNullParameter(linkMicId, "linkMicId");
        return this.a.LJIIJ(linkMicId);
    }

    @Override // X.InterfaceC20951616s3
    public final boolean LJIIJJI() {
        return this.a.LJIIJJI();
    }

    @Override // X.InterfaceC20951616s3
    public final void LJIIL(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a.LJIIL(str, z, z2, z3, z4);
    }

    public C20951716s4(MultiMuteManager muteManager) {
        Intrinsics.checkNotNullParameter(muteManager, "muteManager");
        this.a = muteManager;
    }
}
