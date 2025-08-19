package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.davinci.adapters.resource.EffectPlatformProvider;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.ugc.android.editor.base.resource.ResourceItem;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Fi1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318261Fi1 implements InterfaceC726420SUr {
    public final C717220Ry1 LIZ;
    public final EffectPlatformProvider LIZIZ;
    public final Set<String> LIZJ;
    public InterfaceC2318311Fi6<C724320SMp> LIZLLL;

    @Override // X.InterfaceC726420SUr
    public final void LJII() {
    }

    @Override // X.InterfaceC726420SUr
    public final C717220Ry1 getResourceConfig() {
        return this.LIZ;
    }

    @Override // X.InterfaceC726420SUr
    public final ArrayList LIZIZ() {
        return new ArrayList();
    }

    @Override // X.InterfaceC726420SUr
    public final List<ResourceItem> LIZJ() {
        return new ArrayList();
    }

    @Override // X.InterfaceC726420SUr
    public final ArrayList<ResourceItem> LJIIIZ() {
        return new ArrayList<>();
    }

    @Override // X.InterfaceC726420SUr
    public final void LJ(InterfaceC2318311Fi6<C724320SMp> interfaceC2318311Fi6) {
        this.LIZLLL = interfaceC2318311Fi6;
    }

    @Override // X.InterfaceC726420SUr
    public final ArrayList<ResourceItem> LJIIIIZZ(List<? extends C0SVP> canvasList) {
        Intrinsics.checkNotNullParameter(canvasList, "canvasList");
        return new ArrayList<>();
    }

    public C2318261Fi1(C717220Ry1 resourceConfig) {
        Intrinsics.checkNotNullParameter(resourceConfig, "resourceConfig");
        this.LIZ = resourceConfig;
        this.LIZIZ = new EffectPlatformProvider(resourceConfig);
        this.LIZJ = Collections.synchronizedSet(new HashSet());
    }

    @Override // X.InterfaceC726420SUr
    public final boolean LIZLLL(String resourceId) {
        EffectPlatform effectPlatform;
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Effect effectLIZ = C505120Jkh.LIZ(resourceId);
        if (effectLIZ == null) {
            return false;
        }
        if (this.LIZJ.contains(resourceId)) {
            effectPlatform = (EffectPlatform) this.LIZIZ.LJ.getValue();
        } else {
            effectPlatform = (EffectPlatform) this.LIZIZ.LIZLLL.getValue();
        }
        return effectPlatform.LJIILL(effectLIZ);
    }

    @Override // X.InterfaceC726420SUr
    public final void LJIIJ(final String panel) {
        Collection collection;
        Intrinsics.checkNotNullParameter(panel, "panel");
        InterfaceC2318311Fi6<C724320SMp> interfaceC2318311Fi6 = this.LIZLLL;
        if (interfaceC2318311Fi6 != null) {
            interfaceC2318311Fi6.onStart();
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C505120Jkh.LIZIZ;
        if (concurrentHashMap.containsKey(panel) && (collection = (Collection) concurrentHashMap.get(panel)) != null && !collection.isEmpty()) {
            List list = (List) concurrentHashMap.get(panel);
            InterfaceC2318311Fi6<C724320SMp> interfaceC2318311Fi62 = this.LIZLLL;
            if (interfaceC2318311Fi62 != null) {
                interfaceC2318311Fi62.onSuccess(C726440SUt.LIZ(list));
                return;
            }
            return;
        }
        EffectPlatform effectPlatformLIZIZ = this.LIZIZ.LIZIZ(panel);
        IEffectPlatformBaseListener<PanelInfoModel> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<PanelInfoModel>() { // from class: X.1Fi4
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(PanelInfoModel panelInfoModel) {
                PanelInfoModel response = panelInfoModel;
                Intrinsics.checkNotNullParameter(response, "response");
                String panel2 = panel;
                List<EffectCategoryModel> categoryList = response.getCategory_list();
                Intrinsics.checkNotNullParameter(panel2, "panel");
                Intrinsics.checkNotNullParameter(categoryList, "categoryList");
                ((ConcurrentHashMap) C505120Jkh.LIZIZ).put(panel2, categoryList);
                InterfaceC2318311Fi6<C724320SMp> interfaceC2318311Fi63 = this.LIZLLL;
                if (interfaceC2318311Fi63 != null) {
                    interfaceC2318311Fi63.onSuccess(C726440SUt.LIZ(response.getCategory_list()));
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(PanelInfoModel panelInfoModel, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                C0SV4 c0sv4 = new C0SV4(exception.LIZLLL, exception.LIZ);
                InterfaceC2318311Fi6<C724320SMp> interfaceC2318311Fi63 = this.LIZLLL;
                if (interfaceC2318311Fi63 != null) {
                    interfaceC2318311Fi63.LIZ(c0sv4);
                }
            }
        };
        effectPlatformLIZIZ.getClass();
        effectPlatformLIZIZ.LJIIL().LJI(panel, false, "", 0, 0, false, false, null, iEffectPlatformBaseListener);
    }

    @Override // X.InterfaceC726420SUr
    public final void LJFF(final C726390SUo listener, final String resourceId) {
        EffectPlatform effectPlatform;
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Effect effectLIZ = C505120Jkh.LIZ(resourceId);
        if (effectLIZ == null) {
            listener.LIZ(resourceId, new C0SV4(new IllegalStateException("AVEEffectPlatform#fetchEffect, effect is not exist effectListCache."), -1));
            return;
        }
        if (this.LIZJ.contains(resourceId)) {
            effectPlatform = (EffectPlatform) this.LIZIZ.LJ.getValue();
        } else {
            effectPlatform = (EffectPlatform) this.LIZIZ.LIZLLL.getValue();
        }
        effectPlatform.LJII(effectLIZ, new InterfaceC2315761Fdz() { // from class: X.1Fi5
            @Override // X.InterfaceC2315761Fdz
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Effect effect2 = effect;
                if (effect2 != null && effect2.getUnzipPath().length() > 0) {
                    listener.onSuccess(resourceId, effect2.getUnzipPath());
                } else {
                    listener.LIZ(resourceId, new C0SV4(new IllegalStateException("effect is null or effect unzipPath is empty"), -1));
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(Effect effect, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                listener.LIZ(resourceId, new C0SV4(exception.LIZLLL, exception.LIZ));
            }

            @Override // X.InterfaceC2315761Fdz
            public final void onProgress(Effect effect, int i, long j) {
                listener.LJLJLLL(i, resourceId);
            }
        });
    }

    @Override // X.InterfaceC726420SUr
    public final void LIZ(final String panel, boolean z, final C726380SUn c726380SUn) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        c726380SUn.onStart();
        if (C505120Jkh.LIZJ(panel)) {
            c726380SUn.onSuccess(C726440SUt.LIZIZ((List) ((ConcurrentHashMap) C505120Jkh.LIZ).get(panel)));
        } else {
            this.LIZIZ.LIZIZ(panel).LJIIIIZZ(panel, z, null, new IEffectPlatformBaseListener<EffectChannelResponse>() { // from class: X.1Fi2
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) throws JSONException {
                    EffectChannelResponse response = effectChannelResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    List<Effect> effectList = response.getAll_category_effects();
                    List<String> url_prefix = response.getUrl_prefix();
                    if (!url_prefix.isEmpty()) {
                        for (Effect effect : effectList) {
                            String extra = effect.getExtra();
                            if (extra != null && !StringsKt__StringsKt.isBlank(extra)) {
                                String extra2 = effect.getExtra();
                                Intrinsics.checkNotNull(extra2);
                                JSONObject jSONObject = new JSONObject(extra2);
                                jSONObject.put("prefix", CollectionsKt___CollectionsKt.first((List) url_prefix));
                                effect.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            }
                        }
                    }
                    String panel2 = panel;
                    Intrinsics.checkNotNullParameter(panel2, "panel");
                    Intrinsics.checkNotNullParameter(effectList, "effectList");
                    ((ConcurrentHashMap) C505120Jkh.LIZ).put(panel2, effectList);
                    C2318261Fi1 c2318261Fi1 = this;
                    String str = panel;
                    Iterator<T> it = effectList.iterator();
                    while (it.hasNext()) {
                        c2318261Fi1.LIZIZ.LIZIZ(str).LJIJI((Effect) it.next());
                    }
                    List<? extends ResourceItem> listLIZIZ = C726440SUt.LIZIZ(effectList);
                    EffectPlatformProvider effectPlatformProvider = this.LIZIZ;
                    String panel3 = panel;
                    effectPlatformProvider.getClass();
                    Intrinsics.checkNotNullParameter(panel3, "panel");
                    if (effectPlatformProvider.LIZJ.contains(panel3)) {
                        Set<String> set = this.LIZJ;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                        Iterator<T> it2 = listLIZIZ.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((ResourceItem) it2.next()).getResourceId());
                        }
                        set.addAll(arrayList);
                    }
                    InterfaceC2318311Fi6<ResourceItem> interfaceC2318311Fi6 = c726380SUn;
                    if (interfaceC2318311Fi6 != null) {
                        interfaceC2318311Fi6.onSuccess(listLIZIZ);
                    }
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(EffectChannelResponse effectChannelResponse, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    C0SV4 c0sv4 = new C0SV4(exception.LIZLLL, exception.LIZ);
                    InterfaceC2318311Fi6<ResourceItem> interfaceC2318311Fi6 = c726380SUn;
                    if (interfaceC2318311Fi6 != null) {
                        interfaceC2318311Fi6.LIZ(c0sv4);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC726420SUr
    public final void LJI(final String panel, String category, final C726370SUm c726370SUm) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        c726370SUm.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(panel);
        sb.append(category);
        final String panel2 = StringBuilderCache.release(sb);
        if (C505120Jkh.LIZJ(panel2)) {
            Intrinsics.checkNotNullParameter(panel2, "panel");
            c726370SUm.onSuccess(C726440SUt.LIZIZ((List) ((ConcurrentHashMap) C505120Jkh.LIZ).get(panel2)));
        } else {
            this.LIZIZ.LIZIZ(panel).LJ(panel, category, 0, 0, 0, "0", null, new IEffectPlatformBaseListener<CategoryPageModel>() { // from class: X.1Fi3
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(CategoryPageModel categoryPageModel) {
                    List<Effect> arrayList;
                    CategoryPageModel response = categoryPageModel;
                    Intrinsics.checkNotNullParameter(response, "response");
                    CategoryEffectModel category_effects = response.getCategory_effects();
                    if (category_effects == null || (arrayList = category_effects.getCategory_effects()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    String panel3 = panel2;
                    Intrinsics.checkNotNullParameter(panel3, "panel");
                    ((ConcurrentHashMap) C505120Jkh.LIZ).put(panel3, arrayList);
                    C2318261Fi1 c2318261Fi1 = this;
                    String str = panel;
                    Iterator<T> it = arrayList.iterator();
                    while (it.hasNext()) {
                        c2318261Fi1.LIZIZ.LIZIZ(str).LJIJI((Effect) it.next());
                    }
                    InterfaceC2318311Fi6<ResourceItem> interfaceC2318311Fi6 = c726370SUm;
                    if (interfaceC2318311Fi6 != null) {
                        interfaceC2318311Fi6.onSuccess(C726440SUt.LIZIZ(arrayList));
                    }
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(CategoryPageModel categoryPageModel, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    C0SV4 c0sv4 = new C0SV4(exception.LIZLLL, exception.LIZ);
                    InterfaceC2318311Fi6<ResourceItem> interfaceC2318311Fi6 = c726370SUm;
                    if (interfaceC2318311Fi6 != null) {
                        interfaceC2318311Fi6.LIZ(c0sv4);
                    }
                }
            });
        }
    }
}
