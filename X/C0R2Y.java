package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeMobHelper;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.adapter.CenterLinearLayoutManager;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.adapter.ThemeListAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.CategoryEffect;
import com.ss.ugc.effectplatform.model.net.CategoryEffectsWithThemeData;
import com.ss.ugc.effectplatform.model.net.CategoryEffectsWithThemeResponse;
import com.ss.ugc.effectplatform.model.net.EffectWithVideoURL;
import com.ss.ugc.effectplatform.model.net.SimpleVideoInfo;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0R2Y, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R2Y extends RecyclerView.Adapter<C693490R2a> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final FragmentActivity a;
    public final ObjectContainer b;
    public final ShortVideoContext c;
    public List<C693520R2d> d;
    public final C680150QfK e;
    public int f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C693520R2d> list = this.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0R2Y.class, "effectPlatform", "getEffectPlatform()Lcom/ss/android/ugc/tools/effectplatform/api/IEffectPlatformPrimitive;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C693520R2d c693520R2d;
        List<C0R2S> list;
        C693490R2a holder = (C693490R2a) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        List<C693520R2d> list2 = this.d;
        List<C0R2S> list3 = null;
        if (list2 != null) {
            c693520R2d = list2.get(holder.getAdapterPosition());
            if (c693520R2d != null && (list = c693520R2d.LIZIZ) != null && !list.isEmpty()) {
                if (c693520R2d != null) {
                    list3 = c693520R2d.LIZIZ;
                }
                LLLLJI(holder, list3);
                return;
            }
        } else {
            c693520R2d = null;
        }
        LLLLIL(c693520R2d, holder);
    }

    public final void LLLLJI(final C693490R2a c693490R2a, List<C0R2S> list) {
        RecyclerView.Adapter adapter = c693490R2a.b.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.dylite.theme.adapter.ThemeListAdapter");
        ThemeListAdapter themeListAdapter = (ThemeListAdapter) adapter;
        themeListAdapter.d = list;
        themeListAdapter.notifyDataSetChanged();
        c693490R2a.b.scrollToPosition(0);
        c693490R2a.h2(CommonUiState.NONE);
        if (c693490R2a.getAdapterPosition() == this.f) {
            TimonTransmit.android_view_View_postDelayed(c693490R2a.b, new Runnable() { // from class: X.0R2V
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0R2S c0r2s;
                    RecyclerView.Adapter adapter2 = c693490R2a.b.getAdapter();
                    Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.dylite.theme.adapter.ThemeListAdapter");
                    ThemeListAdapter themeListAdapter2 = (ThemeListAdapter) adapter2;
                    List<C0R2S> list2 = themeListAdapter2.d;
                    if (list2 != null && !list2.isEmpty()) {
                        List<C0R2S> list3 = themeListAdapter2.d;
                        Intrinsics.checkNotNull(list3);
                        if (list3.size() > 0) {
                            MutableLiveData<C0R2S> mutableLiveDataUF = ((C0R2M) themeListAdapter2.f.getValue(themeListAdapter2, ThemeListAdapter.h[1])).UF();
                            List<C0R2S> list4 = themeListAdapter2.d;
                            if (list4 != null) {
                                c0r2s = list4.get(0);
                            } else {
                                c0r2s = null;
                            }
                            mutableLiveDataUF.setValue(c0r2s);
                        }
                    }
                }
            }, 100L);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4455, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C693490R2a(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS900S0100000_16(this, 467));
    }

    public final void LLLLIL(final C693520R2d c693520R2d, final C693490R2a c693490R2a) {
        EffectPlatform effectPlatform;
        if (c693520R2d == null) {
            return;
        }
        c693490R2a.h2(CommonUiState.LOADING);
        EffectManager effectManager = ((C0GDR) this.e.getValue(this, g[0])).getEffectManager();
        if (effectManager != null && (effectPlatform = effectManager.getEffectPlatform()) != null) {
            final String category = c693520R2d.LIZ.getKey();
            final Integer numValueOf = Integer.valueOf(ComplianceServiceProvider.businessService().isPersonalRecommendOn() ? 1 : 0);
            IEffectPlatformBaseListener<CategoryEffectsWithThemeData> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<CategoryEffectsWithThemeData>() { // from class: X.0R2f
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(CategoryEffectsWithThemeData categoryEffectsWithThemeData) {
                    List<EffectWithVideoURL> list;
                    String name;
                    String str;
                    String str2;
                    List<String> list2;
                    List<String> list3;
                    List<EffectWithVideoURL> list4;
                    CategoryEffectsWithThemeData response = categoryEffectsWithThemeData;
                    Intrinsics.checkNotNullParameter(response, "response");
                    CategoryEffect categoryEffect = response.category_effects_theme;
                    if (categoryEffect != null && (list4 = categoryEffect.effect_with_video_url_list) != null && list4.isEmpty()) {
                        c693490R2a.h2(CommonUiState.ERROR);
                        return;
                    }
                    c693490R2a.h2(CommonUiState.NONE);
                    ArrayList arrayList = new ArrayList();
                    CategoryEffect categoryEffect2 = response.category_effects_theme;
                    if (categoryEffect2 != null && (list = categoryEffect2.effect_with_video_url_list) != null) {
                        C693520R2d c693520R2d2 = c693520R2d;
                        for (EffectWithVideoURL effectWithVideoURL : list) {
                            String key = c693520R2d2.LIZ.getKey();
                            Effect effect = effectWithVideoURL.effect;
                            String str3 = null;
                            if (effect != null) {
                                name = effect.getName();
                            } else {
                                name = null;
                            }
                            SimpleVideoInfo simpleVideoInfo = effectWithVideoURL.simple_video_info;
                            if (simpleVideoInfo != null && (list3 = simpleVideoInfo.cover_url_list) != null) {
                                str = list3.get(0);
                            } else {
                                str = null;
                            }
                            SimpleVideoInfo simpleVideoInfo2 = effectWithVideoURL.simple_video_info;
                            if (simpleVideoInfo2 != null && (list2 = simpleVideoInfo2.playaddr_url_list) != null) {
                                str3 = list2.get(0);
                            }
                            String name2 = c693520R2d2.LIZ.getName();
                            SimpleVideoInfo simpleVideoInfo3 = effectWithVideoURL.simple_video_info;
                            if (simpleVideoInfo3 == null || (str2 = simpleVideoInfo3.id) == null) {
                                str2 = "";
                            }
                            arrayList.add(new C0R2S(key, effect, name, str, str3, name2, str2, 96));
                        }
                    }
                    c693520R2d.LIZIZ = arrayList;
                    this.LLLLJI(c693490R2a, arrayList);
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(CategoryEffectsWithThemeData categoryEffectsWithThemeData, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    c693490R2a.h2(CommonUiState.ERROR);
                }
            };
            Intrinsics.checkNotNullParameter(category, "category");
            C2316661FfR c2316661FfRLJIIL = effectPlatform.LJIIL();
            c2316661FfRLJIIL.getClass();
            final String strLIZ = C2316971Ffw.LIZ();
            c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
            C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
                c2316561FfH.LIZ(new BaseNetworkTask<CategoryEffectsWithThemeData, CategoryEffectsWithThemeResponse>(effectConfig, category, strLIZ, numValueOf) { // from class: X.1FgP
                    public final EffectConfig LJIILLIIL;
                    public final String LJIIZILJ;
                    public final String LJIJ;
                    public final String LJIJI;
                    public final Integer LJIJJ;
                    public final Map<String, String> LJIJJLI;

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIJJI() {
                        return BuildConfig.VERSION_CODE;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIL() {
                        return this.LJIILLIIL.LJIJ;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final NetRequest LJIIIZ() {
                        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        effectRequestUtil.getClass();
                        HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                        mapLIZ.put("panel", this.LJIIZILJ);
                        mapLIZ.put("category", this.LJIJ);
                        String str = this.LJIJI;
                        if (str != null) {
                            mapLIZ.put("spec_category", str);
                        }
                        Integer num = this.LJIJJ;
                        if (num != null) {
                            mapLIZ.put("need_personal_recommend", String.valueOf(num.intValue()));
                        }
                        String str2 = this.LJIILLIIL.LJJIIJZLJL;
                        if (str2 != null) {
                            mapLIZ.put("test_status", str2);
                        }
                        Map<String, String> map = this.LJIJJLI;
                        if (map != null) {
                            mapLIZ.putAll(map);
                        }
                        return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/category/effects/theme"), null, HTTPMethod.GET, null, null, null, null, 250);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                        Intrinsics.checkNotNullParameter(responseString, "responseString");
                        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, CategoryEffectsWithThemeResponse.class);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
                        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String strStringPlus = Intrinsics.stringPlus("Failed: ", exceptionResult);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("FetchPanelInfoWithOneEffectTask", strStringPlus, null);
                        super.LJIILL(str, str2, exceptionResult);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                        Intrinsics.checkNotNullParameter(category, "category");
                        Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                        this.LJIILLIIL = effectConfig;
                        this.LJIIZILJ = "default";
                        this.LJIJ = category;
                        this.LJIJI = "theme";
                        this.LJIJJ = numValueOf;
                        this.LJIJJLI = null;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                        CategoryEffect categoryEffect;
                        CategoryEffectsWithThemeData data;
                        List<String> list;
                        Effect effect;
                        CategoryEffectsWithThemeResponse result = (CategoryEffectsWithThemeResponse) abstractC2317351FgY;
                        Intrinsics.checkNotNullParameter(result, "result");
                        CategoryEffectsWithThemeData data2 = result.getData();
                        if (data2 != null && (categoryEffect = data2.category_effects_theme) != null) {
                            ArrayList arrayList = new ArrayList();
                            List<? extends Effect> list2 = categoryEffect.bind_effects;
                            if (list2 != null) {
                                arrayList.addAll(list2);
                            }
                            List<? extends Effect> list3 = categoryEffect.collection;
                            if (list3 != null) {
                                arrayList.addAll(list3);
                            }
                            EffectWithVideoURL effectWithVideoURL = categoryEffect.effect_with_video_url;
                            if (effectWithVideoURL != null && (effect = effectWithVideoURL.effect) != null) {
                                arrayList.add(effect);
                            }
                            List<EffectWithVideoURL> list4 = categoryEffect.effect_with_video_url_list;
                            if (list4 != null) {
                                Iterator<T> it = list4.iterator();
                                while (it.hasNext()) {
                                    Effect effect2 = ((EffectWithVideoURL) it.next()).effect;
                                    if (effect2 != null) {
                                        arrayList.add(effect2);
                                    }
                                }
                            }
                            Effect effect3 = categoryEffect.effects;
                            if (effect3 != null) {
                                arrayList.add(effect3);
                            }
                            C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                            String str = this.LJIILLIIL.LJIIIZ;
                            String str2 = this.LJIIZILJ;
                            c2314821FcT.getClass();
                            C2314821FcT.LIZLLL(str, str2, arrayList);
                            if (this.LJIILLIIL.LJIJJ == 2 && (data = result.getData()) != null && (list = data.url_prefix) != null && !list.isEmpty()) {
                                CategoryEffectsWithThemeData data3 = result.getData();
                                Intrinsics.checkNotNull(data3);
                                C2314821FcT.LJIIIIZZ(data3.url_prefix, arrayList);
                            }
                            super.LJIIZILJ(j, j2, j3, result);
                        }
                    }
                });
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<C0R2S> list;
        C693520R2d c693520R2d;
        C693490R2a holder = (C693490R2a) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ThemeListAdapter themeListAdapter = new ThemeListAdapter(this.a, this.b, i);
        List<C693520R2d> list2 = this.d;
        if (list2 != null && (c693520R2d = list2.get(i)) != null) {
            list = c693520R2d.LIZIZ;
        } else {
            list = null;
        }
        themeListAdapter.d = list;
        themeListAdapter.notifyDataSetChanged();
        holder.b.setLayoutManager(new CenterLinearLayoutManager(this.a));
        holder.b.setAdapter(themeListAdapter);
        C0R2T c0r2t = new C0R2T();
        RecyclerView recyclerView = holder.b;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(c0r2t.LIZLLL);
        }
        themeListAdapter.g = new ALambdaS900S0100000_16(holder, 466);
        c0r2t.LIZJ = new C0R2U() { // from class: X.0R2X
            @Override // X.C0R2U
            public final void LIZ() {
            }

            @Override // X.C0R2U
            public final void LIZIZ(int i2) {
                C0R2S c0r2s;
                List<C0R2S> list3 = themeListAdapter.d;
                if (list3 != null && !list3.isEmpty()) {
                    List<C0R2S> list4 = themeListAdapter.d;
                    Intrinsics.checkNotNull(list4);
                    if (list4.size() <= i2) {
                        return;
                    }
                    ShortVideoContext shortVideoContext = this.c;
                    List<C0R2S> list5 = themeListAdapter.d;
                    if (list5 != null) {
                        c0r2s = list5.get(i2);
                    } else {
                        c0r2s = null;
                    }
                    ThemeMobHelper.LJ(shortVideoContext, c0r2s);
                }
            }
        };
    }

    public C0R2Y(FragmentActivity activity, ObjectContainer diContainer, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = activity;
        this.b = diContainer;
        this.c = shortVideoContext;
        this.e = C680170QfM.LIZ(diContainer, C0GDR.class);
    }
}
