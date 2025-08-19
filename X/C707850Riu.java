package X;

import Y.AObjectS154S0100000_16;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel;
import com.ss.android.ugc.aweme.tools.live.panel.LiveFavoriteFragment;
import com.ss.android.ugc.aweme.tools.live.sticker.model.LiveFavoriteCategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Riu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707850Riu extends BaseStickerListViewModel implements InterfaceC707860Riv {

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f2096m;
    public final MutableLiveData<LiveFavoriteCategoryEffectModel> n;
    public final AObjectS154S0100000_16 o;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1825200xUJ
    public final MutableLiveData getRawData() {
        return this.n;
    }

    @Override // X.InterfaceC1825220xUL
    public final void loadData(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        getStickerDataManager().LJJIJIIJIL().LJIIIZ().LJIJJ(null, categoryKey, true, false).observe(this.f2096m, this.o);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
    public final List<Effect> Yk1(C709000Rkl<Effect> request, int i) {
        Intrinsics.checkNotNullParameter(request, "request");
        int i2 = request.LIZIZ;
        List<Effect> value = getListData().getValue();
        if (value != null && (!value.isEmpty())) {
            if (value.size() < i2) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            int size = value.size();
            for (int i3 = i2 + 1; i3 < size; i3++) {
                if (C701110RVi.LJIIIIZZ(getStickerDataManager(), value.get(i3))) {
                    return CollectionsKt__CollectionsJVMKt.listOf(value.get(i3));
                }
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C707850Riu(LiveFavoriteFragment lifecycleOwner, InterfaceC700130RRo interfaceC700130RRo, InterfaceC691960QyN clickController, InterfaceC708930Rke tagHandler) {
        C0RWJ c0rwj = new C0RWJ(interfaceC700130RRo.LJJIJIIJIL().LJIIJ(), 2);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        super(lifecycleOwner, interfaceC700130RRo, clickController, tagHandler, c0rwj);
        this.f2096m = lifecycleOwner;
        this.n = new MutableLiveData<>();
        this.o = new AObjectS154S0100000_16(this, 29);
    }
}
