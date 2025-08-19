package X;

import com.bytedance.android.live.browser.jsbridge.base.CanLoadFromLokiResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FileTreeWalk;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0nQ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438190nQ6 extends AbstractC1411930mjk<C1438200nQ7, CanLoadFromLokiResultModel> {
    public final void LJIIIIZZ(Effect effect) {
        CanLoadFromLokiResultModel canLoadFromLokiResultModel;
        List<String> listEmptyList;
        FileTreeWalk fileTreeWalkWalk$default;
        Sequence sequenceFilter;
        Sequence map;
        if (effect == null) {
            canLoadFromLokiResultModel = new CanLoadFromLokiResultModel();
            canLoadFromLokiResultModel.LIZ(CanLoadFromLokiResultModel.Code.Success);
            canLoadFromLokiResultModel.LIZIZ(Boolean.FALSE);
        } else {
            canLoadFromLokiResultModel = new CanLoadFromLokiResultModel();
            canLoadFromLokiResultModel.LIZIZ(Boolean.TRUE);
            canLoadFromLokiResultModel.LIZLLL(effect.getUnzipPath());
            final String unzipPath = effect.getUnzipPath();
            File file = new File(unzipPath);
            if (!file.exists() || (fileTreeWalkWalk$default = FilesKt__FileTreeWalkKt.walk$default(file, null, 1, null)) == null || (sequenceFilter = SequencesKt___SequencesKt.filter(fileTreeWalkWalk$default, AFLambdaS363S0000000_10.get$arr$(3))) == null || (map = SequencesKt___SequencesKt.map(sequenceFilter, new Function1<File, String>() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.CanLoadFromLokiMethod$getAllFiles$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(File file2) {
                    File it = file2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    String absolutePath = it.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    return StringsKt__StringsJVMKt.replace$default(absolutePath, unzipPath, "", false, 4, (Object) null);
                }
            })) == null || (listEmptyList = SequencesKt___SequencesKt.toList(map)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            canLoadFromLokiResultModel.LIZJ(listEmptyList);
        }
        finishWithResult(canLoadFromLokiResultModel);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result=");
        sb.append(JsonUtil.toJSONString(canLoadFromLokiResultModel));
        ALogger.i("CanLoadFromLokiMethod", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        final C1438200nQ7 params = (C1438200nQ7) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("params=");
        sb.append(JsonUtil.toJSONString(params));
        ALogger.i("CanLoadFromLokiMethod", StringBuilderCache.release(sb));
        List<String> list = LiveEffectContext.LJII;
        final EffectManager effectManagerLIZLLL = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL();
        effectManagerLIZLLL.fetchCategoryEffect(params.LIZIZ(), params.LIZ(), 0, 0, 0, "0", new IFetchCategoryEffectListener() { // from class: X.0nQ5
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("query effect error. msg=");
                sb2.append(e.getMsg());
                ALogger.e("CanLoadFromLokiMethod", StringBuilderCache.release(sb2), e.getException());
                this.LJIIIIZZ(null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) {
                CategoryEffectModel categoryEffects;
                List<Effect> effects;
                CategoryPageModel categoryPageModel2 = categoryPageModel;
                Effect effect = null;
                if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null && (effects = categoryEffects.getEffects()) != null) {
                    C1438200nQ7 c1438200nQ7 = params;
                    EffectManager effectManager = effectManagerLIZLLL;
                    Iterator<T> it = effects.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        Effect effect2 = (Effect) next;
                        if (Intrinsics.areEqual(effect2.getName(), c1438200nQ7.LIZJ()) && effectManager.isEffectReady(effect2) && effectManager.isEffectDownloaded(effect2)) {
                            effect = next;
                            break;
                        }
                    }
                    effect = effect;
                }
                this.LJIIIIZZ(effect);
            }
        });
    }
}
