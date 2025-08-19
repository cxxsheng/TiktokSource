package X;

import Y.AObjectS173S0100000_36;
import Y.ASListenerS24S0100000_36;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcherController;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.page.adapter.CategoryGenericEffectAdapter;
import com.ss.android.ugc.aweme.sticker.generic.view.page.fragment.GenericEffectCategoryFragment;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825490xUm extends GenericEffectCategoryFragment {
    public static final /* synthetic */ int B = 0;
    public FavoriteGenericEffectViewModel A;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.fragment.GenericEffectCategoryFragment, X.AbstractC1825440xUh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/infini/effect/panel/favorite/FavoriteGenericEffectFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.fragment.GenericEffectCategoryFragment, X.AbstractC1825440xUh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FavoriteGenericEffectFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.fragment.GenericEffectCategoryFragment
    public final InterfaceC1825220xUL<GenericEffectPanelModel> KV() {
        return NV();
    }

    public final FavoriteGenericEffectViewModel NV() {
        FavoriteGenericEffectViewModel favoriteGenericEffectViewModel = this.A;
        if (favoriteGenericEffectViewModel != null) {
            return favoriteGenericEffectViewModel;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.fragment.GenericEffectCategoryFragment
    public final void FV() {
        getListViewModel().AC().observe(this, new AObjectS173S0100000_36(this, 110));
        getListViewModel().getListData().observe(this, new AObjectS173S0100000_36(this, 111));
        getListViewModel().ji1().observe(this, new AObjectS173S0100000_36(this, 112));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.fragment.GenericEffectCategoryFragment
    public final CategoryGenericEffectAdapter MV() {
        IGenericEffectDataManager iGenericEffectDataManagerWV = wV();
        FavoriteGenericEffectViewModel favoriteGenericEffectViewModelNV = NV();
        C1825290xUS c1825290xUS = vV().LIZLLL;
        AutoUseGenericEffectMatcherController autoUseGenericEffectMatcherController = uV().LIZJ;
        GenericEffectPanelActions genericEffectPanelActions = vV().LIZIZ;
        GenericEffectDependency$Optional genericEffectDependency$OptionalUV = uV();
        List<GenericEffectCategoryModel> categoryList = wV().getCategoryList();
        GenericEffectCategoryModel genericEffectCategoryModel = null;
        if (categoryList != null) {
            Iterator<T> it = categoryList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Long id = ((GenericEffectCategoryModel) next).getId();
                if (id != null && id.longValue() == 2) {
                    genericEffectCategoryModel = next;
                    break;
                }
            }
            genericEffectCategoryModel = genericEffectCategoryModel;
        }
        return new C1825500xUn(iGenericEffectDataManagerWV, favoriteGenericEffectViewModelNV, c1825290xUS, autoUseGenericEffectMatcherController, genericEffectPanelActions, genericEffectDependency$OptionalUV, genericEffectCategoryModel);
    }

    @Override // X.AbstractC1825440xUh
    public final C703340Rbd CV(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        C703340Rbd c703340RbdCV = super.CV(root);
        c703340RbdCV.LIZ(CommonUiState.EMPTY, new ALambdaS920S0100000_36(this, 547));
        return c703340RbdCV;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.view.page.fragment.GenericEffectCategoryFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        getRecyclerView().addOnScrollListener(new ASListenerS24S0100000_36(this, 10));
    }
}
