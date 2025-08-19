package X;

import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.ugc.effectplatform.EffectConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317311FgU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EffectConfig effectConfig, String panel, PanelInfoModel panelInfoModel) {
        String rec_id;
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(panelInfoModel, "panelInfoModel");
        CategoryEffectModel category_effects = panelInfoModel.getCategory_effects();
        if (category_effects != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(category_effects.getCategory_effects());
            arrayList.addAll(category_effects.getCollection());
            arrayList.addAll(category_effects.getCategory_effects());
            C2314561Fc3.LIZIZ(effectConfig, arrayList, panelInfoModel.getUrl_prefix());
            C2314821FcT c2314821FcT = C2314821FcT.LIZ;
            String str = effectConfig.LJIIIZ;
            List<Effect> category_effects2 = category_effects.getCategory_effects();
            c2314821FcT.getClass();
            C2314821FcT.LIZLLL(str, panel, category_effects2);
            C2314821FcT.LIZLLL(effectConfig.LJIIIZ, panel, category_effects.getCollection());
            C2314821FcT.LIZLLL(effectConfig.LJIIIZ, panel, category_effects.getBind_effects());
            if (effectConfig.LJIJJ == 2) {
                C2314821FcT.LJIIIIZZ(panelInfoModel.getUrl_prefix(), category_effects.getCategory_effects());
                C2314821FcT.LJIIIIZZ(panelInfoModel.getUrl_prefix(), category_effects.getCollection());
                C2314821FcT.LJIIIIZZ(panelInfoModel.getUrl_prefix(), category_effects.getBind_effects());
                PanelInfoModel.Extra extra = panelInfoModel.getExtra();
                if (extra != null && (rec_id = extra.getRec_id()) != null) {
                    C2314821FcT.LJFF(rec_id, category_effects.getCategory_effects());
                    C2314821FcT.LJFF(rec_id, category_effects.getCollection());
                    C2314821FcT.LJFF(rec_id, category_effects.getBind_effects());
                }
            }
        }
    }
}
