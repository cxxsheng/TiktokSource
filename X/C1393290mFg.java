package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtra;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryExtra;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393290mFg {
    public static List LIZ(InterfaceC1393930mGi localSource, BeautyFilterConfig beautyFilterConfig) {
        Intrinsics.checkNotNullParameter(localSource, "localSource");
        Intrinsics.checkNotNullParameter(beautyFilterConfig, "beautyFilterConfig");
        ArrayList arrayList = new ArrayList();
        EffectCategoryResponse effectCategoryResponseLIZJ = localSource.LIZJ();
        if (effectCategoryResponseLIZJ == null) {
            effectCategoryResponseLIZJ = new EffectCategoryResponse("", "", "", null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), false, null);
            effectCategoryResponseLIZJ.setId("-10000");
            effectCategoryResponseLIZJ.setName("");
        }
        BeautyCategoryExtra beautyCategoryExtraLIZ = localSource.LIZ();
        if (beautyCategoryExtraLIZ == null) {
            beautyCategoryExtraLIZ = new BeautyCategoryExtra(ProfileManager.VERSION, false, false, BeautyCategoryGender.ALL.getFlag(), false, false, false, "", "", "", new ArrayList(), "", false);
        }
        ArrayList arrayList2 = new ArrayList();
        List<C1393490mG0> listLIZIZ = localSource.LIZIZ();
        if (!listLIZIZ.isEmpty()) {
            for (C1393490mG0 c1393490mG0 : listLIZIZ) {
                ComposerBeautyExtra composerBeautyExtra = new ComposerBeautyExtra("0", "0", null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, false, false, 0, null, null, null);
                Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                effect.setEffectId(c1393490mG0.LIZIZ);
                effect.setResourceId(c1393490mG0.LIZJ);
                effect.setName(c1393490mG0.LIZLLL);
                effect.setUnzipPath(c1393490mG0.LJ);
                ComposerBeautyExtraBeautify composerBeautyExtraBeautify = new ComposerBeautyExtraBeautify(null, null);
                ArrayList arrayList3 = new ArrayList();
                ComposerBeautyExtraBeautify.ItemsBean itemsBean = new ComposerBeautyExtraBeautify.ItemsBean(false, 0, 0, 0, "", "");
                itemsBean.setDoubleDirection(false);
                itemsBean.setMin(c1393490mG0.LJFF);
                itemsBean.setMax(c1393490mG0.LJII);
                itemsBean.setValue(c1393490mG0.LJI);
                itemsBean.setTag(c1393490mG0.LJIIIIZZ);
                itemsBean.setName(c1393490mG0.LIZLLL);
                arrayList3.add(itemsBean);
                composerBeautyExtraBeautify.setItems(arrayList3);
                ComposerBeauty composerBeauty = new ComposerBeauty(effect, composerBeautyExtra, composerBeautyExtraBeautify, "", false, false, null, null, null, null, false, false, false, 0, 0, true, false, true, c1393490mG0.LIZ, 0, 16, new BeautyCategoryExtra(ProfileManager.VERSION, false, false, BeautyCategoryGender.MALE.getFlag(), false, false, false, "", "", "", new ArrayList(), "", false), false);
                Function1<ComposerBeautyExtraBeautify, Unit> getChildrenInitBeautyValueVBlock = beautyFilterConfig.getGetChildrenInitBeautyValueVBlock();
                if (getChildrenInitBeautyValueVBlock != null) {
                    getChildrenInitBeautyValueVBlock.invoke(composerBeauty.getBeautifyExtra());
                }
                arrayList2.add(composerBeauty);
            }
        }
        arrayList.add(new BeautyCategory(effectCategoryResponseLIZJ, beautyCategoryExtraLIZ, arrayList2, true));
        return arrayList;
    }
}
