package X;

import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Single;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354790lFa extends C1360790lPG implements ICukaieRawDataFixedIterator<InfoStickerEffect, CategoryEffectModel> {
    public final int LJFF;

    @Override // com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator
    public final Single<Pair<List<InfoStickerEffect>, CategoryEffectModel>> LIZ() {
        return LJI(this.LJFF);
    }

    @Override // com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator
    public final Single<List<InfoStickerEffect>> next() {
        return ICukaieRawDataFixedIterator.DefaultImpls.LIZ(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1354790lFa(Function0<? extends C0GDR> effectPlatform, String panel, int i, C1360800lPH startCursor, boolean z) {
        super(effectPlatform, panel, startCursor, z);
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        this.LJFF = i;
    }
}
