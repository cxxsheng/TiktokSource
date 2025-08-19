package Y;

import X.C1219460hjJ;
import X.C1219510hjO;
import X.C1219520hjP;
import X.C1219530hjQ;
import X.C20055213Sh;
import X.C20073313Zg;
import X.InterfaceC1219470hjK;
import X.InterfaceC1219490hjM;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.constant.SuggestWordStateEnum;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public class AContinuationS31S1300000_26 implements Continuation {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS31S1300000_26 aContinuationS31S1300000_26, Task task) {
        SuggestWordStateEnum suggestWordStateEnum;
        String strYk1;
        String strRelease;
        String recallSource;
        String imprId;
        String id;
        TypeWords typeWords;
        List<Word> listLIZLLL;
        Word word;
        String word2;
        Aweme aweme;
        String aid;
        String aid2;
        Function0 function0 = (Function0) aContinuationS31S1300000_26.l1;
        if (function0 == null || ((Boolean) function0.invoke()).booleanValue()) {
            SearchLongBarViewModel searchLongBarViewModel = (SearchLongBarViewModel) aContinuationS31S1300000_26.l2;
            String str = aContinuationS31S1300000_26.s0;
            Function0 function02 = (Function0) aContinuationS31S1300000_26.l3;
            Intrinsics.checkNotNull(task);
            searchLongBarViewModel.getClass();
            if (task.isCompleted()) {
                List<TypeWords> listLIZ = ((SuggestWordResponse) task.getResult()).LIZ();
                if (listLIZ != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (listLIZLLL = typeWords.LIZLLL()) != null && (word = (Word) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL)) != null && (word2 = word.getWord()) != null && !StringsKt__StringsKt.isBlank(word2)) {
                    if (str != null && (aweme = searchLongBarViewModel.h) != null && aweme.getAid() != null) {
                        Aweme aweme2 = searchLongBarViewModel.h;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        if (!Intrinsics.areEqual(str, aid)) {
                            suggestWordStateEnum = SuggestWordStateEnum.NOT_MATCHED;
                            strYk1 = searchLongBarViewModel.Yk1();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("awemeId: ");
                            Aweme aweme3 = searchLongBarViewModel.h;
                            if (aweme3 != null) {
                                aid2 = aweme3.getAid();
                            } else {
                                aid2 = null;
                            }
                            sb.append(aid2);
                            sb.append(" is not matched fromGroupId: ");
                            sb.append(str);
                            strRelease = StringBuilderCache.release(sb);
                        }
                    }
                    suggestWordStateEnum = SuggestWordStateEnum.SUCCESS;
                    strYk1 = word.getWord();
                    id = word.getId();
                    imprId = word.getImprId();
                    if (imprId == null) {
                        SuggestWordResponse suggestWordResponse = (SuggestWordResponse) task.getResult();
                        if (suggestWordResponse != null) {
                            imprId = suggestWordResponse.LIZJ();
                        } else {
                            imprId = null;
                        }
                    }
                    Params params = word.getParams();
                    if (params != null) {
                        recallSource = params.getRecallSource();
                    } else {
                        recallSource = null;
                    }
                    if (function02 != null) {
                        function02.invoke();
                    }
                    strRelease = null;
                    searchLongBarViewModel.gl1(suggestWordStateEnum, searchLongBarViewModel.f, str, strYk1, id, imprId, recallSource, strRelease);
                } else {
                    suggestWordStateEnum = SuggestWordStateEnum.NULL;
                    strYk1 = searchLongBarViewModel.Yk1();
                    strRelease = "word is null";
                }
            } else {
                suggestWordStateEnum = SuggestWordStateEnum.FAIL;
                strYk1 = searchLongBarViewModel.Yk1();
                strRelease = "request failed";
            }
            id = null;
            imprId = null;
            recallSource = null;
            searchLongBarViewModel.gl1(suggestWordStateEnum, searchLongBarViewModel.f, str, strYk1, id, imprId, recallSource, strRelease);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$0(AContinuationS31S1300000_26 aContinuationS31S1300000_26, Task task) {
        Aweme aweme;
        ISimPlayer iSimPlayer;
        String aid;
        String message;
        String message2;
        if (task.isCancelled()) {
            CompletionBlock completionBlock = (CompletionBlock) aContinuationS31S1300000_26.l1;
            Exception error = task.getError();
            if (error == null || (message2 = error.getMessage()) == null) {
                message2 = "request canceled!";
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, message2, null, 4, null);
        } else if (task.isFaulted()) {
            CompletionBlock completionBlock2 = (CompletionBlock) aContinuationS31S1300000_26.l1;
            Exception error2 = task.getError();
            if (error2 == null || (message = error2.getMessage()) == null) {
                message = "request error!";
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, message, null, 4, null);
        } else {
            C1219460hjJ c1219460hjJ = (C1219460hjJ) aContinuationS31S1300000_26.l2;
            List<String> ids = ((InterfaceC1219470hjK) aContinuationS31S1300000_26.l3).getIds();
            List<Aweme> items = ((BatchDetailList) task.getResult()).getItems();
            c1219460hjJ.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = ids.iterator();
            while (true) {
                aweme = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (items != null) {
                    Iterator<T> it2 = items.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next2 = it2.next();
                            if (Intrinsics.areEqual(((Aweme) next2).getAid(), next)) {
                                aweme = next2;
                                break;
                            }
                        }
                    }
                }
                arrayList.add(aweme);
            }
            String cacheKey = aContinuationS31S1300000_26.s0;
            Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
            C1219530hjQ c1219530hjQ = C1219520hjP.LIZ;
            List list = (List) ((HashMap) c1219530hjQ.LIZ).get(cacheKey);
            String cacheKey2 = aContinuationS31S1300000_26.s0;
            if (list == null || arrayList.size() >= list.size()) {
                Intrinsics.checkNotNullParameter(cacheKey2, "cacheKey");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("data_manager save aweme for key=");
                sb.append(cacheKey2);
                ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
                ((HashMap) c1219530hjQ.LIZ).put(cacheKey2, arrayList);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request_method request success ");
            sb2.append(aContinuationS31S1300000_26.s0);
            sb2.append(' ');
            sb2.append(arrayList.size());
            ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb2));
            CompletionBlock completionBlock3 = (CompletionBlock) aContinuationS31S1300000_26.l1;
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1219490hjM.class));
            ((InterfaceC1219490hjM) xBaseModelCreateXModel).setStatus(1);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            C1219460hjJ c1219460hjJ2 = (C1219460hjJ) aContinuationS31S1300000_26.l2;
            InterfaceC1219470hjK interfaceC1219470hjK = (InterfaceC1219470hjK) aContinuationS31S1300000_26.l3;
            String cacheKey3 = aContinuationS31S1300000_26.s0;
            c1219460hjJ2.getClass();
            String awemeIdForPreCache = interfaceC1219470hjK.getAwemeIdForPreCache();
            if (awemeIdForPreCache != null) {
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next3 = it3.next();
                    Aweme aweme2 = (Aweme) next3;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, awemeIdForPreCache)) {
                        aweme = next3;
                        break;
                    }
                }
                Aweme aweme3 = aweme;
                if (aweme3 != null) {
                    Intrinsics.checkNotNullParameter(cacheKey3, "cacheKey");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("data_manager pre create player ");
                    sb3.append(cacheKey3);
                    ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb3));
                    C1219530hjQ c1219530hjQ2 = C1219520hjP.LIZ;
                    C1219510hjO c1219510hjO = c1219530hjQ2.LIZLLL;
                    if (c1219510hjO != null && (iSimPlayer = c1219510hjO.LIZIZ) != null) {
                        iSimPlayer.release();
                    }
                    C1219510hjO c1219510hjO2 = new C1219510hjO(ISimPlayerService.Companion.get().createPlayer(), cacheKey3);
                    c1219530hjQ2.LIZLLL = c1219510hjO2;
                    ISimPlayer iSimPlayer2 = c1219510hjO2.LIZIZ;
                    C20073313Zg c20073313Zg = new C20073313Zg();
                    c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIJ(aweme3.getAid(), aweme3.getVideo());
                    iSimPlayer2.prepareNext(c20073313Zg.LIZ());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS31S1300000_26(Object obj, CompletionBlock<InterfaceC1219490hjM> completionBlock, C1219460hjJ c1219460hjJ, InterfaceC1219470hjK interfaceC1219470hjK, String str) {
        this.$t = str;
        this.l1 = obj;
        this.l2 = completionBlock;
        this.l3 = c1219460hjJ;
        this.s0 = interfaceC1219470hjK;
    }
}
