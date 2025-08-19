package X;

import Y.ACallableS0S3311000_26;
import Y.AObjectS164S0100000_26;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.helper.imagex.experiment.SearchImageShrinkExperiment;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.abtest.experiment.VSearchRequestOptForImg;
import com.ss.android.ugc.aweme.search.abtest.experiment.VSearchRequestOptForImgDefaultRate;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchAINeedAICard;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchAINeedDoubleColumn;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchUpgrade;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchTabFragmentManager;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.aweme.services.external.IScanExtServiceKt;
import com.ss.android.ugc.aweme.services.external.ScanBox;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0h5Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194810h5Y extends BaseModule implements C0Z4H<C1194880h5f>, C0Z10, C0ZH2 {
    public C1194880h5f f;
    public boolean g;
    public boolean h;
    public int i;
    public C1194970h5o j;
    public VisualSearchViewModel k;
    public VisualSearchResultViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public C0ZJD<?> f3035m;
    public C1183850gns<?> q;
    public C1172020gUn r;

    /* renamed from: t, reason: collision with root package name */
    public Integer f3036t;
    public final C1196770h8i<C0Z16> d = new C1196770h8i<>();
    public final C1196770h8i<C1184720gpH<C1194880h5f>> e = new C1196770h8i<>();
    public final String n = "douyin_general_multi_modality_search";
    public final String o = "vision_general";
    public final int p = 101;
    public final C1183890gnw s = new C1183890gnw();
    public final AObjectS164S0100000_26 u = new AObjectS164S0100000_26(this, 197);

    @Override // X.C0Z4H
    public final void E(InterfaceC1184650gpA handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // X.C0Z4H
    public final void LJLJJL(C0Z4L interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
    }

    @Override // X.C0Z10
    public final void LLJJJIL() {
    }

    @Override // X.C0Z10
    public final String LLLLIIIILLL() {
        return "/aweme/v1/search/general/vision/";
    }

    @Override // X.C0Z4H
    public final Pair<Task<?>, C1894850zIe> LLLZLZ(RequestType requestType, Map<String, Object> params, C1172020gUn requestEnv) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        return null;
    }

    @Override // X.C0Z10
    public final String m0() {
        return "/aweme/v1/search/general/vision/";
    }

    @Override // X.C0Z4H
    public final boolean LLJJIJIL() {
        return this.g;
    }

    @Override // X.C0Z4H
    public final boolean isRefreshing() {
        return this.h;
    }

    @Override // X.C0Z4H
    public final void cancelAll() {
        C0ZJD<?> c0zjd = this.f3035m;
        if (c0zjd != null) {
            c0zjd.a = true;
        }
        this.f3035m = null;
    }

    @Override // X.C0ZH2
    public final void q(C891240Yr1 savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        C891240Yr1.LIZIZ(savedState, "request_params", this.q);
    }

    @Override // X.C0ZH2
    public final void LLLZIIL(C891240Yr1 savedState) {
        C1183850gns<?> c1183850gns;
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        Object objLIZ = savedState.LIZ("request_params");
        if ((objLIZ instanceof C1183850gns) && (c1183850gns = (C1183850gns) objLIZ) != null) {
            this.q = c1183850gns;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        this.k = C1194790h5W.LIZ(moduleContext.LIZJ);
        this.l = C837900WnB.LIZ(moduleContext.LIZJ);
        VisualSearchViewModel visualSearchViewModel = this.k;
        if (visualSearchViewModel != null && (liveData = (LiveData) visualSearchViewModel.g.getValue()) != null) {
            liveData.observeForever(this.u);
        }
    }

    public final void M0(C1184720gpH<C1194880h5f> c1184720gpH) {
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        String asString;
        BusinessDataItem next;
        VisualSearchResultViewModel visualSearchResultViewModel;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        String asString2;
        C1194880h5f c1194880h5f = c1184720gpH.LIZIZ;
        if (c1194880h5f != null && (businessData = c1194880h5f.getBusinessData()) != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (true) {
                asString = null;
                if (it.hasNext()) {
                    next = it.next();
                    JsonObject log = next.getLog();
                    if (log != null && (jsonElement2 = log.get("search_result_id")) != null && (asString2 = jsonElement2.getAsString()) != null && asString2.length() > 0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BusinessDataItem businessDataItem = next;
            if (businessDataItem != null && (visualSearchResultViewModel = this.l) != null) {
                JsonObject log2 = businessDataItem.getLog();
                if (log2 != null && (jsonElement = log2.get("search_result_id")) != null) {
                    asString = jsonElement.getAsString();
                }
                visualSearchResultViewModel.u = asString;
            }
        }
    }

    public final void K0(C1194970h5o requestAction) {
        int i;
        boolean z;
        String str;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(requestAction, "requestAction");
        C1183850gns<?> c1183850gns = requestAction.LIZIZ;
        if (!(c1183850gns instanceof C1194840h5b)) {
            return;
        }
        C1194840h5b c1194840h5b = (C1194840h5b) c1183850gns;
        VisualSearchViewModel visualSearchViewModel = this.k;
        if (visualSearchViewModel != null && visualSearchViewModel.el1()) {
            i = 1;
        } else {
            i = 0;
        }
        c1194840h5b.LJJ.setValue(c1194840h5b, C1194840h5b.LJJIZ[20], i);
        this.j = requestAction;
        String str2 = null;
        C1196770h8i.LJ(this.d, I0(requestAction, LoadState.START, null));
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            C1196770h8i.LJ(this.d, I0(requestAction, LoadState.ERROR, null));
            VisualSearchResultViewModel visualSearchResultViewModel = this.l;
            if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.f12216t) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            this.h = false;
            this.g = false;
            return;
        }
        this.f3036t = Integer.valueOf(c1183850gns.hashCode());
        C0ZJD<?> c0zjd = this.f3035m;
        if (c0zjd != null) {
            if (requestAction.LIZ == RequestType.REFRESH) {
                str = "detection_change";
            } else {
                str = "load_more";
            }
            c0zjd.c = str;
        }
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.l;
        if (visualSearchResultViewModel2 != null) {
            visualSearchResultViewModel2.bl1();
        }
        C0ZJD<ChunkDataStream<C1194880h5f>> c0zjd2 = new C0ZJD<>();
        this.f3035m = c0zjd2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network: start : ");
        sb.append(this.d.LJ);
        C0Y5L.LIZ("visual_qr_opt", StringBuilderCache.release(sb));
        this.s.LIZ = System.currentTimeMillis();
        VisualSearchViewModel visualSearchViewModel2 = this.k;
        if (visualSearchViewModel2 != null) {
            C1194840h5b c1194840h5b2 = (C1194840h5b) c1183850gns;
            C1183050gma c1183050gmaD0 = D0();
            Intrinsics.checkNotNull(c1183050gmaD0);
            if (requestAction.LIZ == RequestType.LOAD_MORE) {
                z = true;
            } else {
                z = false;
            }
            VisualSearchResultViewModel visualSearchResultViewModel3 = this.l;
            if (visualSearchResultViewModel3 != null) {
                str2 = visualSearchResultViewModel3.j;
            }
            visualSearchViewModel2.cl1(c1194840h5b2, c0zjd2, c1183050gmaD0, z, str2);
        }
        this.s.LIZIZ = System.currentTimeMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L0(boolean z) {
        String str;
        int iIntValue;
        T tLIZ;
        String str2;
        String scanType;
        Fragment fragment;
        FragmentActivity fragmentActivity;
        Fragment fragment2;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        Integer value2;
        VisualSearchViewModel visualSearchViewModel;
        NextLiveData<VisualSearchParams> nextLiveDataAl12;
        VisualSearchParams value3;
        T tLIZLLL;
        MutableLiveData<List<C1194990h5q>> mutableLiveDataJl1;
        List<C1194990h5q> value4;
        C1194990h5q c1194990h5q;
        MutableLiveData<List<C1195150h66>> mutableLiveDataHl1;
        List<C1195150h66> value5;
        List<C1195020h5t> listLJFF;
        C1195020h5t c1195020h5t;
        MutableLiveData mutableLiveDataDl1;
        Integer num;
        VisualSearchResultViewModel visualSearchResultViewModel = this.l;
        String str3 = null;
        if (visualSearchResultViewModel != null) {
            str = visualSearchResultViewModel.f;
        } else {
            str = null;
        }
        int iIntValue2 = 0;
        if (visualSearchResultViewModel != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1(this.o)) != null && (num = (Integer) mutableLiveDataDl1.getValue()) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.l;
        if (visualSearchResultViewModel2 != null && (mutableLiveDataHl1 = visualSearchResultViewModel2.hl1(this.o)) != null && (value5 = mutableLiveDataHl1.getValue()) != null && iIntValue < value5.size() && (listLJFF = value5.get(iIntValue).LJFF()) != null && (c1195020h5t = (C1195020h5t) CollectionsKt___CollectionsKt.firstOrNull((List) listLJFF)) != null) {
            tLIZ = c1195020h5t.LIZ();
        } else {
            tLIZ = 0;
        }
        objectRef.element = tLIZ;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        String str4 = "vision_general";
        if (objectRef.element == 0 && (visualSearchViewModel = this.k) != null && (nextLiveDataAl12 = visualSearchViewModel.al1()) != null && (value3 = nextLiveDataAl12.getValue()) != null && value3.isSuggestMode() == 1) {
            VisualSearchResultViewModel visualSearchResultViewModel3 = this.l;
            if (visualSearchResultViewModel3 != null && (mutableLiveDataJl1 = visualSearchResultViewModel3.jl1("vision_general")) != null && (value4 = mutableLiveDataJl1.getValue()) != null && (c1194990h5q = value4.get(iIntValue)) != null) {
                tLIZLLL = c1194990h5q.LIZLLL();
            } else {
                tLIZLLL = 0;
            }
            objectRef2.element = tLIZLLL;
        }
        VisualSearchResultViewModel visualSearchResultViewModel4 = this.l;
        if (visualSearchResultViewModel4 != null) {
            str2 = visualSearchResultViewModel4.j;
            MutableLiveData<Integer> mutableLiveData = visualSearchResultViewModel4.e;
            if (mutableLiveData != null && (value2 = mutableLiveData.getValue()) != null) {
                iIntValue2 = value2.intValue();
            }
        } else {
            str2 = null;
        }
        VisualSearchViewModel visualSearchViewModel2 = this.k;
        if (visualSearchViewModel2 != null && (nextLiveDataAl1 = visualSearchViewModel2.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
            scanType = value.getScanType();
        } else {
            scanType = null;
        }
        String strLIZIZ = VisualSearchTabFragmentManager.LIZIZ(iIntValue2, scanType);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C896120Yyt c896120YytLIZ = C891230Yr0.LIZ(fragment);
        if (c896120YytLIZ != null) {
            String str5 = (String) objectRef.element;
            if (!Intrinsics.areEqual(strLIZIZ, "general")) {
                str4 = strLIZIZ;
            }
            C896140Yyv c896140Yyv = new C896140Yyv(str, str5, str2, str4);
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                fragmentActivity = c0zhlB02.LIZJ;
            } else {
                fragmentActivity = null;
            }
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null) {
                fragment2 = c0zhlB03.LIZIZ;
            } else {
                fragment2 = null;
            }
            c896120YytLIZ.al1(c896140Yyv, fragmentActivity, fragment2);
        }
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        VisualSearchViewModel visualSearchViewModel3 = this.k;
        if (visualSearchViewModel3 != null) {
            str3 = visualSearchViewModel3.j;
        }
        C1190960gzL.LIZLLL(str, str3);
        Task.callInBackground(new ACallableS0S3311000_26(this, iIntValue, str2, str, strLIZIZ, z, objectRef, objectRef2, 1));
    }

    @Override // X.C0Z4H
    public final void LJJIIZI(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d.LIZ(lifecycleOwner, observer);
    }

    @Override // X.C0Z4H
    public final void LJJJJJ(LifecycleOwner lifecycleOwner, Observer<C1184720gpH<C1194880h5f>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.e.LIZ(lifecycleOwner, observer);
    }

    public final C1184720gpH<C1194880h5f> J0(C1194970h5o c1194970h5o, C1194880h5f c1194880h5f) {
        if (c1194880h5f != null) {
            return new C1184720gpH<>(c1194970h5o.LIZ, c1194880h5f, new C1184690gpE(MapsKt__MapsKt.toMutableMap(c1194970h5o.LIZIZ.LJJIJLIJ()), null, false, this.s, null));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0Z4H
    public final void LLLLZLLIL(C1172020gUn requestEnv, Map params) {
        C1194840h5b c1194840h5b;
        String imprId;
        LogPbBean logPb;
        String value;
        Integer num;
        String strLIZJ;
        String str;
        List<RectF> listGl1;
        int iIntValue;
        MutableLiveData mutableLiveDataDl1;
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        this.r = requestEnv;
        C1183850gns<?> c1183850gns = this.q;
        if (!this.g && !this.h && c1183850gns != null) {
            c1183850gns.LJJIZ(this.i);
            String str2 = null;
            if (c1183850gns instanceof C1194840h5b) {
                c1194840h5b = (C1194840h5b) c1183850gns;
            } else {
                c1194840h5b = null;
            }
            if (c1194840h5b != null) {
                c1194840h5b.LJJJLIIL(0);
                c1194840h5b.LJJJJLL(null);
                VisualSearchResultViewModel visualSearchResultViewModel = this.l;
                if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.d) != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                c1194840h5b.LJJJJZ(value);
                VisualSearchResultViewModel visualSearchResultViewModel2 = this.l;
                if (visualSearchResultViewModel2 != null && (mutableLiveDataDl1 = visualSearchResultViewModel2.dl1(this.o)) != null) {
                    num = (Integer) mutableLiveDataDl1.getValue();
                } else {
                    num = null;
                }
                c1194840h5b.LJJJJL(num);
                VisualSearchResultViewModel visualSearchResultViewModel3 = this.l;
                if (visualSearchResultViewModel3 != null && (listGl1 = visualSearchResultViewModel3.gl1(this.o)) != null && (!listGl1.isEmpty())) {
                    Integer numLJJJIL = c1194840h5b.LJJJIL();
                    if (numLJJJIL != null) {
                        iIntValue = numLJJJIL.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    strLIZJ = C1195720h71.LIZJ(listGl1.get(iIntValue));
                } else {
                    strLIZJ = null;
                }
                c1194840h5b.LJJJJJL(strLIZJ);
                if (SearchBcmChainSettings.LIZ()) {
                    c1194840h5b.LJJJJJ(null);
                }
                VisualSearchResultViewModel visualSearchResultViewModel4 = this.l;
                if (visualSearchResultViewModel4 != null) {
                    str = visualSearchResultViewModel4.o;
                } else {
                    str = null;
                }
                c1194840h5b.LJJJLZIJ(str);
                c1194840h5b.LJJIIJZLJL.setValue(c1194840h5b, C1194840h5b.LJJIZ[26], 1);
            }
            this.g = true;
            String strLJIIJJI = c1183850gns.LJIIJJI();
            if (strLJIIJJI == null || strLJIIJJI.length() == 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1194880h5f c1194880h5f = this.f;
                if (c1194880h5f != null && (logPb = c1194880h5f.getLogPb()) != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                linkedHashMap.put("last_refresh_search_id", imprId);
                VisualSearchResultViewModel visualSearchResultViewModel5 = this.l;
                if (visualSearchResultViewModel5 != null) {
                    str2 = visualSearchResultViewModel5.f;
                }
                linkedHashMap.put("vm_latest_search_id", str2);
                C881030YaY.LIZ.report("MixNetworkModule", linkedHashMap, new Exception("visual search loadMore search_id empty"));
            }
            K0(new C1194970h5o(RequestType.LOAD_MORE, c1183850gns));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0Z4H
    public final void LJJLIIIJL(C1172020gUn requestEnv, Map params) {
        Boolean bool;
        VisualSearchParams value;
        String searchFrom;
        String enterFrom;
        String enterFromSecond;
        String enterFromThird;
        Integer itemPlayTime;
        String groupId;
        String searchFrom2;
        ScanHistory scanData;
        List<ScanResultCrop> crops;
        ScanResultCrop scanResultCrop;
        String value2;
        Bitmap value3;
        byte[] bArrLIZJ;
        Long lValueOf;
        long j;
        int i;
        String tosUri;
        String tosUri2;
        String multiQueryOriginalUrl;
        int iIntValue;
        VisualResultState value4;
        String str;
        String enterFromSecond2;
        String value5;
        String str2;
        String enterFromSecond3;
        String str3;
        int i2;
        SearchData searchDataLJII;
        String keyword;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value6;
        Integer num;
        C1195330h6O c1195330h6O;
        C1195710h70 c1195710h70LIZIZ;
        String str4;
        MutableLiveData<String> mutableLiveData;
        String value7;
        NextLiveData<String> nextLiveData;
        int i3;
        C0ZHL c0zhlB0;
        SearchData searchDataLJII2;
        NextLiveData<VisualSearchParams> nextLiveDataAl12;
        VisualSearchParams value8;
        NextLiveData<VisualSearchParams> nextLiveDataAl13;
        VisualSearchParams value9;
        String vSearchWordsExtra;
        NextLiveData<VisualSearchParams> nextLiveDataAl14;
        VisualSearchParams value10;
        String searchIdForSync;
        NextLiveData<VisualResultState> nextLiveDataZk1;
        LiveData<Integer> liveDataCl1;
        Integer value11;
        String str5;
        MutableLiveData<List<C1195150h66>> mutableLiveDataHl1;
        List<C1195150h66> value12;
        VisualSearchResultViewModel visualSearchResultViewModel;
        MutableLiveData mutableLiveDataDl1;
        Integer num2;
        Object objFirstOrNull;
        String federationInfo;
        JSONObject jSONObject;
        String strIsPicInflow;
        MutableLiveData<Bitmap> mutableLiveData2;
        MutableLiveData<String> mutableLiveData3;
        MutableLiveData<List<C1195150h66>> mutableLiveDataHl12;
        List<C1195150h66> value13;
        ScanHistory scanData2;
        List<ScanResultCrop> crops2;
        ScanResultCrop scanResultCrop2;
        ScanBox box;
        RectF rectF;
        NextLiveData<VisualSearchParams> nextLiveDataAl15;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        this.r = requestEnv;
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.l;
        if (visualSearchResultViewModel2 != null) {
            String tabType = this.o;
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            bool = visualSearchResultViewModel2.fl1(tabType).LJIILJJIL;
        } else {
            bool = null;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            VisualSearchResultViewModel visualSearchResultViewModel3 = this.l;
            if (visualSearchResultViewModel3 != null) {
                visualSearchResultViewModel3.rl1(this.o, false);
            }
        } else if (bool == null) {
            VisualSearchResultViewModel visualSearchResultViewModel4 = this.l;
            if (visualSearchResultViewModel4 != null) {
                visualSearchResultViewModel4.rl1(this.o, true);
            }
        } else if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
            throw new NoWhenBranchMatchedException();
        }
        VisualSearchViewModel visualSearchViewModel = this.k;
        if (visualSearchViewModel != null && (nextLiveDataAl15 = visualSearchViewModel.al1()) != null) {
            value = nextLiveDataAl15.getValue();
        } else {
            value = null;
        }
        C1194840h5b c1194840h5b = new C1194840h5b();
        if (value != null) {
            searchFrom = value.getSearchFrom();
        } else {
            searchFrom = null;
        }
        c1194840h5b.LJJIJIIJI(searchFrom);
        if (value != null) {
            enterFrom = value.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c1194840h5b.LJIJ(enterFrom);
        c1194840h5b.LJJIIZ(this.n);
        if (value != null) {
            enterFromSecond = value.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        C1183910gny c1183910gny = c1194840h5b.LJIILIIL;
        KProperty<?>[] kPropertyArr = C1194840h5b.LJJIZ;
        c1183910gny.setValue(c1194840h5b, kPropertyArr[10], enterFromSecond);
        if (value != null) {
            enterFromThird = value.getEnterFromThird();
        } else {
            enterFromThird = null;
        }
        c1194840h5b.LJIILJJIL.setValue(c1194840h5b, kPropertyArr[11], enterFromThird);
        if (value != null) {
            itemPlayTime = value.getItemPlayTime();
        } else {
            itemPlayTime = null;
        }
        c1194840h5b.LJIIL.setValue(c1194840h5b, kPropertyArr[9], itemPlayTime);
        if (value != null) {
            groupId = value.getGroupId();
        } else {
            groupId = null;
        }
        c1194840h5b.LJIIJJI.setValue(c1194840h5b, kPropertyArr[8], groupId);
        if (value != null && (scanData2 = value.getScanData()) != null && (crops2 = scanData2.getCrops()) != null && (scanResultCrop2 = (ScanResultCrop) CollectionsKt___CollectionsKt.firstOrNull((List) crops2)) != null && (box = scanResultCrop2.getBox()) != null && (rectF = IScanExtServiceKt.toRectF(box)) != null) {
            c1194840h5b.LJJJJJL(C1195720h71.LIZJ(rectF));
        }
        VisualSearchResultViewModel visualSearchResultViewModel5 = this.l;
        if (visualSearchResultViewModel5 == null || (mutableLiveDataHl12 = visualSearchResultViewModel5.hl1(this.o)) == null || (value13 = mutableLiveDataHl12.getValue()) == null || value13.isEmpty()) {
            if (value != null) {
                if (value.getSearchVTag() != null) {
                    c1194840h5b.LJJJJZI(GsonProtectorUtils.toJson(GsonUtil.getGson(), value.getSearchVTag()));
                } else if (value != null && (scanData = value.getScanData()) != null && (crops = scanData.getCrops()) != null && (scanResultCrop = (ScanResultCrop) CollectionsKt___CollectionsKt.firstOrNull((List) crops)) != null) {
                    c1194840h5b.LJJJJZI(GsonProtectorUtils.toJson(GsonUtil.getGson(), C1195010h5s.LIZ(scanResultCrop)));
                }
            }
            if (c1194840h5b.LJJJJIZL() == null) {
                if (value != null) {
                    searchFrom2 = value.getSearchFrom();
                } else {
                    searchFrom2 = null;
                }
                if (Intrinsics.areEqual(searchFrom2, "multi_query")) {
                    c1194840h5b.LJJJJZI(value.getMmobjectTag());
                }
            }
        }
        VisualSearchResultViewModel visualSearchResultViewModel6 = this.l;
        if (visualSearchResultViewModel6 != null && (mutableLiveData3 = visualSearchResultViewModel6.d) != null) {
            value2 = mutableLiveData3.getValue();
        } else {
            value2 = null;
        }
        VisualSearchResultViewModel visualSearchResultViewModel7 = this.l;
        if (visualSearchResultViewModel7 != null && (mutableLiveData2 = visualSearchResultViewModel7.b) != null) {
            value3 = mutableLiveData2.getValue();
        } else {
            value3 = null;
        }
        if (value2 != null) {
            c1194840h5b.LJJJJZ(value2);
        } else if (value != null && (tosUri = value.getTosUri()) != null && tosUri.length() != 0) {
            if (value != null) {
                tosUri2 = value.getTosUri();
            } else {
                tosUri2 = null;
            }
            c1194840h5b.LJJJJZ(tosUri2);
        } else if (value3 != null && !value3.isRecycled()) {
            if (((C959680ayJ) VSearchRequestOptForImg.LIZIZ.getValue()).LIZ()) {
                C1190220gy9 c1190220gy9LIZIZ = C1190230gyA.LIZIZ();
                if (c1190220gy9LIZIZ != null) {
                    Task<byte[]> task = c1190220gy9LIZIZ.LIZIZ;
                    if (task != null && task.isCompleted()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    j = c1190220gy9LIZIZ.LIZJ;
                    Task<byte[]> task2 = c1190220gy9LIZIZ.LIZIZ;
                    if (task2 != null && task2.isCompleted() && (bArrLIZJ = (byte[]) new Pair(task2.getResult(), Long.valueOf(c1190220gy9LIZIZ.LIZJ)).getFirst()) != null) {
                        lValueOf = null;
                    }
                } else {
                    i = 0;
                    j = 0;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                bArrLIZJ = C1218180hhF.LIZJ(((Number) VSearchRequestOptForImgDefaultRate.LIZ.getValue()).intValue(), value3);
                C1190230gyA.LIZIZ = Integer.valueOf(bArrLIZJ.length / 1024);
                lValueOf = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            } else {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                bArrLIZJ = C1218180hhF.LIZJ(((Number) VSearchRequestOptForImgDefaultRate.LIZ.getValue()).intValue(), value3);
                C1190230gyA.LIZIZ = Integer.valueOf(bArrLIZJ.length / 1024);
                lValueOf = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2);
                j = 0;
                i = 0;
            }
            Task.call(new CallableC1190300gyH(i, bArrLIZJ.length, j, value3, lValueOf), Task.BACKGROUND_EXECUTOR);
            c1194840h5b.LJJJJLL(new TypedByteArray("image/jpeg", bArrLIZJ, "image"));
        }
        if (value != null) {
            multiQueryOriginalUrl = value.getMultiQueryOriginalUrl();
        } else {
            multiQueryOriginalUrl = null;
        }
        c1194840h5b.LJIJJ.setValue(c1194840h5b, kPropertyArr[17], multiQueryOriginalUrl);
        if (value != null && (strIsPicInflow = value.isPicInflow()) != null) {
            c1194840h5b.LJJI.setValue(c1194840h5b, kPropertyArr[21], strIsPicInflow);
        }
        C1190210gy8.LIZ(2, value, value3, value2);
        if (value != null && (federationInfo = value.getFederationInfo()) != null) {
            try {
                jSONObject = new JSONObject(federationInfo);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.mod.MixNetworkModuleV3", "genre", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            c1194840h5b.LJJJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().putOpt("federation_info", jSONObject)));
        }
        String str6 = SearchImageShrinkExperiment.LJI;
        C1183910gny c1183910gny2 = c1194840h5b.LJIILLIIL;
        KProperty<?>[] kPropertyArr2 = C1194840h5b.LJJIZ;
        c1183910gny2.setValue(c1194840h5b, kPropertyArr2[13], str6);
        c1194840h5b.LJIIZILJ.setValue(c1194840h5b, kPropertyArr2[14], SearchImageShrinkExperiment.LJII);
        VisualSearchResultViewModel visualSearchResultViewModel8 = this.l;
        if (visualSearchResultViewModel8 != null && (mutableLiveDataHl1 = visualSearchResultViewModel8.hl1(this.o)) != null && (value12 = mutableLiveDataHl1.getValue()) != null && (visualSearchResultViewModel = this.l) != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1(this.o)) != null && (num2 = (Integer) mutableLiveDataDl1.getValue()) != null) {
            if (num2.intValue() < value12.size()) {
                c1194840h5b.LJIJ.setValue(c1194840h5b, kPropertyArr2[15], value12.get(num2.intValue()).LJ());
            }
            if (value12.size() > num2.intValue()) {
                C1195710h70 c1195710h70LIZIZ2 = value12.get(num2.intValue()).LIZIZ();
                if (c1195710h70LIZIZ2 != null) {
                    c1194840h5b.LJJJJJL(C1195720h71.LIZLLL(c1195710h70LIZIZ2));
                }
                List<C1195020h5t> listLJFF = value12.get(num2.intValue()).LJFF();
                if (listLJFF != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listLJFF)) != null) {
                    c1194840h5b.LJJJJZI(GsonProtectorUtils.toJson(GsonUtil.getGson(), objFirstOrNull));
                }
                c1194840h5b.LJJJJL(num2);
            }
        }
        VisualSearchResultViewModel visualSearchResultViewModel9 = this.l;
        if (visualSearchResultViewModel9 != null && (str5 = visualSearchResultViewModel9.o) != null) {
            c1194840h5b.LJJJLZIJ(str5);
        }
        VisualSearchResultViewModel visualSearchResultViewModel10 = this.l;
        if (visualSearchResultViewModel10 != null && (liveDataCl1 = visualSearchResultViewModel10.cl1()) != null && (value11 = liveDataCl1.getValue()) != null) {
            iIntValue = value11.intValue();
        } else {
            iIntValue = 0;
        }
        VisualSearchViewModel visualSearchViewModel2 = this.k;
        if (visualSearchViewModel2 == null || (nextLiveDataZk1 = visualSearchViewModel2.Zk1()) == null || (value4 = nextLiveDataZk1.getValue()) == null) {
            value4 = VisualResultState.NORMAL;
        }
        if (Intrinsics.areEqual(this.o, "vision_general") && iIntValue == 0 && value4 == VisualResultState.NORMAL) {
            if (value != null) {
                searchIdForSync = value.getSearchIdForSync();
            } else {
                searchIdForSync = null;
            }
            c1194840h5b.LJJIFFI.setValue(c1194840h5b, kPropertyArr2[22], searchIdForSync);
        }
        VisualSearchResultViewModel visualSearchResultViewModel11 = this.l;
        if (visualSearchResultViewModel11 != null) {
            str = visualSearchResultViewModel11.g;
        } else {
            str = null;
        }
        c1194840h5b.LJJIIJ(str);
        VisualSearchViewModel visualSearchViewModel3 = this.k;
        if (visualSearchViewModel3 != null && (nextLiveDataAl13 = visualSearchViewModel3.al1()) != null && (value9 = nextLiveDataAl13.getValue()) != null && value9.isSuggestMode() == 1 && 1 != 0) {
            VisualSearchViewModel visualSearchViewModel4 = this.k;
            if (visualSearchViewModel4 != null && (nextLiveDataAl14 = visualSearchViewModel4.al1()) != null && (value10 = nextLiveDataAl14.getValue()) != null) {
                vSearchWordsExtra = value10.getVSearchWordsExtra();
            } else {
                vSearchWordsExtra = null;
            }
            c1194840h5b.LJJII.setValue(c1194840h5b, kPropertyArr2[23], vSearchWordsExtra);
            c1194840h5b.LJJIII.setValue(c1194840h5b, kPropertyArr2[24], ProfileManager.VERSION);
            c1194840h5b.LJIJI(c1194840h5b.LJJJ());
        }
        if (!Intrinsics.areEqual(this.o, "vision_question")) {
            c1194840h5b.LJJIIJ.setValue(c1194840h5b, kPropertyArr2[25], 1);
        }
        Lazy lazy = VisualSearchUpgrade.LIZ;
        VisualSearchViewModel visualSearchViewModel5 = this.k;
        if (visualSearchViewModel5 != null && (nextLiveDataAl12 = visualSearchViewModel5.al1()) != null && (value8 = nextLiveDataAl12.getValue()) != null) {
            enterFromSecond2 = value8.getEnterFromSecond();
        } else {
            enterFromSecond2 = null;
        }
        if (VisualSearchUpgrade.LIZ(enterFromSecond2)) {
            c1194840h5b.LJJIJIL.setValue(c1194840h5b, kPropertyArr2[32], 1);
            if (((Boolean) VisualSearchAINeedDoubleColumn.LIZ.getValue()).booleanValue() || ((c0zhlB0 = B0()) != null && (searchDataLJII2 = C897930Z4i.LJII(c0zhlB0)) != null && searchDataLJII2.getPosition() == 0)) {
                i3 = 1;
                c1194840h5b.LJJIJL.setValue(c1194840h5b, kPropertyArr2[33], 1);
            } else {
                i3 = 1;
            }
            if (((Boolean) VisualSearchAINeedAICard.LIZ.getValue()).booleanValue()) {
                c1194840h5b.LJJIJLIJ.setValue(c1194840h5b, kPropertyArr2[34], Integer.valueOf(i3));
            }
        }
        VisualSearchViewModel visualSearchViewModel6 = this.k;
        if (visualSearchViewModel6 != null && (nextLiveData = visualSearchViewModel6.s) != null) {
            value5 = nextLiveData.getValue();
        } else {
            value5 = null;
        }
        c1194840h5b.LJJIL.setValue(c1194840h5b, kPropertyArr2[35], value5);
        VisualSearchResultViewModel visualSearchResultViewModel12 = this.l;
        if (visualSearchResultViewModel12 != null) {
            visualSearchResultViewModel12.u = null;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        VisualSearchResultViewModel visualSearchResultViewModel13 = this.l;
        if (visualSearchResultViewModel13 != null) {
            String tabType2 = this.o;
            Intrinsics.checkNotNullParameter(tabType2, "tabType");
            visualSearchResultViewModel13.fl1(tabType2).LJIILL = Long.valueOf(jCurrentTimeMillis3);
        }
        C894450YwC.LIZJ(jCurrentTimeMillis3, this.o);
        boolean z = this.q instanceof C1194840h5b;
        C0ZJD<?> c0zjd = this.f3035m;
        if (c0zjd != null) {
            c0zjd.a = true;
        }
        this.q = c1194840h5b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("latestRequest: reset to : ");
        sb.append(c1194840h5b.LJJJIL());
        C0Y5L.LIZ("latestRequest", StringBuilderCache.release(sb));
        c1194840h5b.LJJIZ(0);
        VisualSearchResultViewModel visualSearchResultViewModel14 = this.l;
        if (visualSearchResultViewModel14 != null && (mutableLiveData = visualSearchResultViewModel14.d) != null && (value7 = mutableLiveData.getValue()) != null && value7.length() != 0) {
            c1194840h5b.LJJJJLL(null);
            c1194840h5b.LJJJJZ(value7);
        } else {
            c1194840h5b.LJJJLIIL(1);
        }
        long j2 = C220200mL.LIZ;
        if (j2 > 0) {
            List<SearchHistory> listLIZJ = NormalSearchHistoryManager.LJIIZILJ().LIZJ();
            Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
            SearchHistory searchHistory = (SearchHistory) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ);
            if (searchHistory != null && System.currentTimeMillis() - searchHistory.LJIIJ() <= j2) {
                c1194840h5b.LJIIIZ.setValue(c1194840h5b, kPropertyArr2[6], searchHistory.LIZLLL());
            }
        }
        VisualSearchResultViewModel visualSearchResultViewModel15 = this.l;
        if (visualSearchResultViewModel15 != null && (str4 = visualSearchResultViewModel15.j) != null) {
            c1194840h5b.LJJIJIIJI(str4);
        }
        if (SearchBcmChainSettings.LIZ()) {
            c1194840h5b.LJJJJJ(C1211500hWT.LIZIZ());
        }
        VisualSearchViewModel visualSearchViewModel7 = this.k;
        if (visualSearchViewModel7 != null && (c1195330h6O = visualSearchViewModel7.f12218m) != null && (c1195710h70LIZIZ = c1195330h6O.LIZIZ()) != null) {
            c1194840h5b.LJJJJJL(C1195720h71.LIZJ(C1195720h71.LJI(c1195710h70LIZIZ)));
            VisualSearchViewModel visualSearchViewModel8 = this.k;
            if (visualSearchViewModel8 != null) {
                visualSearchViewModel8.f12218m = null;
            }
        }
        if (C1190240gyB.LIZ(this.k)) {
            c1194840h5b.LJJIIZ.setValue(c1194840h5b, kPropertyArr2[27], 1);
        }
        VisualSearchViewModel visualSearchViewModel9 = this.k;
        if (visualSearchViewModel9 != null) {
            str2 = visualSearchViewModel9.o;
        } else {
            str2 = null;
        }
        c1194840h5b.LJJIIZI.setValue(c1194840h5b, kPropertyArr2[28], str2);
        VisualSearchViewModel visualSearchViewModel10 = this.k;
        if (visualSearchViewModel10 != null && (num = visualSearchViewModel10.n) != null) {
            c1194840h5b.LJJIJ.setValue(c1194840h5b, kPropertyArr2[29], Integer.valueOf(num.intValue()));
            VisualSearchViewModel visualSearchViewModel11 = this.k;
            if (visualSearchViewModel11 != null) {
                visualSearchViewModel11.n = null;
            }
        }
        VisualSearchViewModel visualSearchViewModel12 = this.k;
        if (visualSearchViewModel12 != null && (nextLiveDataAl1 = visualSearchViewModel12.al1()) != null && (value6 = nextLiveDataAl1.getValue()) != null) {
            enterFromSecond3 = value6.getEnterFromSecond();
        } else {
            enterFromSecond3 = null;
        }
        if (VisualSearchUpgrade.LIZ(enterFromSecond3)) {
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null && (searchDataLJII = C897930Z4i.LJII(c0zhlB02)) != null && (keyword = searchDataLJII.getKeyword()) != null && keyword.length() != 0) {
                c1194840h5b.LJJJLL(keyword);
            }
        } else {
            VisualSearchViewModel visualSearchViewModel13 = this.k;
            if (visualSearchViewModel13 != null) {
                str3 = visualSearchViewModel13.j;
            } else {
                str3 = null;
            }
            c1194840h5b.LJJJLL(str3);
        }
        if (c1194840h5b.LJJJJI() == null) {
            i2 = 25;
        } else {
            i2 = 24;
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        Long lValueOf2 = Long.valueOf(jCurrentTimeMillis3);
        c1182980gmT.getClass();
        C1182980gmT.LJIIJJI(i2, null, lValueOf2, 0L);
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(D0());
        C900850ZFo.LIZIZ(searchResultShowEventLJIIIZ, this.p, this.o);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLJFF = c1194840h5b.LJFF();
        String str7 = "";
        if (strLJFF == null) {
            strLJFF = "";
        }
        linkedHashMap.put("enter_from", strLJFF);
        String strLJJJJ = c1194840h5b.LJJJJ();
        if (strLJJJJ == null) {
            strLJJJJ = "";
        }
        linkedHashMap.put("enter_from_second", strLJJJJ);
        String strLJIILIIL = c1194840h5b.LJIILIIL();
        if (strLJIILIIL != null) {
            str7 = strLJIILIIL;
        }
        linkedHashMap.put("enter_method", str7);
        searchResultShowEventLJIIIZ.LJJIFFI(linkedHashMap);
        this.f = null;
        VisualSearchResultViewModel visualSearchResultViewModel16 = this.l;
        if (visualSearchResultViewModel16 != null) {
            visualSearchResultViewModel16.i = System.currentTimeMillis();
        }
        SearchResultShowEvent searchResultShowEventLJIIIZ2 = C1182980gmT.LJIIIZ(D0());
        searchResultShowEventLJIIIZ2.LJIJJ();
        if (c1194840h5b.LJJJJI() != null) {
            searchResultShowEventLJIIIZ2.LJIIL();
        }
        this.h = true;
        K0(new C1194970h5o(RequestType.REFRESH, c1194840h5b));
    }

    public final C0Z16 I0(C1194970h5o c1194970h5o, LoadState loadState, C1194880h5f c1194880h5f) {
        C0Z0P c0z0p;
        Map mutableMap = MapsKt__MapsKt.toMutableMap(c1194970h5o.LIZIZ.LJJIJLIJ());
        C1184720gpH<C1194880h5f> c1184720gpHJ0 = J0(c1194970h5o, c1194880h5f);
        RequestType requestType = c1194970h5o.LIZ;
        ResponseType responseType = ResponseType.COMMON;
        Intrinsics.checkNotNull(mutableMap, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        Map mapAsMutableMap = TypeIntrinsics.asMutableMap(mutableMap);
        C1172020gUn c1172020gUn = this.r;
        if (c1172020gUn != null) {
            c0z0p = new C0Z0P(c1172020gUn, mutableMap);
        } else {
            c0z0p = null;
        }
        return new C0Z16(requestType, loadState, responseType, mapAsMutableMap, c0z0p, false, c1184720gpHJ0, null, 128);
    }
}
