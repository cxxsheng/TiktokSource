package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.net.GetCustomizedEffectIDData;
import com.ss.ugc.effectplatform.uploader.IEffectPlatformUploadListener;
import java.util.List;
import java.util.Map;

/* renamed from: X.0GU1, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0GU1 extends C0GDR {
    @Override // X.C0GDR
    void LIZ(List<String> list, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener);

    @Override // X.C0GDR
    void LIZIZ(String str, String str2, IUpdateTagListener iUpdateTagListener);

    @Override // X.C0GDR
    void LIZJ(List list, boolean z, Map map, IFetchEffectListListener iFetchEffectListListener);

    @Override // X.C0GDR
    void LJ(ProviderEffect providerEffect, C1357710lKI c1357710lKI);

    @Override // X.C0GDR
    void LJFF(String str, IFetchResourceListener iFetchResourceListener);

    void LJI(LifecycleOwner lifecycleOwner);

    @Override // X.C0GDR
    void LJII(String str, Map<String, String> map, IFetchFavoriteList iFetchFavoriteList);

    @Override // X.C0GDR
    void LJIIIIZZ(String str, List<String> list, String str2, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener);

    @Override // X.C0GDR
    void LJIIIZ(IModFavoriteList iModFavoriteList, String str, List list, boolean z);

    @Override // X.C0GDR
    void LJIIJ(int i, int i2, IFetchPanelInfoListener iFetchPanelInfoListener, String str, String str2, boolean z, boolean z2);

    @Override // X.C0GDR
    void LJIILIIL(String str, boolean z, String str2, int i, int i2, int i3, String str3, boolean z2, boolean z3, IFetchPanelInfoListener iFetchPanelInfoListener);

    void LJIILJJIL(String str, String str2, int i, int i2, String str3, IFetchCategoryEffectListener iFetchCategoryEffectListener);

    void LJIIZILJ(String str, String str2, C413290G2i c413290G2i);

    void LJIJ(String str, boolean z, IFetchPanelInfoListener iFetchPanelInfoListener);

    void LJJI(String str, boolean z, IFetchEffectChannelListener iFetchEffectChannelListener);

    void LJJIFFI(String str, ICheckChannelListener iCheckChannelListener);

    void LJJII(boolean z, Effect effect, String str);

    boolean LJJIIJ(Effect effect);

    void LJJIIZ(int i, int i2, int i3, C413300G2j c413300G2j, String str, String str2, String str3, Map map, boolean z);

    void LJJIIZI(List<Effect> list, IFetchEffectListListener iFetchEffectListListener);

    void LJJIJIIJI(long j, Map<String, String> map, IEffectPlatformBaseListener<GetCustomizedEffectIDData> iEffectPlatformBaseListener);

    void LJJIJIIJIL(String str);

    void LJJIJIL(long j, List list, C1877040ypv c1877040ypv);

    void LJJIJLIJ(Map map, C1FGV c1fgv);

    void LJJJJJL(long j, String str, String str2, C1392720mEl c1392720mEl);

    String LJJJJL(long j, String str, String str2, String str3, boolean z, String str4, C2316901Ffp c2316901Ffp, Map map, String[] strArr, String[] strArr2, C0GU3 c0gu3);

    String LJJJJLL(long j, String str, String str2, String str3, String str4, C2316901Ffp c2316901Ffp, Map map, IEffectPlatformUploadListener iEffectPlatformUploadListener);

    void LJJL(long j, Map map, C2238031Cbu c2238031Cbu);

    void LJJLIIIIJ(List<String> list, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener);

    void LJJLIIIJ(String str, IFetchEffectChannelListener iFetchEffectChannelListener);

    void clearCache(String str);

    @Override // X.C0GDR
    void destroy();

    @Override // X.C0GDR
    EffectManager getEffectManager();

    void removeListener();
}
