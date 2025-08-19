package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0G6H, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G6H extends C0G6I {
    public final C0G77 LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0G6H(C0G77 configure) {
        super(configure);
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.LIZ = configure;
    }

    @Override // X.C0G6I, X.InterfaceC414560G7f
    public final boolean LIZ(final InterfaceC414540G7d interfaceC414540G7d) {
        List<EffectCategoryModel> list;
        EffectCategoryModel effectCategoryModel;
        final String key;
        if (interfaceC414540G7d == null || (list = this.LIZ.LJJIIZI) == null || list.isEmpty()) {
            return false;
        }
        final C0G6E c0g6eLJIIIZ = interfaceC414540G7d.LJIIIZ();
        List<EffectCategoryModel> list2 = this.LIZ.LJJIIZI;
        Map<String, String> mapInvoke = null;
        if (list2 == null || (effectCategoryModel = (EffectCategoryModel) CollectionsKt___CollectionsKt.first((List) list2)) == null || (key = effectCategoryModel.getKey()) == null || StringsKt__StringsKt.isBlank(key)) {
            return false;
        }
        Function1<String, Map<String, String>> function1 = this.LIZ.LJJIJ;
        if (function1 != null) {
            mapInvoke = function1.invoke(key);
        }
        c0g6eLJIIIZ.LJIJJ(mapInvoke, key, true, false).observeForever(new Observer<LiveDataWrapper<CategoryEffectModel>>() { // from class: X.0G6G
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LiveDataWrapper.STATUS status;
                CategoryEffectModel categoryEffectModel;
                LiveDataWrapper.STATUS status2;
                LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
                if (liveDataWrapper != null) {
                    status = liveDataWrapper.LIZIZ;
                } else {
                    status = null;
                }
                if (status != LiveDataWrapper.STATUS.SUCCESS) {
                    if (liveDataWrapper != null) {
                        status2 = liveDataWrapper.LIZIZ;
                    } else {
                        status2 = null;
                    }
                    if (status2 != LiveDataWrapper.STATUS.ERROR) {
                        return;
                    }
                }
                c0g6eLJIIIZ.LJIJJ(null, key, true, false).removeObserver(this);
                if (liveDataWrapper != null && (categoryEffectModel = (CategoryEffectModel) liveDataWrapper.LIZ) != null) {
                    IStickerRepository iStickerRepository = interfaceC414540G7d;
                    C0G6H c0g6h = this;
                    PanelInfoModel panelInfoModel = new PanelInfoModel("", new ArrayList(), null, null, null, null, new ArrayList(), null);
                    List<EffectCategoryModel> list3 = c0g6h.LIZ.LJJIIZI;
                    Intrinsics.checkNotNull(list3);
                    panelInfoModel.setCategoryList(list3);
                    List<EffectCategoryModel> list4 = c0g6h.LIZ.LJJIIZI;
                    Intrinsics.checkNotNull(list4);
                    panelInfoModel.setCategory_list(list4);
                    panelInfoModel.setCategoryEffectModel(categoryEffectModel);
                    panelInfoModel.setCategory_effects(categoryEffectModel);
                    iStickerRepository.LJIIL(panelInfoModel);
                }
            }
        });
        return true;
    }
}
