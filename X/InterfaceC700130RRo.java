package X;

import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0RRo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC700130RRo extends C0RVJ, InterfaceC431810Gpk, IStickerIconLoad {
    void LIZ(List<String> list, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener);

    void LIZJ(List list, boolean z, Map map, IFetchEffectListListener iFetchEffectListListener);

    void LIZLLL(Effect effect);

    void LJFF(C431710Gpa c431710Gpa, C707150Rhm c707150Rhm);

    C0GDR LJIIIIZZ();

    Pair<String, String> LJIIIZ();

    boolean LJIIJ();

    void LJIIJJI(Effect effect);

    int LJIIL();

    String LJIILJJIL();

    void LJIIZILJ();

    void LJIJJLI(C0G7Y c0g7y);

    void LJJ(List<? extends EffectCategoryModel> list);

    List<EffectCategoryModel> LJJIFFI();

    void LJJII();

    void LJJIII(C0RTQ c0rtq);

    void LJJIIJ();

    boolean LJJIIJZLJL();

    Effect LJJIIZI();

    boolean LJJIJ();

    void LJJIJIIJI();

    IStickerRepository LJJIJIIJIL();

    void LJJIJL(ImageEffect imageEffect, C771930U9s c771930U9s);

    void LJJIL(GenericTemplate genericTemplate, IFetchEffectListener iFetchEffectListener);

    void LJJJ(EffectCategoryModel effectCategoryModel);

    String LJJJI();

    void LJJJIL(boolean z);

    Effect LJJJJ();

    void LJJJJI(int i);

    Effect LJJJJIZL();

    void fetchEffect(Effect effect, IFetchEffectListener iFetchEffectListener);

    C0G77 getConfigure();

    EffectCategoryModel getCurrentCategoryModel();

    Effect getCurrentEffect();

    C701480RWt getDownloadConfig();

    Map<String, List<Integer>> getSubTitleIndexList();

    boolean isGenericTemplateReady(GenericTemplate genericTemplate);

    C0RVB stickerChanges();
}
