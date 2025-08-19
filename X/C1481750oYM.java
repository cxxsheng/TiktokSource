package X;

import com.bytedance.android.live.schema.convert.HybridType;
import com.bytedance.android.live.schema.convert.HybridUiType;
import com.bytedance.android.live.schema.convert.PopupGraType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481750oYM {
    public final HybridType LIZ;
    public final HybridUiType LIZIZ;
    public final PopupGraType LIZJ;

    public /* synthetic */ C1481750oYM(HybridType hybridType, HybridUiType hybridUiType) {
        this(hybridType, hybridUiType, PopupGraType.OTHER);
    }

    public C1481750oYM(HybridType hybridType, HybridUiType hybridUiType, PopupGraType popupGraType) {
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        Intrinsics.checkNotNullParameter(hybridUiType, "hybridUiType");
        Intrinsics.checkNotNullParameter(popupGraType, "popupGraType");
        this.LIZ = hybridType;
        this.LIZIZ = hybridUiType;
        this.LIZJ = popupGraType;
    }
}
