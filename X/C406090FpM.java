package X;

import android.content.Context;
import com.bytedance.ies.ckresource_combined_impl.model.CategoryInfo;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory;
import com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C406090FpM implements ICustomStickerCategory {
    public final InterfaceC406110FpO LIZ;
    public final Context LIZIZ;
    public final boolean LIZJ;
    public final EffectCategoryModel LIZLLL;
    public final C400660Fgb LJ;
    public final InterfaceC406110FpO LJFF;

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final int LIZIZ() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final void getFilters() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public EffectCategoryModel LIZJ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final GenericEffectCategoryModel LIZLLL() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final InterfaceC413460G2z LJ() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final void LIZ() {
        InterfaceC406110FpO interfaceC406110FpO = this.LIZ;
        if (interfaceC406110FpO != null) {
            interfaceC406110FpO.LIZ();
        }
    }

    public C406090FpM(FavoriteStickerFetcher favoriteStickerFetcher, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = favoriteStickerFetcher;
        this.LIZIZ = context;
        this.LIZJ = z;
        this.LIZLLL = C406080FpL.LIZ(new ALambdaS893S0100000_9(this, 669));
        this.LJ = new C400660Fgb(new CategoryInfo(2L, "收藏", null, null, null));
        this.LJFF = favoriteStickerFetcher;
    }
}
