package X;

import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.ISearchEffectListenerV2;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import com.ss.ugc.effectplatform.model.net.RecommendSearchWordsResponse;
import java.util.List;
import java.util.Map;

/* renamed from: X.0GDR, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0GDR {
    public static final C413850G4m Z2 = C413850G4m.LIZ;

    void LIZ(List<String> list, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener);

    void LIZIZ(String str, String str2, IUpdateTagListener iUpdateTagListener);

    void LIZJ(List list, boolean z, Map map, IFetchEffectListListener iFetchEffectListListener);

    void LIZLLL(Effect effect);

    void LJ(ProviderEffect providerEffect, C1357710lKI c1357710lKI);

    void LJFF(String str, IFetchResourceListener iFetchResourceListener);

    void LJII(String str, Map<String, String> map, IFetchFavoriteList iFetchFavoriteList);

    void LJIIIIZZ(String str, List<String> list, String str2, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener);

    void LJIIIZ(IModFavoriteList iModFavoriteList, String str, List list, boolean z);

    void LJIIJ(int i, int i2, IFetchPanelInfoListener iFetchPanelInfoListener, String str, String str2, boolean z, boolean z2);

    void LJIIJJI(String str, Map<String, String> map, IFetchEffectListener iFetchEffectListener);

    void LJIIL(Effect effect);

    void LJIILIIL(String str, boolean z, String str2, int i, int i2, int i3, String str3, boolean z2, boolean z3, IFetchPanelInfoListener iFetchPanelInfoListener);

    void LJIILL(String str, boolean z, IFetchEffectChannelListener iFetchEffectChannelListener);

    void LJIILLIIL(Effect effect, boolean z, IFetchEffectListener iFetchEffectListener);

    boolean LJIJI(Effect effect);

    boolean LJIJJ(Effect effect);

    void LJIJJLI(String str);

    void LJIL(Effect effect, IFetchEffectListener iFetchEffectListener);

    boolean LJJ(Effect effect, boolean z, boolean z2);

    void LJJIII(String str, String str2, String str3, Integer num, Integer num2, C0GDO c0gdo);

    boolean LJJIIJZLJL(Effect effect, boolean z, boolean z2);

    void LJJIJ(String str, C412910G0w c412910G0w);

    void LJJIJL(int i, int i2, int i3, IFetchCategoryEffectListener iFetchCategoryEffectListener, String str, String str2, String str3, boolean z);

    void LJJIL(String str, String str2, int i, int i2, C0GDM c0gdm);

    boolean LJJIZ(String str);

    void LJJJ(String str, String str2, int i, int i2, String str3, C0GDN c0gdn);

    void LJJJI(int i, int i2, IFetchPanelInfoListener iFetchPanelInfoListener, String str, String str2, boolean z, boolean z2, boolean z3);

    void LJJJIL(IFetchEffectChannelListener iFetchEffectChannelListener, String str, boolean z, boolean z2);

    void LJJJJ(InterfaceC1379040lsh interfaceC1379040lsh, InfoStickerEffect infoStickerEffect);

    boolean LJJJJI(List<String> list);

    void LJJJJIZL(String str, Map<String, String> map, IEffectPlatformBaseListener<RecommendSearchWordsResponse> iEffectPlatformBaseListener);

    boolean LJJJJJ(Effect effect);

    boolean LJJJJLI(String str);

    void LJJJJZ(String str, String str2, int i, int i2, String str3, Map map, ISearchEffectListenerV2 iSearchEffectListenerV2);

    void LJJJJZI(String str, int i, int i2, Map<String, String> map, IEffectPlatformBaseListener<QueryInfoStickerResponse> iEffectPlatformBaseListener);

    void LJJJLIIL(int i, String str, String str2, Integer num, Integer num2, C0GDJ c0gdj);

    void LJJJLL(String str, int i, int i2, Map<String, String> map, IEffectPlatformBaseListener<QueryInfoStickerResponse> iEffectPlatformBaseListener);

    void LJJJLZIJ(Effect effect, IFetchEffectListener iFetchEffectListener);

    void LJJJZ(String str, String str2, int i, Map map, ICheckChannelListener iCheckChannelListener);

    void LJJLI(IFetchEffectChannelListener iFetchEffectChannelListener, String str, Map map, boolean z);

    void LJJLIIIJILLIZJL(int i, int i2, int i3, IFetchCategoryEffectListener iFetchCategoryEffectListener, String str, String str2, String str3, Map map, boolean z);

    void destroy();

    void downloadEffect(String str, IFetchEffectListener iFetchEffectListener);

    void fetchEffect(Effect effect, IFetchEffectListener iFetchEffectListener);

    EffectConfiguration getEffectConfiguration();

    EffectManager getEffectManager();
}
