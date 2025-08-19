package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0nLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435480nLj extends AbstractC1435490nLk {
    public final LiveEffectContextFactoryDelegate$Type LIZLLL;
    public final List<InterfaceC1436400nND> LJ;
    public final Map<String, EffectChannelResponse> LJFF;
    public final Map<String, EffectCategoryResponse> LJI;
    public final Map<String, InterfaceC415360GAh> LJII;
    public Boolean LJIIIIZZ;

    @Override // X.InterfaceC1432340nGf
    public final void N4(String str) {
        F4(str, null);
    }

    @Override // X.InterfaceC1432340nGf
    public final void C4(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((HashMap) this.LJII).remove(str);
    }

    @Override // X.InterfaceC1432340nGf
    public final void L4(final String str) {
        EffectManager effectManager = this.LIZ;
        if (effectManager == null) {
            return;
        }
        LIZ(str);
        effectManager.fetchFavoriteList(str, new IFetchFavoriteList() { // from class: X.0GAi
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList
            public final void onFailed(ExceptionResult exceptionResult) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(FetchFavoriteListResponse fetchFavoriteListResponse) {
                FetchFavoriteListResponse fetchFavoriteListResponse2 = fetchFavoriteListResponse;
                if (fetchFavoriteListResponse2 != null) {
                    this.LIZIZ.LIZ(str);
                    EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) ((HashMap) this.LIZIZ.LJI).get(str);
                    if (effectCategoryResponse != null) {
                        effectCategoryResponse.setTotalEffects(fetchFavoriteListResponse2.getEffects());
                        effectCategoryResponse.setTagsUpdateTime("0");
                        InterfaceC415360GAh interfaceC415360GAh = (InterfaceC415360GAh) ((HashMap) this.LIZIZ.LJII).get(str);
                        if (interfaceC415360GAh != null) {
                            interfaceC415360GAh.LIZ(effectCategoryResponse);
                        }
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1432340nGf
    public final EffectCategoryResponse M4(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (EffectCategoryResponse) ((HashMap) this.LJI).get(str);
    }

    public C1435480nLj(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type) {
        super(liveEffectContextFactoryDelegate$Type);
        this.LJIIIIZZ = Boolean.FALSE;
        this.LIZLLL = liveEffectContextFactoryDelegate$Type;
        this.LJ = new ArrayList();
        this.LJFF = new HashMap();
        this.LJI = new HashMap();
        this.LJII = new HashMap();
        new HashMap();
        new HashMap();
    }

    public final void LIZ(String str) {
        if (((HashMap) this.LJI).containsKey(str)) {
            return;
        }
        Map<String, EffectCategoryResponse> map = this.LJI;
        EffectCategoryResponse effectCategoryResponse = new EffectCategoryResponse();
        effectCategoryResponse.setId(ProfileManager.VERSION);
        effectCategoryResponse.setName(C1621630sBy.LJJIII(R.string.__res_0x7f1195d9));
        effectCategoryResponse.setKey("");
        ((HashMap) map).put(str, effectCategoryResponse);
    }

    @Override // X.InterfaceC1432340nGf
    public final void D4(List<String> list, IFetchEffectListListener iFetchEffectListListener) {
        this.LIZ.fetchEffectList(list, false, (Map<String, String>) null, iFetchEffectListListener);
    }

    @Override // X.InterfaceC1432340nGf
    public final void F4(String str, InterfaceC1436400nND interfaceC1436400nND) {
        G4(str, interfaceC1436400nND, true, false);
    }

    @Override // X.InterfaceC1432340nGf
    public final void A4(String str, InterfaceC415360GAh interfaceC415360GAh) {
        if (!TextUtils.isEmpty(str)) {
            ((HashMap) this.LJII).put(str, interfaceC415360GAh);
        }
    }

    @Override // X.InterfaceC1432340nGf
    public final void B4(String str, final IFetchEffectListener iFetchEffectListener) {
        IFetchEffectListListener iFetchEffectListListener = new IFetchEffectListListener() { // from class: X.0Glb
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                iFetchEffectListener.onFail(null, exceptionResult);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                List<Effect> list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    iFetchEffectListener.onSuccess(list2.get(0));
                } else {
                    iFetchEffectListener.onFail(null, new ExceptionResult(1));
                }
            }
        };
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        D4(arrayList, iFetchEffectListListener);
    }

    @Override // X.InterfaceC1432340nGf
    public final boolean K4(Sticker sticker, String str) {
        Effect effect;
        EffectCategoryResponse effectCategoryResponse;
        List<Effect> totalEffects;
        if (TextUtils.isEmpty(str) || sticker == null || (effect = sticker.getEffect()) == null || (effectCategoryResponse = (EffectCategoryResponse) ((HashMap) this.LJI).get(str)) == null || (totalEffects = effectCategoryResponse.getTotalEffects()) == null) {
            return false;
        }
        return totalEffects.contains(effect);
    }

    @Override // X.InterfaceC1432340nGf
    public final void z4(String str, int i, C1432280nGZ c1432280nGZ) {
        C1435430nLe.LIZIZ(this.LIZLLL).LIZ().LJ(i, 0, c1432280nGZ, str, "", false, false, false);
    }

    @Override // X.InterfaceC1432340nGf
    public final void I4(final boolean z, final String str, final Sticker sticker) {
        if (!this.LJIIIIZZ.booleanValue() && LIZJ(z, str, sticker)) {
            String effectId = sticker.getEffect().getEffectId();
            this.LJIIIIZZ = Boolean.TRUE;
            this.LIZ.modifyFavoriteList(str, effectId, Boolean.valueOf(z), new IModFavoriteList() { // from class: X.0nLm
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<String> list) throws JSONException {
                    String str2;
                    this.LIZLLL.LJIIIIZZ = Boolean.FALSE;
                    String panel = str;
                    boolean z2 = z;
                    Intrinsics.checkNotNullParameter(panel, "panel");
                    C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CHANGE_EFFECT_FAVORITE, null, null, null);
                    c944660aa5LIZJ.LJIILIIL(0);
                    c944660aa5LIZJ.LIZJ(panel);
                    if (z2) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    c944660aa5LIZJ.LIZLLL(str2);
                    c944660aa5LIZJ.LIZ().LIZ();
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
                public final void onFail(ExceptionResult exceptionResult) throws JSONException {
                    String str2;
                    String panel = str;
                    boolean z2 = z;
                    int errorCode = exceptionResult.getErrorCode();
                    String msg = exceptionResult.getMsg();
                    Intrinsics.checkNotNullParameter(panel, "panel");
                    C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CHANGE_EFFECT_FAVORITE, null, null, null);
                    c944660aa5LIZJ.LJIILIIL(errorCode);
                    c944660aa5LIZJ.LIZJ(panel);
                    if (z2) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    c944660aa5LIZJ.LIZLLL(str2);
                    c944660aa5LIZJ.LJIIIIZZ(msg, "err_msg");
                    c944660aa5LIZJ.LIZ().LIZ();
                    this.LIZLLL.LIZJ(!z, str, sticker);
                    this.LIZLLL.LJIIIIZZ = Boolean.FALSE;
                }
            });
        }
    }

    public final boolean LIZJ(boolean z, String str, Sticker sticker) {
        Effect effect;
        EffectCategoryResponse effectCategoryResponse;
        if (TextUtils.isEmpty(str) || sticker == null || (effect = sticker.getEffect()) == null || (effectCategoryResponse = (EffectCategoryResponse) ((HashMap) this.LJI).get(str)) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList(effectCategoryResponse.getTotalEffects());
        if (z) {
            arrayList.add(0, effect);
        } else {
            arrayList.remove(effect);
        }
        effectCategoryResponse.setTotalEffects(arrayList);
        ((HashMap) this.LJI).put(str, effectCategoryResponse);
        return true;
    }

    @Override // X.InterfaceC1432340nGf
    public final void J4(String str, String str2, int i, C1432300nGb c1432300nGb) {
        C1435430nLe.LIZIZ(this.LIZLLL).LIZ().LJJI(str, str2, i, c1432300nGb);
    }

    @Override // X.InterfaceC1432340nGf
    public final void G4(String str, InterfaceC1436400nND interfaceC1436400nND, boolean z, boolean z2) {
        C1435430nLe.LIZ(this.LIZLLL).LJ().LIZ().LIZIZ(str, interfaceC1436400nND, z, z2, false, false);
    }
}
