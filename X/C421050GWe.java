package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.property.AICreationSuperPreload;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.IRVFetcher;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreateEffectHistoryCategory;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationMobHelper;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationNormalEffectPreloadTask;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.QueryCustomizedEffectsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421050GWe implements IRVFetcher<AICreateEffectHistoryCategory, C0GWQ> {
    public final C0GDR LIZ;
    public final Map<String, Pair<Boolean, Integer>> LIZIZ;
    public final Map<String, Integer> LIZJ;

    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    public final void preloadFirst(ICategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
    }

    public C421050GWe(C0GDR effectPlatform) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.LIZ = effectPlatform;
        this.LIZIZ = new HashMap();
        this.LIZJ = new HashMap();
    }

    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final boolean hasMore(AICreateEffectHistoryCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        Pair pair = (Pair) ((HashMap) this.LIZIZ).get(category.getName());
        boolean z = false;
        if (pair != null && !((Boolean) pair.getFirst()).booleanValue()) {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    public final void loadMore(ICategory iCategory, IFetcherCallback callback) {
        AICreateEffectHistoryCategory category = (AICreateEffectHistoryCategory) iCategory;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ThreadExtensionKt.LIZIZ(new ALambdaS283S0300000_9(this, (C421050GWe) category, (AICreateEffectHistoryCategory) callback, (IFetcherCallback<? super C0GWQ>) 13));
    }

    @Override // com.ss.android.ugc.aweme.rv.IRVFetcher
    public final void LIZ(ICategory iCategory, IFetcherCallback callback, boolean z, String str, String str2) {
        AICreateEffectHistoryCategory category = (AICreateEffectHistoryCategory) iCategory;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ThreadExtensionKt.LIZIZ(new ALambdaS283S0300000_9(this, (C421050GWe) category, (AICreateEffectHistoryCategory) callback, (IFetcherCallback<? super C0GWQ>) 11));
    }

    public static void LIZIZ(final C421050GWe c421050GWe, final int i, final int i2, final String str, final IFetcherCallback iFetcherCallback) {
        EffectPlatform effectPlatform;
        final Function1 function1 = null;
        c421050GWe.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        EffectManager effectManager = c421050GWe.LIZ.getEffectManager();
        if (effectManager != null && (effectPlatform = effectManager.getEffectPlatform()) != null) {
            effectPlatform.LJIIL().LJIIIIZZ("chuangzuo", MapsKt__MapsKt.mapOf(TuplesKt.to("cus_type", ProfileManager.VERSION), TuplesKt.to("cursor", String.valueOf(i)), TuplesKt.to("count", String.valueOf(6)), TuplesKt.to("sorting_position", String.valueOf(i2))), new IEffectPlatformBaseListener<QueryCustomizedEffectsData>() { // from class: X.0GWJ
                public final /* synthetic */ int LJ = 6;

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(QueryCustomizedEffectsData queryCustomizedEffectsData) {
                    List<Effect> effects;
                    boolean zBooleanValue;
                    int iIntValue;
                    LoadType loadType;
                    ArrayList arrayList;
                    QueryCustomizedEffectsData response = queryCustomizedEffectsData;
                    Intrinsics.checkNotNullParameter(response, "response");
                    IFetcherCallback<C0GWQ> iFetcherCallback2 = iFetcherCallback;
                    boolean z = false;
                    if (iFetcherCallback2 != null) {
                        C421050GWe c421050GWe2 = c421050GWe;
                        String str2 = str;
                        int i3 = i;
                        Map<String, Pair<Boolean, Integer>> map = c421050GWe2.LIZIZ;
                        Boolean has_more = response.getHas_more();
                        if (has_more != null) {
                            zBooleanValue = has_more.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                        Integer cursor = response.getCursor();
                        if (cursor != null) {
                            iIntValue = cursor.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        ((HashMap) map).put(str2, TuplesKt.to(boolValueOf, Integer.valueOf(iIntValue)));
                        ((HashMap) c421050GWe2.LIZJ).put(str2, Integer.valueOf(response.getSorting_position()));
                        if (i3 == 0) {
                            loadType = LoadType.FIRST;
                        } else {
                            loadType = LoadType.MORE;
                        }
                        List<Effect> effects2 = response.getEffects();
                        if (effects2 != null) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects2, 10));
                            Iterator<T> it = effects2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(new Effect((Effect) it.next()));
                            }
                        } else {
                            arrayList = null;
                        }
                        iFetcherCallback2.onFetchSuccess(loadType, new C0GWQ(arrayList, Intrinsics.areEqual(response.getHas_more(), Boolean.TRUE)));
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (function1 != null) {
                        z = true;
                    }
                    AICreationMobHelper.LIZJ(true, jCurrentTimeMillis2, z, i, this.LJ, i2, false);
                    Function1<Object, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(response);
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
                    IFetcherCallback<C0GWQ> iFetcherCallback2 = iFetcherCallback;
                    if (iFetcherCallback2 != null) {
                        if (i == 0) {
                            loadType = LoadType.FIRST;
                        } else {
                            loadType = LoadType.MORE;
                        }
                        iFetcherCallback2.onFetchFailed(loadType, exception.LIZ, exception.LIZIZ);
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (function1 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    AICreationMobHelper.LIZJ(false, jCurrentTimeMillis2, z, i, this.LJ, i2, false);
                }
            });
        }
    }
}
