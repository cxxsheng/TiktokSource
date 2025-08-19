package X;

import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.model.vo.AIFusionKeywordType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419700GQz {
    public static final C419680GQx LIZ(C419690GQy c419690GQy) {
        Intrinsics.checkNotNullParameter(c419690GQy, "<this>");
        String strLIZIZ = c419690GQy.LIZIZ();
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        String strLIZ = c419690GQy.LIZ();
        if (strLIZ != null) {
            str = strLIZ;
        }
        return new C419680GQx(strLIZIZ, str, c419690GQy.LIZJ(), AIFusionKeywordType.SERVER, 40);
    }
}
