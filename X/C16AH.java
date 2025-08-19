package X;

import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag;
import com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16AH, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16AH {
    public static C16A4 LIZ() {
        C16A4 c16a4 = C16A4.LJFF;
        String uniqueId = c16a4.LIZ;
        boolean z = c16a4.LIZIZ;
        long j = c16a4.LIZJ;
        List<AnchorIntentionAction> extendActions = c16a4.LIZLLL;
        List<MinorTag> tags = c16a4.LJ;
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(extendActions, "extendActions");
        Intrinsics.checkNotNullParameter(tags, "tags");
        return new C16A4(j, extendActions, tags, uniqueId, z);
    }
}
