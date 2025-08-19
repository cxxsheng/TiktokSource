package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.kmp.image.options.AndroidFrescoImageConfigurator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F7s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389210F7s {
    public final ParcelableSnapshotMutableState LIZ;
    public final ParcelableSnapshotMutableState LIZIZ;
    public final ParcelableSnapshotMutableState LIZJ;
    public final ParcelableSnapshotMutableState LIZLLL;
    public final ParcelableSnapshotMutableState LJ;
    public final ParcelableSnapshotMutableState LJFF;
    public final ParcelableSnapshotMutableState LJI;
    public final ParcelableSnapshotMutableState LJII;
    public AndroidFrescoImageConfigurator LJIIIIZZ;

    public final void LIZ() {
        this.LIZJ.setValue(new C389220F7t());
    }

    public C389210F7s() {
        C0F4K c0f4k = C0F4K.LIZJ;
        C388910F6o.LJIILIIL();
        this.LIZ = C388910F6o.LJ(c0f4k, C385960Exz.LIZ);
        C0F82 c0f82 = C0F82.LIZ;
        C388910F6o.LJIILIIL();
        this.LIZIZ = C388910F6o.LJ(c0f82, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LIZJ = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LIZLLL = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJFF = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJI = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJII = C388910F6o.LJ(null, C385960Exz.LIZ);
    }

    public final void LIZIZ(InterfaceC1883870z0w imageLoadListener) {
        Intrinsics.checkNotNullParameter(imageLoadListener, "imageLoadListener");
        this.LJI.setValue(imageLoadListener);
    }

    public final void LIZJ(C387950F2w loadingPlaceHolder) {
        Intrinsics.checkNotNullParameter(loadingPlaceHolder, "loadingPlaceHolder");
        this.LJ.setValue(loadingPlaceHolder);
    }

    public final void LIZLLL(C0F4K scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        this.LIZ.setValue(scaleType);
    }
}
