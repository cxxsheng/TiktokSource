package X;

import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Y5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16Y5 {
    public ExtensionDataRepo LIZ;

    public final boolean LIZ() {
        ExtensionDataRepo extensionDataRepo = this.LIZ;
        if (extensionDataRepo == null) {
            return false;
        }
        Boolean value = extensionDataRepo.getWithStarAtlasOrderPoi().getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(extensionDataRepo.getWithStarAtlasOrderGoods().getValue(), bool) && !Intrinsics.areEqual(extensionDataRepo.getWithStarAtlasOrderLink().getValue(), bool) && !Intrinsics.areEqual(extensionDataRepo.getWithStarAtlasAnchor().getValue(), bool)) {
            return false;
        }
        return true;
    }
}
