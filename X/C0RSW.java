package X;

import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RSW {
    public final InterfaceC700130RRo LIZ;
    public final InterfaceC691960QyN LIZIZ;
    public final IStickerMob LIZJ;
    public final InterfaceC700260RSb LIZLLL;
    public final InterfaceC708930Rke LJ;
    public final C1825290xUS LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0RSW) {
            return CheckNpe.checkEqual(((C0RSW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerDependency$Required:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0RSW(InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, IStickerMob stickerMobHelper, InterfaceC700260RSb stickerMonitor, InterfaceC708930Rke tagHandler, C1825290xUS stickerViewConfigure) {
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(stickerMobHelper, "stickerMobHelper");
        Intrinsics.checkNotNullParameter(stickerMonitor, "stickerMonitor");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        this.LIZ = stickerDataManager;
        this.LIZIZ = clickController;
        this.LIZJ = stickerMobHelper;
        this.LIZLLL = stickerMonitor;
        this.LJ = tagHandler;
        this.LJFF = stickerViewConfigure;
    }
}
