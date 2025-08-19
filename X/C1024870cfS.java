package X;

import com.ss.android.ugc.aweme.familiar.notice.FTDShowResult;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024870cfS {
    public final FamiliarDotType LIZ;
    public final List<FTDShowResult> LIZIZ;
    public int LIZJ;
    public C1024850cfQ LIZLLL;

    public final boolean LIZ() {
        if (this.LIZIZ.contains(FTDShowResult.BASE_DOT_SUCCESS) && this.LIZJ > 0) {
            return true;
        }
        return false;
    }

    public C1024870cfS(FamiliarDotType type, List shownDotType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(shownDotType, "shownDotType");
        this.LIZ = type;
        this.LIZIZ = shownDotType;
        this.LIZJ = 0;
        this.LIZLLL = null;
    }
}
