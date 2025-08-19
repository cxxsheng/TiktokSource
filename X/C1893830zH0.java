package X;

import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.loader.SmartImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zH0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893830zH0 implements InterfaceC1893820zGz {
    public final List<InterfaceC1893820zGz> LIZ = new ArrayList();

    @Override // X.InterfaceC1893820zGz
    public final void LIZJ() {
        Iterator<InterfaceC1893820zGz> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    public final void LIZLLL(InterfaceC1893820zGz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZ).add(listener);
    }

    @Override // X.InterfaceC1893820zGz
    public final void LIZIZ(SmartImageView coverView) {
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        Iterator<InterfaceC1893820zGz> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(coverView);
        }
    }

    @Override // X.InterfaceC1893820zGz
    public final void LIZ(SmartImageView coverView, ImageInfo imageInfo) {
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        Iterator<InterfaceC1893820zGz> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(coverView, imageInfo);
        }
    }
}
