package X;

import android.text.TextUtils;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414610G7k {
    public static final int LIZ(InterfaceC700130RRo interfaceC700130RRo, Effect effect) {
        List<Effect> effects;
        Intrinsics.checkNotNullParameter(interfaceC700130RRo, "<this>");
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<EffectCategoryModel> listLIZIZ = C414600G7j.LIZIZ(interfaceC700130RRo.LJJIJIIJIL().LJIIIZ());
        int iLIZJ = C701110RVi.LIZJ(interfaceC700130RRo);
        if (listLIZIZ.size() <= iLIZJ) {
            return -1;
        }
        CategoryEffectModel categoryEffectModelLIZ = C414600G7j.LIZ(interfaceC700130RRo.LJJIJIIJIL().LJIIIZ(), listLIZIZ.get(iLIZJ).getKey());
        if (categoryEffectModelLIZ != null) {
            effects = categoryEffectModelLIZ.getEffects();
        } else {
            effects = null;
        }
        if (effects != null && !effects.isEmpty() && TextUtils.equals(effect.getEffectId(), effects.get(0).getEffectId())) {
            return -1;
        }
        interfaceC700130RRo.LJIJJLI(new C0G7Y(CollectionsKt__CollectionsJVMKt.listOf(effect), iLIZJ, 0, 28));
        return iLIZJ;
    }
}
