package X;

import com.ss.android.ugc.aweme.im.service.model.CloneXVirtualImage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ARV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ARV extends C1ARU {
    public final String LIZ;
    public final CloneXVirtualImage LIZIZ;

    @Override // X.C1ARU
    public final String LIZ() {
        return this.LIZ;
    }

    public C1ARV(String interactName, CloneXVirtualImage cloneXVirtualImages) {
        Intrinsics.checkNotNullParameter(interactName, "interactName");
        Intrinsics.checkNotNullParameter(cloneXVirtualImages, "cloneXVirtualImages");
        this.LIZ = interactName;
        this.LIZIZ = cloneXVirtualImages;
    }
}
