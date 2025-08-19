package Y;

import X.AbstractC1172400gVP;
import X.C1166630gM6;
import X.C1166650gM8;
import X.C1166800gMN;
import X.C1169080gQ3;
import X.C1178140gef;
import X.C1180480giR;
import X.C1181120gjT;
import X.C1181820gkb;
import X.C1184670gpC;
import X.C1189880gxb;
import X.C1189990gxm;
import X.C1190520gyd;
import X.C1194800h5X;
import X.C1194880h5f;
import X.C1198520hBX;
import X.C1223940hqX;
import android.view.View;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityCoinTaskBannerResponse;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchDynamicTabResponse;
import com.ss.android.ugc.aweme.discover.model.SearchTaskDataResult;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule;
import com.ss.android.ugc.aweme.search.tag.network.model.response.SearchLongpressTagResponse;
import com.ss.android.ugc.aweme.search.vision.CommoditySearchActivity;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchSugFragment;
import com.ss.android.ugc.aweme.search.visualsearch.model.SuggestWord;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.BBox;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class AContinuationS674S0100000_26 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            case 12:
                return then$12(this, task);
            case 13:
                return then$13(this, task);
            case 14:
                return then$14(this, task);
            case 15:
                return then$15(this, task);
            case 16:
                return then$16(this, task);
            default:
                return null;
        }
    }

    public AContinuationS674S0100000_26(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$10(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        ((CommoditySearchActivity) aContinuationS674S0100000_26.l0).d4();
        return Unit.INSTANCE;
    }

    public static final Object then$11(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        ((ChunkDataStream) task.getResult()).subscribe((C1198520hBX) aContinuationS674S0100000_26.l0);
        return task;
    }

    public static final Object then$12(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        ((ChunkDataStream) task.getResult()).subscribe((C1198520hBX) aContinuationS674S0100000_26.l0);
        return task;
    }

    public static final Object then$14(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        ChunkDataStream chunkDataStream = (ChunkDataStream) task.getResult();
        if (chunkDataStream != null) {
            chunkDataStream.subscribe((C1194800h5X) aContinuationS674S0100000_26.l0);
        }
        return task;
    }

    public static final Object then$16(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        ChunkDataStream chunkDataStream = (ChunkDataStream) task.getResult();
        if (chunkDataStream != null) {
            chunkDataStream.subscribe((C1190520gyd) aContinuationS674S0100000_26.l0);
        }
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$3(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        ((C1223940hqX) aContinuationS674S0100000_26.l0).a.postValue(task.getResult());
        return task;
    }

    public static final Object then$6(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        ((C1184670gpC) aContinuationS674S0100000_26.l0).LIZJ = null;
        return Unit.INSTANCE;
    }

    public static final Object then$15(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        C1194880h5f c1194880h5f = (C1194880h5f) task.getResult();
        if (c1194880h5f != null && c1194880h5f.LJIILLIIL() != null) {
            ((Function1) aContinuationS674S0100000_26.l0).invoke(c1194880h5f.LJIILLIIL());
        }
        return task;
    }

    public static final Object then$5(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        if (((AbstractC1172400gVP) aContinuationS674S0100000_26.l0).LJIILJJIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hit downgrade, retry once, predictId: ");
            sb.append(((AbstractC1172400gVP) aContinuationS674S0100000_26.l0).LJFF);
            CachalotALog.LJ("PrefetchContext", StringBuilderCache.release(sb));
            return ((AbstractC1172400gVP) aContinuationS674S0100000_26.l0).LIZJ(true);
        }
        return task;
    }

    public static final Object then$8(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        ChunkDataStream chunkDataStream;
        Unit unit = null;
        if (task != null) {
            chunkDataStream = (ChunkDataStream) task.getResult();
        } else {
            chunkDataStream = null;
        }
        final C1181820gkb c1181820gkb = (C1181820gkb) aContinuationS674S0100000_26.l0;
        if (chunkDataStream != null) {
            try {
                chunkDataStream.subscribe(new ChunkDataObserver<BaseResponse>() { // from class: X.0gkc
                    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                    public final void onComplete() {
                        c1181820gkb.getClass();
                    }

                    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                    public final void onNext(BaseResponse baseResponse) {
                        c1181820gkb.onNext(baseResponse);
                    }

                    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                    public final void onFailed(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        c1181820gkb.onFailed(e);
                    }
                });
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.req1.ECSearchRequestViewModel$requestChunkApi$1", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return task;
            }
        }
        Result.m1866constructorimpl(unit);
        return task;
    }

    public static final Object then$0(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        List<TabFeedModel> listLIZ;
        SearchDynamicTabResponse searchDynamicTabResponse;
        C1180480giR c1180480giRLJJLJLI;
        if (task != null && (searchDynamicTabResponse = (SearchDynamicTabResponse) task.getResult()) != null && (c1180480giRLJJLJLI = searchDynamicTabResponse.LJJLJLI()) != null) {
            listLIZ = c1180480giRLJJLJLI.LIZ();
        } else {
            listLIZ = null;
        }
        Function1 onSuccess = (Function1) aContinuationS674S0100000_26.l0;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (listLIZ != null) {
            for (TabFeedModel tabFeedModel : listLIZ) {
                if (Intrinsics.areEqual(tabFeedModel.isDefaultLanding, Boolean.TRUE)) {
                    onSuccess.invoke(tabFeedModel);
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return task;
    }

    public static final Object then$2(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        if (task == null || task.isCancelled() || task.isFaulted() || (task.isCompleted() && ((BaseResponse) task.getResult()).status_code != 0)) {
            ((C1178140gef) aContinuationS674S0100000_26.l0).a.postValue(5);
            return null;
        }
        C1178140gef c1178140gef = (C1178140gef) aContinuationS674S0100000_26.l0;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        SearchCommodityCoinTaskBannerResponse response = (SearchCommodityCoinTaskBannerResponse) result;
        c1178140gef.getClass();
        Intrinsics.checkNotNullParameter(response, "response");
        c1178140gef.f = response;
        ((C1178140gef) aContinuationS674S0100000_26.l0).a.postValue(4);
        return null;
    }

    public static final Object then$7(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        SearchTaskDataResult searchTaskDataResult;
        Integer numValueOf;
        if (task != null) {
            searchTaskDataResult = (SearchTaskDataResult) task.getResult();
        } else {
            searchTaskDataResult = null;
        }
        if (searchTaskDataResult == null) {
            C1166630gM6 c1166630gM6 = (C1166630gM6) aContinuationS674S0100000_26.l0;
            if (c1166630gM6 != null) {
                c1166630gM6.LJJII(-1);
            }
            C1169080gQ3 c1169080gQ3 = C1169080gQ3.LIZ;
            C1169080gQ3.LIZIZ.setValue(new C1166800gMN(0, null, false, ""));
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remainTime: ");
        C1166630gM6 c1166630gM6LIZ = searchTaskDataResult.LIZ();
        if (c1166630gM6LIZ != null) {
            numValueOf = Integer.valueOf(c1166630gM6LIZ.LJIIIIZZ());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1181120gjT.LIZ("ResultPagePrefetchTAG", StringBuilderCache.release(sb));
        C1166630gM6 c1166630gM6LIZ2 = searchTaskDataResult.LIZ();
        if (c1166630gM6LIZ2 == null) {
            return null;
        }
        C1166650gM8 c1166650gM8 = C1166650gM8.a;
        C1166650gM8.LIZ(c1166630gM6LIZ2, Integer.valueOf(c1166630gM6LIZ2.LJIIIIZZ()), true);
        c1166630gM6LIZ2.LJJII(c1166630gM6LIZ2.LJIIIIZZ());
        C1169080gQ3 c1169080gQ32 = C1169080gQ3.LIZ;
        C1169080gQ3.LIZIZ.setValue(new C1166800gMN(1, c1166630gM6LIZ2, true, "feed"));
        return Unit.INSTANCE;
    }

    public static final Object then$9(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        SearchVTagInfo searchVTagInfo;
        final BBox bBox;
        List<SearchVTagInfo> list;
        SearchLongpressTagResponse searchLongpressTagResponse = (SearchLongpressTagResponse) task.getResult();
        LPSVisualSearchBaseModule lPSVisualSearchBaseModule = (LPSVisualSearchBaseModule) aContinuationS674S0100000_26.l0;
        if (searchLongpressTagResponse != null && (list = searchLongpressTagResponse.tags) != null) {
            searchVTagInfo = (SearchVTagInfo) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            searchVTagInfo = null;
        }
        lPSVisualSearchBaseModule.p = searchVTagInfo;
        LPSVisualSearchBaseModule lPSVisualSearchBaseModule2 = (LPSVisualSearchBaseModule) aContinuationS674S0100000_26.l0;
        SearchVTagInfo searchVTagInfo2 = lPSVisualSearchBaseModule2.p;
        if (searchVTagInfo2 != null && (bBox = searchVTagInfo2.bBox) != null) {
            DuxTextView duxTextView = lPSVisualSearchBaseModule2.l;
            if (duxTextView != null) {
                duxTextView.setText(searchVTagInfo2.tagName);
            }
            final LPSVisualSearchBaseModule lPSVisualSearchBaseModule3 = (LPSVisualSearchBaseModule) aContinuationS674S0100000_26.l0;
            View view = lPSVisualSearchBaseModule3.n;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hhC
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 278
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1218150hhC.run():void");
                    }
                });
            }
            return null;
        }
        lPSVisualSearchBaseModule2.LJJLI(true);
        return null;
    }

    public static final Object then$1(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        Object obj;
        Object obj2;
        Object obj3;
        if (task == null || task.isCancelled() || task.isFaulted() || (task.isCompleted() && ((BaseResponse) task.getResult()).status_code != 0)) {
            ((C1178140gef) aContinuationS674S0100000_26.l0).a.postValue(3);
            return null;
        }
        C1178140gef c1178140gef = (C1178140gef) aContinuationS674S0100000_26.l0;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        SearchCommodityCoinTaskBannerResponse response = (SearchCommodityCoinTaskBannerResponse) result;
        c1178140gef.getClass();
        Intrinsics.checkNotNullParameter(response, "response");
        c1178140gef.e = response;
        if (Intrinsics.areEqual(response.LJJZZIII(), Boolean.TRUE)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, Object> mapLJJZZI = response.LJJZZI();
            if (mapLJJZZI != null) {
                obj = mapLJJZZI.get("activity_id");
            } else {
                obj = null;
            }
            linkedHashMap.put("activity_id", obj);
            Map<String, Object> mapLJJZZI2 = response.LJJZZI();
            if (mapLJJZZI2 != null) {
                obj2 = mapLJJZZI2.get("scan_time");
            } else {
                obj2 = null;
            }
            linkedHashMap.put("scan_time", String.valueOf(obj2));
            Map<String, Object> mapLJJZZI3 = response.LJJZZI();
            if (mapLJJZZI3 != null) {
                obj3 = mapLJJZZI3.get("coin_amount");
            } else {
                obj3 = null;
            }
            linkedHashMap.put("coin_amount", String.valueOf(obj3));
            c1178140gef.g = linkedHashMap;
        }
        ((C1178140gef) aContinuationS674S0100000_26.l0).a.postValue(2);
        return null;
    }

    public static final Object then$13(AContinuationS674S0100000_26 aContinuationS674S0100000_26, Task task) {
        String wordPrefix;
        CommentExtraInfo extraInfo;
        if (task.isCompleted()) {
            ArrayList arrayList = new ArrayList();
            List<TypeWords> listLIZ = ((SuggestWordResponse) task.getResult()).LIZ();
            if (listLIZ != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listLIZ) {
                    if (Intrinsics.areEqual(((TypeWords) obj).getType(), "feed_bar")) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    List<Word> listLIZLLL = ((TypeWords) it.next()).LIZLLL();
                    if (listLIZLLL != null) {
                        for (Word word : listLIZLLL) {
                            Params params = word.getParams();
                            if (params != null && (extraInfo = params.getExtraInfo()) != null) {
                                wordPrefix = extraInfo.getWordPrefix();
                            } else {
                                wordPrefix = null;
                            }
                            SuggestWord suggestWord = new SuggestWord();
                            suggestWord.setText(word.getWord());
                            suggestWord.setPrefix(wordPrefix);
                            suggestWord.setId(word.getId());
                            arrayList.add(suggestWord);
                        }
                    }
                }
            }
            VisualSearchSugFragment visualSearchSugFragment = (VisualSearchSugFragment) aContinuationS674S0100000_26.l0;
            C1189990gxm c1189990gxm = visualSearchSugFragment.d;
            if (c1189990gxm != null) {
                c1189990gxm.k = arrayList;
            }
            C1189880gxb c1189880gxb = visualSearchSugFragment.g;
            if (c1189880gxb == null) {
                return null;
            }
            c1189880gxb.LLLLIL(arrayList);
            return Unit.INSTANCE;
        }
        if (task.isFaulted()) {
            String str = ((VisualSearchSugFragment) aContinuationS674S0100000_26.l0).c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSuggestWords error: ");
            sb.append(task.getError().getMessage());
            C1181120gjT.LIZJ(str, StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$4(Y.AContinuationS674S0100000_26 r11, bolts.Task r12) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS674S0100000_26.then$4(Y.AContinuationS674S0100000_26, bolts.Task):java.lang.Object");
    }
}
