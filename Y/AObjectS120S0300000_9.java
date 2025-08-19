package Y;

import X.InterfaceC700130RRo;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel$dealTrendingDataChanged$1;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public class AObjectS120S0300000_9 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$0(AObjectS120S0300000_9 aObjectS120S0300000_9, Object obj) {
        PanelInfoModel panelInfoModel;
        String categoryKey;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null && (panelInfoModel = (PanelInfoModel) liveDataWrapper.LIZ) != null) {
            InterfaceC700130RRo interfaceC700130RRo = (InterfaceC700130RRo) aObjectS120S0300000_9.l0;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) aObjectS120S0300000_9.l1;
            SearchStickerViewModel searchStickerViewModel = (SearchStickerViewModel) aObjectS120S0300000_9.l2;
            CategoryEffectModel categoryEffectModel = panelInfoModel.getCategoryEffectModel();
            if (categoryEffectModel != null && (categoryKey = categoryEffectModel.getCategoryKey()) != null && categoryKey.length() != 0 && categoryEffectModel != null) {
                interfaceC700130RRo.LJJIJIIJIL().LJIIIZ().LJIJ(true, true, null, false, null, false).removeObserver(aObjectS120S0300000_9);
                interfaceC700130RRo.LJJIJIIJIL().LJIIIZ().LJIJJ(null, categoryEffectModel.getCategoryKey(), true, false).observe(lifecycleOwner, new AObjectS120S0300000_9(interfaceC700130RRo, categoryEffectModel, searchStickerViewModel, 1));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$1(AObjectS120S0300000_9 aObjectS120S0300000_9, Object obj) {
        CategoryEffectModel categoryEffectModel;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null && (categoryEffectModel = (CategoryEffectModel) liveDataWrapper.LIZ) != null) {
            InterfaceC700130RRo interfaceC700130RRo = (InterfaceC700130RRo) aObjectS120S0300000_9.l0;
            CategoryEffectModel categoryEffectModel2 = (CategoryEffectModel) aObjectS120S0300000_9.l1;
            SearchStickerViewModel searchStickerViewModel = (SearchStickerViewModel) aObjectS120S0300000_9.l2;
            interfaceC700130RRo.LJJIJIIJIL().LJIIIZ().LJIJJ(null, categoryEffectModel2.getCategoryKey(), true, false).removeObserver(aObjectS120S0300000_9);
            searchStickerViewModel.getClass();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new SearchStickerViewModel$dealTrendingDataChanged$1(categoryEffectModel, searchStickerViewModel, null), 3, null);
        }
    }

    public AObjectS120S0300000_9(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
