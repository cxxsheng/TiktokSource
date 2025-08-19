package X;

import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import io.reactivex.Single;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416150GDi extends C0GDD implements ICukaieRawDataFixedIterator<Effect, CategoryEffectModel> {
    public final int LJFF;

    @Override // com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator
    public final Single<Pair<List<Effect>, CategoryEffectModel>> LIZ() {
        return LJI(this.LJFF);
    }

    @Override // com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator
    public final Single<List<Effect>> next() {
        return ICukaieRawDataFixedIterator.DefaultImpls.LIZ(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C416150GDi(Function0<? extends C0GDR> effectPlatform, String panel, int i, C0GDE startCursor, boolean z) {
        super(effectPlatform, panel, startCursor, z);
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        this.LJFF = i;
    }
}
