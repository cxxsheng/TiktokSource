package X;

import Y.AObjectS149S0100000_9;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414410G6q implements C0G8D {
    public final LifecycleOwner LIZ;
    public final InterfaceC700130RRo LIZIZ;
    public String LIZJ;
    public final MutableLiveData<LiveDataWrapper<CategoryEffectModel>> LIZLLL;
    public final AObjectS149S0100000_9 LJ;

    @Override // X.C0G8D
    public final MutableLiveData loadData(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        this.LIZJ = categoryKey;
        this.LIZIZ.LJJIJIIJIL().LJIIIZ().LJIJJ(null, categoryKey, true, false).observe(this.LIZ, this.LJ);
        return this.LIZLLL;
    }

    public C414410G6q(StickerCategoryFragment lifecycleOwner, InterfaceC700130RRo stickerDataManager) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = stickerDataManager;
        this.LIZLLL = new MutableLiveData<>();
        this.LJ = new AObjectS149S0100000_9(this, 38);
    }
}
