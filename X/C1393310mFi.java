package X;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.gamora.editor.beauty.bean.EditPageBeautyInfo;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393310mFi extends C1393020mFF {
    public EditPageBeautyInfo LIZJ;
    public EditPageBeautyInfo LIZLLL;

    @Override // X.C1393020mFF, X.InterfaceC1393400mFr
    public final String LJIIIZ(BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        EditPageBeautyInfo editPageBeautyInfo = this.LIZLLL;
        if (editPageBeautyInfo != null) {
            return editPageBeautyInfo.getCategoryId();
        }
        return null;
    }

    public C1393310mFi(EditPageBeautyInfo editPageBeautyInfo) {
        EditPageBeautyInfo editPageBeautyInfoDeepCopy;
        String beautyPanelType;
        super("EditBeautyPersistence");
        this.LIZJ = editPageBeautyInfo;
        if (editPageBeautyInfo != null && (beautyPanelType = editPageBeautyInfo.getBeautyPanelType()) != null) {
            C1392610mEa.LJ(beautyPanelType);
        }
        EditPageBeautyInfo editPageBeautyInfo2 = this.LIZLLL;
        if (editPageBeautyInfo2 != null) {
            this.LIZJ = editPageBeautyInfo2;
        }
        EditPageBeautyInfo editPageBeautyInfo3 = this.LIZJ;
        this.LIZLLL = (editPageBeautyInfo3 == null || (editPageBeautyInfoDeepCopy = editPageBeautyInfo3.deepCopy()) == null) ? new EditPageBeautyInfo() : editPageBeautyInfoDeepCopy;
    }

    @Override // X.C1393020mFF, X.InterfaceC1393400mFr
    public final void LJIIZILJ(BeautyCategoryGender gender, String str) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        EditPageBeautyInfo editPageBeautyInfo = this.LIZLLL;
        if (editPageBeautyInfo != null) {
            editPageBeautyInfo.setCategoryId(str);
        }
    }

    @Override // X.C1393020mFF, X.InterfaceC1393400mFr
    public final String LJIILIIL(BeautyCategoryGender gender, String str) {
        Map<String, String> selectedBeautyMap;
        Intrinsics.checkNotNullParameter(gender, "gender");
        EditPageBeautyInfo editPageBeautyInfo = this.LIZLLL;
        if (editPageBeautyInfo != null && (selectedBeautyMap = editPageBeautyInfo.getSelectedBeautyMap()) != null) {
            return selectedBeautyMap.get(str);
        }
        return null;
    }

    @Override // X.C1393020mFF, X.InterfaceC1393400mFr
    public final void LJI(ComposerBeauty composerBeauty, BeautyCategoryGender gender) {
        EditPageBeautyInfo editPageBeautyInfo;
        Map<String, String> selectBeautyExclusiveMap;
        Map<String, String> selectedBeautyMap;
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String categoryId = composerBeauty.getCategoryId();
        EditPageBeautyInfo editPageBeautyInfo2 = this.LIZLLL;
        if (editPageBeautyInfo2 != null && (selectedBeautyMap = editPageBeautyInfo2.getSelectedBeautyMap()) != null) {
            selectedBeautyMap.put(categoryId, composerBeauty.getEffect().getEffectId());
        }
        if (C1393170mFU.LJIIIZ(composerBeauty) && (editPageBeautyInfo = this.LIZLLL) != null && (selectBeautyExclusiveMap = editPageBeautyInfo.getSelectBeautyExclusiveMap()) != null) {
            selectBeautyExclusiveMap.put(categoryId, composerBeauty.getEffect().getResourceId());
        }
    }

    @Override // X.C1393020mFF, X.InterfaceC1393400mFr
    public final String LJIIL(ComposerBeauty parentBeauty, BeautyCategoryGender gender) {
        Map<String, String> selectedAlbumMap;
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(parentBeauty, "parentBeauty");
        String resourceId = parentBeauty.getEffect().getResourceId();
        EditPageBeautyInfo editPageBeautyInfo = this.LIZLLL;
        if (editPageBeautyInfo != null && (selectedAlbumMap = editPageBeautyInfo.getSelectedAlbumMap()) != null) {
            return selectedAlbumMap.get(resourceId);
        }
        return null;
    }

    @Override // X.C1393020mFF, X.InterfaceC1393400mFr
    public final void LJIIIIZZ(ComposerBeauty composerBeauty, BeautyCategoryGender gender) {
        EditPageBeautyInfo editPageBeautyInfo;
        Map<String, String> selectBeautyExclusiveMap;
        Map<String, String> selectedAlbumMap;
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String parentResId = composerBeauty.getParentResId();
        if (parentResId == null) {
            parentResId = "";
        }
        EditPageBeautyInfo editPageBeautyInfo2 = this.LIZLLL;
        if (editPageBeautyInfo2 != null && (selectedAlbumMap = editPageBeautyInfo2.getSelectedAlbumMap()) != null) {
            selectedAlbumMap.put(parentResId, composerBeauty.getEffect().getResourceId());
        }
        if (C1393170mFU.LJIIIZ(composerBeauty) && (editPageBeautyInfo = this.LIZLLL) != null && (selectBeautyExclusiveMap = editPageBeautyInfo.getSelectBeautyExclusiveMap()) != null) {
            selectBeautyExclusiveMap.put(parentResId, composerBeauty.getEffect().getResourceId());
        }
    }

    @Override // X.C1393020mFF, X.InterfaceC1393400mFr
    public final float LJIILL(ComposerBeauty composerBeauty, BeautyCategoryGender gender, String str, float f) {
        float fFloatValue;
        ComposerBeautyExtraBeautify.ItemsBean itemsBean;
        Map<String, Float> beautyValueMap;
        Float f2;
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String resourceId = composerBeauty.getEffect().getResourceId();
        EditPageBeautyInfo editPageBeautyInfo = this.LIZLLL;
        if (editPageBeautyInfo != null && (beautyValueMap = editPageBeautyInfo.getBeautyValueMap()) != null && (f2 = beautyValueMap.get(resourceId)) != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && (!items.isEmpty()) && (itemsBean = (ComposerBeautyExtraBeautify.ItemsBean) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
            return C1393780mGT.LIZ(new C1393790mGU(itemsBean.getDoubleDirection(), itemsBean.getMax(), itemsBean.getMin(), 0.0f, (int) fFloatValue, 0.0f, 1870));
        }
        return fFloatValue;
    }

    @Override // X.C1393020mFF, X.InterfaceC1393400mFr
    public final void LJIILLIIL(ComposerBeauty composerBeauty, BeautyCategoryGender gender, String str, float f) {
        Map<ComposerBeauty, Float> resetMap;
        Map<String, Float> beautyValueMap;
        float f2;
        ComposerBeautyExtraBeautify.ItemsBean itemsBean;
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String resourceId = composerBeauty.getEffect().getResourceId();
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        C1393790mGU c1393790mGULIZIZ = null;
        if (items != null && (!items.isEmpty()) && (itemsBean = (ComposerBeautyExtraBeautify.ItemsBean) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
            c1393790mGULIZIZ = C1393780mGT.LIZIZ(new C1393790mGU(itemsBean.getDoubleDirection(), itemsBean.getMax(), itemsBean.getMin(), f, 0, 0.0f, 1934));
        }
        EditPageBeautyInfo editPageBeautyInfo = this.LIZLLL;
        if (editPageBeautyInfo != null && (beautyValueMap = editPageBeautyInfo.getBeautyValueMap()) != null) {
            if (c1393790mGULIZIZ != null) {
                f2 = c1393790mGULIZIZ.LJFF;
            } else {
                f2 = f;
            }
            beautyValueMap.put(resourceId, Float.valueOf(f2));
        }
        EditPageBeautyInfo editPageBeautyInfo2 = this.LIZLLL;
        if (editPageBeautyInfo2 != null && (resetMap = editPageBeautyInfo2.getResetMap()) != null) {
            resetMap.put(composerBeauty, Float.valueOf(f));
        }
    }
}
