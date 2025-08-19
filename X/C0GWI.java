package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.property.AICreationEnableSuite;
import com.ss.android.ugc.aweme.property.AICreationMultipleStyles;
import com.ss.android.ugc.aweme.property.AICreationSuperPreload;
import com.ss.android.ugc.aweme.property.LoraPortraitSupportManage;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.IRVFetcher;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AICategory;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationMobHelper;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationNormalEffectPreloadTask;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationSuitePreloadTask;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.QueryCustomizedEffectsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS26S0200100_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GWI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GWI implements IRVFetcher<AICategory, C0GWP> {
    public final C0GDR LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Map<String, Integer> LIZLLL;
    public final Map<String, Integer> LJ;
    public final Map<String, String> LJFF;
    public final Map<String, Object> LJI;
    public final Map<String, Long> LJII;

    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    public final boolean hasMore(ICategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return true;
    }

    public C0GWI(C0GDR effectPlatform) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.LIZ = effectPlatform;
        this.LIZIZ = 12;
        this.LIZJ = 6;
        this.LIZLLL = new HashMap();
        this.LJ = new HashMap();
        this.LJFF = new HashMap();
        this.LJI = new HashMap();
        this.LJII = new HashMap();
    }

    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    public final void preloadFirst(ICategory iCategory) {
        AICategory category = (AICategory) iCategory;
        Intrinsics.checkNotNullParameter(category, "category");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadFirst ");
        sb.append(category.getName());
        sb.append(" start...");
        ToolsLogUtil.d(c1339120kqJ, "AITemplateFetcher", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (category instanceof AICategory.My) {
            LIZIZ(this, 0, 0, this.LIZIZ, category.getName(), null, new ALambdaS26S0200100_9(category, this, jCurrentTimeMillis, 12), 32);
            return;
        }
        if (category instanceof AICategory.Server) {
            AICreationEffectDownloader.LIZ.getClass();
            String str = AICreationEffectDownloader.LIZIZ;
            String key = ((AICategory.Server) category).getKey();
            int i = this.LIZIZ;
            String str2 = (String) ((HashMap) this.LJFF).get(category.getName());
            if (str2 == null) {
                str2 = "";
            }
            LIZJ(this, str, key, 0, 0, i, str2, category.getName(), null, new ALambdaS26S0200100_9(category, this, jCurrentTimeMillis, 13), 128);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    public final void loadMore(ICategory iCategory, IFetcherCallback callback) {
        int iIntValue;
        int iIntValue2;
        AICategory category = (AICategory) iCategory;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iIntValue3 = 0;
        if (category instanceof AICategory.My) {
            Integer num = (Integer) ((HashMap) this.LIZLLL).get(category.getName());
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = 0;
            }
            Integer num2 = (Integer) ((HashMap) this.LJ).get(category.getName());
            if (num2 != null) {
                iIntValue3 = num2.intValue();
            }
            LIZIZ(this, iIntValue2, iIntValue3, this.LIZJ, category.getName(), callback, null, 64);
            return;
        }
        if (category instanceof AICategory.Server) {
            AICreationEffectDownloader.LIZ.getClass();
            String str = AICreationEffectDownloader.LIZIZ;
            String key = ((AICategory.Server) category).getKey();
            Integer num3 = (Integer) ((HashMap) this.LIZLLL).get(category.getName());
            if (num3 != null) {
                iIntValue = num3.intValue();
            } else {
                iIntValue = 0;
            }
            Integer num4 = (Integer) ((HashMap) this.LJ).get(category.getName());
            if (num4 != null) {
                iIntValue3 = num4.intValue();
            }
            int i = this.LIZJ;
            String str2 = (String) ((HashMap) this.LJFF).get(category.getName());
            if (str2 == null) {
                str2 = "";
            }
            LIZJ(this, str, key, iIntValue, iIntValue3, i, str2, category.getName(), callback, null, 256);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void LIZLLL(String str, QueryCustomizedEffectsData queryCustomizedEffectsData, int i, IFetcherCallback<? super C0GWP> iFetcherCallback) {
        int iIntValue;
        LoadType loadType;
        ArrayList arrayList;
        List<Effect> effects = queryCustomizedEffectsData.getEffects();
        if (effects != null) {
            effects.toString();
        }
        Map<String, Integer> map = this.LIZLLL;
        Integer cursor = queryCustomizedEffectsData.getCursor();
        if (cursor != null) {
            iIntValue = cursor.intValue();
        } else {
            iIntValue = 0;
        }
        ((HashMap) map).put(str, Integer.valueOf(iIntValue));
        ((HashMap) this.LJ).put(str, Integer.valueOf(queryCustomizedEffectsData.getSorting_position()));
        if (i == 0) {
            loadType = LoadType.FIRST;
        } else {
            loadType = LoadType.MORE;
        }
        List<Effect> effects2 = queryCustomizedEffectsData.getEffects();
        if (effects2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects2, 10));
            Iterator<T> it = effects2.iterator();
            while (it.hasNext()) {
                arrayList.add(new Effect((Effect) it.next()));
            }
        } else {
            arrayList = null;
        }
        iFetcherCallback.onFetchSuccess(loadType, new C0GWP(arrayList, Intrinsics.areEqual(queryCustomizedEffectsData.getHas_more(), Boolean.TRUE)));
    }

    public final void LJ(String str, CategoryPageModel categoryPageModel, int i, IFetcherCallback<? super C0GWP> iFetcherCallback) {
        List<Effect> category_effects;
        int cursor;
        int sorting_position;
        String version;
        LoadType loadType;
        List<Effect> category_effects2;
        CategoryEffectModel category_effects3 = categoryPageModel.getCategory_effects();
        ArrayList arrayList = null;
        if (category_effects3 != null) {
            category_effects = category_effects3.getCategory_effects();
        } else {
            category_effects = null;
        }
        String.valueOf(category_effects);
        Map<String, Integer> map = this.LIZLLL;
        CategoryEffectModel category_effects4 = categoryPageModel.getCategory_effects();
        boolean z = false;
        if (category_effects4 != null) {
            cursor = category_effects4.getCursor();
        } else {
            cursor = 0;
        }
        ((HashMap) map).put(str, Integer.valueOf(cursor));
        Map<String, Integer> map2 = this.LJ;
        CategoryEffectModel category_effects5 = categoryPageModel.getCategory_effects();
        if (category_effects5 != null) {
            sorting_position = category_effects5.getSorting_position();
        } else {
            sorting_position = 0;
        }
        ((HashMap) map2).put(str, Integer.valueOf(sorting_position));
        Map<String, String> map3 = this.LJFF;
        CategoryEffectModel category_effects6 = categoryPageModel.getCategory_effects();
        if (category_effects6 == null || (version = category_effects6.getVersion()) == null) {
            version = "";
        }
        ((HashMap) map3).put(str, version);
        CategoryEffectModel category_effects7 = categoryPageModel.getCategory_effects();
        if (category_effects7 != null && category_effects7.getHas_more()) {
            z = true;
        }
        if (i == 0) {
            loadType = LoadType.FIRST;
        } else {
            loadType = LoadType.MORE;
        }
        CategoryEffectModel category_effects8 = categoryPageModel.getCategory_effects();
        if (category_effects8 != null && (category_effects2 = category_effects8.getCategory_effects()) != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(category_effects2, 10));
            Iterator<T> it = category_effects2.iterator();
            while (it.hasNext()) {
                arrayList2.add(new Effect((Effect) it.next()));
            }
            arrayList = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!C418540GMn.LJJJI((Effect) next)) {
                    arrayList.add(next);
                }
            }
        }
        iFetcherCallback.onFetchSuccess(loadType, new C0GWP(arrayList, z));
    }

    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    public final void LIZ(ICategory iCategory, final IFetcherCallback callback, boolean z, String str, String str2) {
        int iIntValue;
        int iIntValue2;
        AICategory category = (AICategory) iCategory;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iIntValue3 = 0;
        if (category instanceof AICategory.My) {
            Object obj = ((HashMap) this.LJI).get(category.getName());
            if (obj != null) {
                LIZLLL(category.getName(), (QueryCustomizedEffectsData) obj, 0, callback);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Integer num = (Integer) ((HashMap) this.LIZLLL).get(category.getName());
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Integer num2 = (Integer) ((HashMap) this.LJ).get(category.getName());
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                }
                AICreationMobHelper.LIZJ(true, jCurrentTimeMillis2, false, iIntValue2, this.LIZIZ, iIntValue3, true);
                return;
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadFirst ");
            sb.append(category.getName());
            sb.append(" from server start...");
            ToolsLogUtil.d(c1339120kqJ, "AITemplateFetcher", StringBuilderCache.release(sb));
            LIZIZ(this, 0, 0, this.LIZIZ, category.getName(), callback, null, 64);
            return;
        }
        if (category instanceof AICategory.Server) {
            String key = ((AICategory.Server) category).getKey();
            AICreationEffectDownloader.LIZ.getClass();
            if (Intrinsics.areEqual(key, AICreationEffectDownloader.LIZJ) && LoraPortraitSupportManage.LIZ()) {
                LoraPortraitFetcherKt.LIZIZ(FetchPortraitScene.HotLoadFirst, new C0GFA() { // from class: X.0GWK
                    @Override // X.C0GFA
                    public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
                    }

                    @Override // X.C0GFA
                    public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
                    }

                    @Override // X.C0GFA
                    public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                    }

                    @Override // X.C0GFA
                    public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                        AiPortraitModelStruct model;
                        C0GWL c0gwl;
                        if (aiProfileModelResponse != null && (model = aiProfileModelResponse.getModel()) != null && model.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
                            IFetcherCallback<C0GWP> iFetcherCallback = callback;
                            if ((iFetcherCallback instanceof C0GWL) && (c0gwl = (C0GWL) iFetcherCallback) != null) {
                                c0gwl.LLLLIILLL(aiProfileModelResponse);
                            }
                        }
                    }
                });
            }
            Object obj2 = ((HashMap) this.LJI).get(category.getName());
            if (obj2 != null) {
                LJ(category.getName(), (CategoryPageModel) obj2, 0, callback);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                Integer num3 = (Integer) ((HashMap) this.LIZLLL).get(category.getName());
                if (num3 != null) {
                    iIntValue = num3.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num4 = (Integer) ((HashMap) this.LJ).get(category.getName());
                if (num4 != null) {
                    iIntValue3 = num4.intValue();
                }
                AICreationMobHelper.LIZLLL(true, jCurrentTimeMillis3, false, iIntValue, this.LIZIZ, iIntValue3, category.getMobName(), true);
                return;
            }
            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadFirst ");
            sb2.append(category.getName());
            sb2.append(" from server start...");
            ToolsLogUtil.d(c1339120kqJ2, "AITemplateFetcher", StringBuilderCache.release(sb2));
            String str3 = AICreationEffectDownloader.LIZIZ;
            String key2 = ((AICategory.Server) category).getKey();
            int i = this.LIZIZ;
            String str4 = (String) ((HashMap) this.LJFF).get(category.getName());
            if (str4 == null) {
                str4 = "";
            }
            LIZJ(this, str3, key2, 0, 0, i, str4, category.getName(), callback, null, 256);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static void LIZIZ(final C0GWI c0gwi, final int i, final int i2, final int i3, final String str, IFetcherCallback iFetcherCallback, Function1 function1, int i4) {
        EffectPlatform effectPlatform;
        final IFetcherCallback iFetcherCallback2 = iFetcherCallback;
        final Function1 function12 = null;
        if ((i4 & 32) != 0) {
            iFetcherCallback2 = null;
        }
        if ((i4 & 64) == 0) {
            function12 = function1;
        }
        c0gwi.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        EffectManager effectManager = c0gwi.LIZ.getEffectManager();
        if (effectManager != null && (effectPlatform = effectManager.getEffectPlatform()) != null) {
            effectPlatform.LJIIL().LJIIIIZZ("chuangzuo", MapsKt__MapsKt.mapOf(TuplesKt.to("cus_type", ProfileManager.VERSION), TuplesKt.to("cursor", String.valueOf(i)), TuplesKt.to("count", String.valueOf(i3)), TuplesKt.to("sorting_position", String.valueOf(i2))), new IEffectPlatformBaseListener<QueryCustomizedEffectsData>() { // from class: X.0GWH
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(QueryCustomizedEffectsData queryCustomizedEffectsData) {
                    boolean z;
                    List<Effect> effects;
                    QueryCustomizedEffectsData response = queryCustomizedEffectsData;
                    Intrinsics.checkNotNullParameter(response, "response");
                    IFetcherCallback<C0GWP> iFetcherCallback3 = iFetcherCallback2;
                    if (iFetcherCallback3 != null) {
                        c0gwi.LIZLLL(str, response, i, iFetcherCallback3);
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (function12 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    AICreationMobHelper.LIZJ(true, jCurrentTimeMillis2, z, i, i3, i2, false);
                    Function1<Object, Unit> function13 = function12;
                    if (function13 != null) {
                        function13.invoke(response);
                    }
                    if (AICreationSuperPreload.LIZ() && (effects = response.getEffects()) != null) {
                        RecordTaskManager.LIZIZ(new AICreationNormalEffectPreloadTask(effects));
                    }
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(QueryCustomizedEffectsData queryCustomizedEffectsData, ExceptionResult exception) {
                    boolean z;
                    LoadType loadType;
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    IFetcherCallback<C0GWP> iFetcherCallback3 = iFetcherCallback2;
                    if (iFetcherCallback3 != null) {
                        if (i == 0) {
                            loadType = LoadType.FIRST;
                        } else {
                            loadType = LoadType.MORE;
                        }
                        iFetcherCallback3.onFetchFailed(loadType, exception.LIZ, exception.LIZIZ);
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (function12 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    AICreationMobHelper.LIZJ(false, jCurrentTimeMillis2, z, i, i3, i2, false);
                }
            });
        }
    }

    public static void LIZJ(final C0GWI c0gwi, String str, final String str2, final int i, final int i2, final int i3, String str3, final String str4, IFetcherCallback iFetcherCallback, Function1 function1, int i4) {
        EffectPlatform effectPlatform;
        final Function1 function12 = function1;
        final IFetcherCallback iFetcherCallback2 = iFetcherCallback;
        if ((i4 & 128) != 0) {
            iFetcherCallback2 = null;
        }
        if ((i4 & 256) != 0) {
            function12 = null;
        }
        c0gwi.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        EffectManager effectManager = c0gwi.LIZ.getEffectManager();
        if (effectManager != null && (effectPlatform = effectManager.getEffectPlatform()) != null) {
            effectPlatform.LJI(str, str2, i3, i, i2, str3, null, new IEffectPlatformBaseListener<CategoryPageModel>() { // from class: X.0GWG
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(CategoryPageModel categoryPageModel) {
                    boolean z;
                    CategoryEffectModel category_effects;
                    List<Effect> category_effects2;
                    List<Effect> listEmptyList;
                    List<Effect> listEmptyList2;
                    CategoryPageModel response = categoryPageModel;
                    Intrinsics.checkNotNullParameter(response, "response");
                    IFetcherCallback<C0GWP> iFetcherCallback3 = iFetcherCallback2;
                    if (iFetcherCallback3 != null) {
                        c0gwi.LJ(str4, response, i, iFetcherCallback3);
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (function12 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    AICreationMobHelper.LIZLLL(true, jCurrentTimeMillis2, z, i, i3, i2, str2, false);
                    Function1<Object, Unit> function13 = function12;
                    if (function13 != null) {
                        function13.invoke(response);
                    }
                    if (AICreationSuperPreload.LIZ()) {
                        CategoryEffectModel category_effects3 = response.getCategory_effects();
                        if (category_effects3 == null || (listEmptyList2 = category_effects3.getCategory_effects()) == null) {
                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        RecordTaskManager.LIZIZ(new AICreationNormalEffectPreloadTask(listEmptyList2));
                    }
                    if (AICreationEnableSuite.LIZ()) {
                        CategoryEffectModel category_effects4 = response.getCategory_effects();
                        if (category_effects4 == null || (listEmptyList = category_effects4.getCategory_effects()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        RecordTaskManager.LIZIZ(new AICreationSuitePreloadTask(listEmptyList));
                    }
                    if (AICreationMultipleStyles.LIZ() && (category_effects = response.getCategory_effects()) != null && (category_effects2 = category_effects.getCategory_effects()) != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(category_effects2, 10));
                        Iterator<T> it = category_effects2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new Effect((Effect) it.next()));
                        }
                        C0G48.LIZ = arrayList;
                    }
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(CategoryPageModel categoryPageModel, ExceptionResult exception) {
                    boolean z;
                    LoadType loadType;
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    IFetcherCallback<C0GWP> iFetcherCallback3 = iFetcherCallback2;
                    if (iFetcherCallback3 != null) {
                        if (i == 0) {
                            loadType = LoadType.FIRST;
                        } else {
                            loadType = LoadType.MORE;
                        }
                        iFetcherCallback3.onFetchFailed(loadType, exception.LIZ, exception.LIZIZ);
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (function12 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    AICreationMobHelper.LIZLLL(false, jCurrentTimeMillis2, z, i, i3, i2, str2, false);
                }
            });
        }
    }
}
