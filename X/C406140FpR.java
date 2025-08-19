package X;

import android.content.Context;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory;
import com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FpR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406140FpR implements ICustomStickerCategory {
    public final InterfaceC406160FpT LIZ;
    public final Context LIZIZ;
    public final EffectCategoryModel LIZJ;
    public final InterfaceC406160FpT LIZLLL;

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final int LIZIZ() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final void getFilters() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final EffectCategoryModel LIZJ() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final InterfaceC413460G2z LJ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final GenericEffectCategoryModel LIZLLL() {
        return ICustomStickerCategory.DefaultImpls.getGenericCategoryModel(this);
    }

    public C406140FpR(SlidePanelRecentlyUsedFetcher lastUsedFetcher, Context context) {
        Intrinsics.checkNotNullParameter(lastUsedFetcher, "lastUsedFetcher");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = lastUsedFetcher;
        this.LIZIZ = context;
        this.LIZJ = C406080FpL.LIZ(new ALambdaS893S0100000_9(this, 670));
        this.LIZLLL = lastUsedFetcher;
    }
}
