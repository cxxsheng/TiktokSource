package X;

import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import kotlin.Pair;

/* renamed from: X.0R1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693480R1z {
    public static final String LIZ(Pair<? extends FilterBean, C0R72> pair) {
        if (pair == null) {
            return null;
        }
        EffectCategoryResponse effectCategoryResponseLIZ = C0SYF.LIZ(pair.getFirst(), pair.getSecond().LIZIZ.LJIIL());
        if (effectCategoryResponseLIZ == null) {
            return null;
        }
        return effectCategoryResponseLIZ.getName();
    }
}
