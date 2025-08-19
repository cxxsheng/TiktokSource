package X;

import Y.AConsumerS101S0100000_14;
import android.content.SharedPreferences;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.BindViewHolderListener;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.util.ECFMPLynxLoadResult;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedImagePrefetchConfig;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedState;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.android.shopping.mall.feed.ECMallFeedLocalStorage;
import com.bytedance.android.shopping.mall.homepage.model.NativeMallApiException;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS31S2100000_6;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Muu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587890Muu implements ECHybridNetworkTask.Callback, InterfaceC586220MsD {
    public final /* synthetic */ ECMallFeedComponent LIZ;

    public C587890Muu(ECMallFeedComponent eCMallFeedComponent) {
        this.LIZ = eCMallFeedComponent;
    }

    public final void LJII(String apiKey) {
        DataEngineWrapper dataEngineWrapper;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if ((Intrinsics.areEqual(apiKey, "homepage") || Intrinsics.areEqual(apiKey, "favorite_feed")) && (dataEngineWrapper = this.LIZ.r) != null) {
            dataEngineWrapper.onNetStart(System.currentTimeMillis());
        }
    }

    public static boolean LJI(HomePageDTO homePageDTO, ECHybridListVO eCHybridListVO) {
        Object next;
        boolean z;
        boolean z2;
        ECHybridListDTO feed;
        List<ECHybridListSectionDTO> sections;
        HomePageBffDTO bff = homePageDTO.getBff();
        if (bff != null && (feed = bff.getFeed()) != null && (sections = feed.getSections()) != null) {
            Iterator<T> it = sections.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((ECHybridListSectionDTO) next).getSectionId(), MiPushMessage.KEY_TITLE)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
        } else {
            next = null;
        }
        if (next != null) {
            z = true;
        } else {
            z = false;
        }
        ArrayList<ECHybridListSectionVO> sections2 = eCHybridListVO.getSections();
        if (sections2 != null) {
            Iterator<ECHybridListSectionVO> it2 = sections2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ECHybridListSectionVO next2 = it2.next();
                if (Intrinsics.areEqual(next2.getSectionId(), MiPushMessage.KEY_TITLE)) {
                    if (next2 != null) {
                        z2 = true;
                    }
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return true;
        }
        return false;
    }

    public final void LJFF(final HomePageDTO homePageDTO, String str) {
        final String strLJIIIIZZ = this.LIZ.LJIIIIZZ(str);
        final ECMallFeedComponent eCMallFeedComponent = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new Callable() { // from class: X.0AzJ
            @Override // java.util.concurrent.Callable
            public final Object call() {
                boolean z;
                int size;
                String str2;
                List listSplit$default;
                ECMallFeedLocalStorage eCMallFeedLocalStorage = (ECMallFeedLocalStorage) eCMallFeedComponent.L.getValue();
                if (eCMallFeedLocalStorage == null) {
                    return null;
                }
                String key = strLJIIIIZZ;
                String json = GsonProtectorUtils.toJson(new Gson(), homePageDTO);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                Intrinsics.checkNotNullParameter(key, "key");
                if (!StringsKt__StringsKt.isBlank(key)) {
                    String string = eCMallFeedLocalStorage.LIZIZ().getString("key_set", null);
                    ArrayList arrayList = new ArrayList();
                    if (string != null && !StringsKt__StringsKt.isBlank(string)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z && string != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"|"}, false, 0, 6, (Object) null)) != null) {
                        Iterator it = listSplit$default.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next());
                        }
                    }
                    eCMallFeedLocalStorage.LJFF = arrayList;
                    SharedPreferences.Editor editorEdit = eCMallFeedLocalStorage.LIZIZ().edit();
                    List<String> list = eCMallFeedLocalStorage.LJFF;
                    if (list != null) {
                        if (!((ArrayList) list).contains(key)) {
                            while (true) {
                                List<String> list2 = eCMallFeedLocalStorage.LJFF;
                                if (list2 != null) {
                                    size = ((ArrayList) list2).size();
                                } else {
                                    size = -1;
                                }
                                if (size < eCMallFeedLocalStorage.LIZLLL) {
                                    break;
                                }
                                List<String> list3 = eCMallFeedLocalStorage.LJFF;
                                if (list3 != null && (str2 = (String) CollectionsKt___CollectionsKt.lastOrNull((List) list3)) != null) {
                                    Intrinsics.checkNotNull(editorEdit);
                                    Intrinsics.checkNotNullExpressionValue(editorEdit.remove(C284870AzK.LIZ(str2)).remove(str2), "remove(...)");
                                    List<String> list4 = eCMallFeedLocalStorage.LJFF;
                                    if (list4 != null) {
                                        ((ArrayList) list4).remove(str2);
                                    }
                                }
                            }
                        } else {
                            List<String> list5 = eCMallFeedLocalStorage.LJFF;
                            if (list5 != null) {
                                ((ArrayList) list5).remove(key);
                            }
                        }
                        List<String> list6 = eCMallFeedLocalStorage.LJFF;
                        if (list6 != null) {
                            ((ArrayList) list6).add(0, key);
                        }
                        StringBuilder sb = new StringBuilder();
                        List<String> list7 = eCMallFeedLocalStorage.LJFF;
                        if (list7 != null) {
                            Iterator it2 = ((ArrayList) list7).iterator();
                            while (it2.hasNext()) {
                                sb.append((String) it2.next());
                                sb.append("|");
                            }
                        }
                        eCMallFeedLocalStorage.LIZIZ().edit().putString("key_set", StringsKt__StringsKt.removeSuffix(sb, "|").toString()).apply();
                    }
                    Intrinsics.checkNotNull(editorEdit);
                    Lazy<Integer> lazy = ECMallFeedLocalStorage.LJI;
                    SharedPreferences.Editor editorPutString = editorEdit.putLong(C284870AzK.LIZ(key), System.currentTimeMillis()).putString(key, json);
                    Intrinsics.checkNotNullExpressionValue(editorPutString, "putString(...)");
                    editorPutString.apply();
                }
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS31S2100000_6(this.LIZ, str, strLJIIIIZZ, 4), 35), new AConsumerS101S0100000_14((Function1) new ALambdaS31S2100000_6(this.LIZ, str, strLJIIIIZZ, 5), 35)), "subscribe(...)");
    }

    @Override // X.InterfaceC586220MsD
    public final void LIZ(long j, long j2, ECFMPLynxLoadResult lynxLoadResult) {
        ECMallFeedState eCMallFeedState;
        ECHybridListEngine eCHybridListEngine;
        ECHybridListAdapter adapter;
        C583450Mnk c583450Mnk;
        Intrinsics.checkNotNullParameter(lynxLoadResult, "lynxLoadResult");
        if (Intrinsics.areEqual(lynxLoadResult.LIZ, "cache")) {
            DataEngineWrapper dataEngineWrapper = this.LIZ.r;
            if (dataEngineWrapper != null) {
                dataEngineWrapper.LJJIIZI(j);
            }
            DataEngineWrapper dataEngineWrapper2 = this.LIZ.r;
            if (dataEngineWrapper2 != null) {
                dataEngineWrapper2.LJJIJIIJI(lynxLoadResult.LJ);
            }
            DataEngineWrapper dataEngineWrapper3 = this.LIZ.r;
            if (dataEngineWrapper3 != null) {
                dataEngineWrapper3.LJJIJ(lynxLoadResult.LJFF);
            }
            this.LIZ.LJIIIZ();
            return;
        }
        DataEngineWrapper dataEngineWrapper4 = this.LIZ.r;
        if (dataEngineWrapper4 == null || (c583450Mnk = dataEngineWrapper4.LIZJ) == null || c583450Mnk.LJIIJJI() == null) {
            DataEngineWrapper dataEngineWrapper5 = this.LIZ.r;
            if (dataEngineWrapper5 != null) {
                dataEngineWrapper5.onFirstScreen(j);
            }
            DataEngineWrapper dataEngineWrapper6 = this.LIZ.r;
            if (dataEngineWrapper6 != null) {
                dataEngineWrapper6.LJJIIJ(j2);
            }
        }
        DataEngineWrapper dataEngineWrapper7 = this.LIZ.r;
        if (dataEngineWrapper7 != null) {
            dataEngineWrapper7.LJI = lynxLoadResult;
        }
        ECMallFeedComponent eCMallFeedComponent = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("firstScreenRendered at ");
        sb.append(j);
        StringBuilderCache.release(sb);
        eCMallFeedComponent.getClass();
        ECMallFeedComponent eCMallFeedComponent2 = this.LIZ;
        C587920Mux c587920Mux = eCMallFeedComponent2.q;
        if (eCMallFeedComponent2.D) {
            eCMallFeedState = ECMallFeedState.REFRESH_SUCCESS;
        } else {
            eCMallFeedState = ECMallFeedState.INIT_SUCCESS;
        }
        c587920Mux.onFeedStateChanged(eCMallFeedState);
        ECMallFeedComponent eCMallFeedComponent3 = this.LIZ;
        if (!eCMallFeedComponent3.D) {
            eCMallFeedComponent3.D = true;
        }
        eCMallFeedComponent3.E = true;
        C588100MvF c588100MvF = (C588100MvF) eCMallFeedComponent3.H.getValue();
        ECHybridListEngine eCHybridListEngine2 = c588100MvF.LIZIZ.n.LJJIL;
        if (eCHybridListEngine2 != null) {
            eCHybridListEngine2.getRecyclerView().LJJJ(new ALambdaS487S0200000_14(c588100MvF, c588100MvF.LIZIZ, 49));
        }
        final ECMallFeedComponent eCMallFeedComponent4 = this.LIZ;
        if (!eCMallFeedComponent4.U) {
            eCMallFeedComponent4.U = true;
            final ECMallFeedImagePrefetchConfig eCMallFeedImagePrefetchConfig = eCMallFeedComponent4.b.LJFF;
            if (eCMallFeedImagePrefetchConfig != null && eCMallFeedImagePrefetchConfig.LIZJ && (eCHybridListEngine = eCMallFeedComponent4.n.LJJIL) != null && (adapter = eCHybridListEngine.getAdapter()) != null) {
                adapter.addBindListener(new BindViewHolderListener() { // from class: X.0Mv4
                    @Override // com.bytedance.android.ec.hybrid.list.ability.BindViewHolderListener
                    public final void onBind(int i) {
                        ECHybridListEngine eCHybridListEngine3;
                        ECNAMallCardExtra eCNAMallCardExtraLIZJ;
                        DataEngineWrapper dataEngineWrapper8;
                        int i2;
                        ECMallFeedImagePrefetchConfig eCMallFeedImagePrefetchConfig2 = eCMallFeedImagePrefetchConfig;
                        if ((eCMallFeedImagePrefetchConfig2.LIZ && (i2 = eCMallFeedImagePrefetchConfig2.LIZIZ) > 0 && i < i2 - 1) || (eCHybridListEngine3 = eCMallFeedComponent4.n.LJJIL) == null) {
                            return;
                        }
                        int iMin = Math.min(eCMallFeedImagePrefetchConfig2.LIZLLL + i + 1, eCHybridListEngine3.getRealItemCount());
                        while (true) {
                            i++;
                            if (i < iMin) {
                                ECHybridListItemVO dataByPosition = eCHybridListEngine3.getDataByPosition(i);
                                if (dataByPosition != null && (eCNAMallCardExtraLIZJ = dataByPosition.LIZJ()) != null && (dataEngineWrapper8 = eCMallFeedComponent4.r) != null) {
                                    dataEngineWrapper8.LJJIJLIJ(eCNAMallCardExtraLIZJ);
                                }
                            } else {
                                return;
                            }
                        }
                    }
                });
            }
        }
    }

    public static void LJIIIIZZ(C587890Muu c587890Muu, String apiKey, C588000Mv5 result) {
        ECMallFeedState eCMallFeedState;
        ECMallFeedState eCMallFeedState2;
        BffBizInfo bizInfo;
        C583450Mnk c583450Mnk;
        DataEngineWrapper dataEngineWrapper;
        c587890Muu.getClass();
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!Intrinsics.areEqual(apiKey, "homepage") && !Intrinsics.areEqual(apiKey, "favorite_feed")) {
            return;
        }
        try {
            c587890Muu.LIZ.LJIIIZ();
            ECMallFeedComponent eCMallFeedComponent = c587890Muu.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initOrRefresh ");
            sb.append(apiKey);
            sb.append(" network success at ");
            sb.append(System.currentTimeMillis());
            StringBuilderCache.release(sb);
            eCMallFeedComponent.getClass();
            ECMallFeedComponent eCMallFeedComponent2 = c587890Muu.LIZ;
            C587920Mux c587920Mux = eCMallFeedComponent2.q;
            if (eCMallFeedComponent2.D) {
                eCMallFeedState2 = ECMallFeedState.REFRESH_DATA_PREPARED;
            } else {
                eCMallFeedState2 = ECMallFeedState.INIT_DATA_PREPARED;
            }
            c587920Mux.onFeedStateChanged(eCMallFeedState2);
            DataEngineWrapper dataEngineWrapper2 = c587890Muu.LIZ.r;
            if (dataEngineWrapper2 != null && (c583450Mnk = dataEngineWrapper2.LIZJ) != null && c583450Mnk.LJIJ() != null && (dataEngineWrapper = c587890Muu.LIZ.r) != null) {
                dataEngineWrapper.onNetEnd(System.currentTimeMillis());
            }
            HomePageDTO homePageDTO = result.LIZIZ;
            if (homePageDTO == null) {
                homePageDTO = (HomePageDTO) new Gson().fromJson(result.LIZ, HomePageDTO.class);
            }
            Intrinsics.checkNotNull(homePageDTO);
            String str = c587890Muu.LIZ.b.LIZIZ;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                C587910Muw.LIZ(homePageDTO, str);
            }
            if (!c587890Muu.LIZ.D && Intrinsics.areEqual(apiKey, "homepage")) {
                c587890Muu.LJFF(homePageDTO, apiKey);
            }
            c587890Muu.LIZ.n.LJJIJIIJIL(apiKey, result.LIZ, null);
            c587890Muu.LIZ.n.LJJJJLL.LJJIIJ(homePageDTO, 1);
            HomePageBffDTO bff = homePageDTO.getBff();
            if (bff != null && (bizInfo = bff.getBizInfo()) != null) {
                c587890Muu.LIZ.G = bizInfo.getEcSceneId();
            }
            c587890Muu.LIZ.LJIILIIL(homePageDTO);
            DataEngineWrapper dataEngineWrapper3 = c587890Muu.LIZ.r;
            if (dataEngineWrapper3 != null) {
                dataEngineWrapper3.onLoadStart(System.currentTimeMillis());
            }
            ECHybridListVO eCHybridListVO = result.LIZLLL;
            if (eCHybridListVO != null && LJI(homePageDTO, eCHybridListVO)) {
                c587890Muu.LIZ.n.LJJJJZI(true, homePageDTO, result.LIZLLL, true, false);
            } else {
                c587890Muu.LIZ.n.LJJJJZI(true, homePageDTO, null, true, false);
            }
            ECMallFeedComponent eCMallFeedComponent3 = c587890Muu.LIZ;
            if (!eCMallFeedComponent3.F) {
                return;
            }
            eCMallFeedComponent3.E = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.f.ecm25", "onet1suof", "java/lang/Exception", ProfileManager.VERSION);
            ECMallFeedComponent eCMallFeedComponent4 = c587890Muu.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initOrRefresh ");
            sb2.append(apiKey);
            sb2.append(" network failed at ");
            sb2.append(System.currentTimeMillis());
            StringBuilderCache.release(sb2);
            eCMallFeedComponent4.getClass();
            ECMallFeedComponent eCMallFeedComponent5 = c587890Muu.LIZ;
            C587920Mux c587920Mux2 = eCMallFeedComponent5.q;
            if (eCMallFeedComponent5.D) {
                eCMallFeedState = ECMallFeedState.REFRESH_FAILED;
            } else {
                eCMallFeedState = ECMallFeedState.INIT_FAILED;
            }
            c587920Mux2.onFeedStateChanged(eCMallFeedState);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
        C582800Mmh.LIZIZ(str, str2, eCHybridNetworkVO);
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        LJIIIIZZ(this, apiKey, C587940Muz.LIZ(result, this.LIZ.b.LIZIZ));
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZLLL(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        C582800Mmh.LIZJ(apiKey, result, requestVO);
        if (Intrinsics.areEqual(apiKey, "homepage")) {
            ((ArrayList) this.LIZ.H0).add(0);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
        NativeMallApiException nativeMallApiException;
        ECMallFeedState eCMallFeedState;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(t2, "t");
        String message = null;
        if (t2 instanceof NativeMallApiException) {
            nativeMallApiException = (NativeMallApiException) t2;
        } else {
            nativeMallApiException = null;
        }
        DataEngineWrapper dataEngineWrapper = this.LIZ.r;
        if (dataEngineWrapper != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (nativeMallApiException != null) {
                numValueOf = Integer.valueOf(nativeMallApiException.getStatusCode());
                message = nativeMallApiException.getMessage();
            } else {
                numValueOf = null;
            }
            dataEngineWrapper.onNetError(jCurrentTimeMillis, numValueOf, message);
        }
        ECMallFeedComponent eCMallFeedComponent = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initOrRefresh ");
        sb.append(apiKey);
        sb.append(" network failed at ");
        sb.append(System.currentTimeMillis());
        StringBuilderCache.release(sb);
        eCMallFeedComponent.getClass();
        ECMallFeedComponent eCMallFeedComponent2 = this.LIZ;
        C587920Mux c587920Mux = eCMallFeedComponent2.q;
        if (eCMallFeedComponent2.D) {
            eCMallFeedState = ECMallFeedState.REFRESH_FAILED;
        } else {
            eCMallFeedState = ECMallFeedState.INIT_FAILED;
        }
        c587920Mux.onFeedStateChanged(eCMallFeedState);
    }
}
