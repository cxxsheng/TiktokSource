package X;

import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import com.ss.android.ugc.tools.repository.internal.fetcher.EffectPlatformProviderIteratorsKt;
import io.reactivex.Single;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416140GDh extends C0GDH implements ICukaieRawDataFixedIterator<ProviderEffect, ProviderEffectModel> {
    public final int LJI;

    @Override // com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator
    public final Single<Pair<List<ProviderEffect>, ProviderEffectModel>> LIZ() {
        return LJI(this.LJI);
    }

    @Override // com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator
    public final Single<List<ProviderEffect>> next() {
        return ICukaieRawDataFixedIterator.DefaultImpls.LIZ(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C416140GDh(Function0 effectPlatform, String providerName, String providerSource, String query, int i) {
        C413550G3i startCursor = EffectPlatformProviderIteratorsKt.LIZ;
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(providerSource, "providerSource");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        super(effectPlatform, providerName, providerSource, query, startCursor);
        this.LJI = i;
    }
}
