package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mGQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393750mGQ implements InterfaceC1394070mGw {
    public final /* synthetic */ C1393200mFX LIZ;

    public C1393750mGQ(C1393200mFX c1393200mFX) {
        this.LIZ = c1393200mFX;
    }

    @Override // X.InterfaceC1394070mGw
    public final void LJFF(List paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        InterfaceC1393770mGS beautyViewListener = this.LIZ.LIZIZ.getBeautyViewListener();
        if (beautyViewListener != null) {
            beautyViewListener.LJFF(paths);
        }
    }

    @Override // X.InterfaceC1394070mGw
    public final void LJ(List oldPaths, List newPaths) {
        Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
        Intrinsics.checkNotNullParameter(newPaths, "newPaths");
        InterfaceC1393770mGS beautyViewListener = this.LIZ.LIZIZ.getBeautyViewListener();
        if (beautyViewListener != null) {
            beautyViewListener.LJ(oldPaths, newPaths);
        }
    }
}
