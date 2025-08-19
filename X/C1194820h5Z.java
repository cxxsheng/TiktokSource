package X;

import Y.ACallableS0S3311000_26;
import Y.AObjectS164S0100000_26;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.helper.imagex.experiment.SearchImageShrinkExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.VSearchRequestOptForImg;
import com.ss.android.ugc.aweme.search.abtest.experiment.VSearchRequestOptForImgDefaultRate;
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
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0h5Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1194820h5Z extends C901390ZHq implements INetworkModule<C1194880h5f> {
    public C1194880h5f f;
    public boolean g;
    public boolean h;
    public int i;
    public C901420ZHt j;
    public VisualSearchViewModel k;
    public VisualSearchResultViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public C0ZJD<?> f3037m;
    public Integer q;
    public final C1196770h8i<C0ZJ6<C1194880h5f>> d = new C1196770h8i<>();
    public final C1196770h8i<C0ZJ2> e = new C1196770h8i<>();
    public final String n = "douyin_general_multi_modality_search";
    public final String o = "vision_general";
    public final int p = 101;
    public final AObjectS164S0100000_26 r = new AObjectS164S0100000_26(this, 193);

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule
    public final void cancelRequest() {
    }

    public int LJIJI() {
        return this.p;
    }

    public String LJIJJ() {
        return this.n;
    }

    public String LJIJJLI() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule
    public final C1196770h8i<C0ZJ6<C1194880h5f>> U6() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule
    public final C1196770h8i<C0ZJ2> q6() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule
    public final C1194880h5f wv() {
        return this.f;
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJFF() {
        this.c = false;
        this.g = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule
    public final C1183850gns<?> rK() {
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
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value5;
        NextLiveData<VisualSearchParams> nextLiveDataAl12;
        VisualSearchParams value6;
        String searchIdForSync;
        NextLiveData<VisualResultState> nextLiveDataZk1;
        LiveData<Integer> liveDataCl1;
        Integer value7;
        String str2;
        MutableLiveData<List<C1195150h66>> mutableLiveDataHl1;
        List<C1195150h66> value8;
        VisualSearchResultViewModel visualSearchResultViewModel;
        MutableLiveData mutableLiveDataDl1;
        Integer num;
        String federationInfo;
        JSONObject jSONObject;
        String strIsPicInflow;
        MutableLiveData<Bitmap> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        MutableLiveData<List<C1195150h66>> mutableLiveDataHl12;
        List<C1195150h66> value9;
        ScanHistory scanData2;
        List<ScanResultCrop> crops2;
        ScanResultCrop scanResultCrop2;
        ScanBox box;
        RectF rectF;
        NextLiveData<VisualSearchParams> nextLiveDataAl13;
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.l;
        String vSearchWordsExtra = null;
        if (visualSearchResultViewModel2 != null) {
            String tabType = LJIJJLI();
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            bool = visualSearchResultViewModel2.fl1(tabType).LJIILJJIL;
        } else {
            bool = null;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            VisualSearchResultViewModel visualSearchResultViewModel3 = this.l;
            if (visualSearchResultViewModel3 != null) {
                visualSearchResultViewModel3.rl1(LJIJJLI(), false);
            }
        } else if (bool == null) {
            VisualSearchResultViewModel visualSearchResultViewModel4 = this.l;
            if (visualSearchResultViewModel4 != null) {
                visualSearchResultViewModel4.rl1(LJIJJLI(), true);
            }
        } else if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
            throw new NoWhenBranchMatchedException();
        }
        VisualSearchViewModel visualSearchViewModel = this.k;
        if (visualSearchViewModel != null && (nextLiveDataAl13 = visualSearchViewModel.al1()) != null) {
            value = nextLiveDataAl13.getValue();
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
        c1194840h5b.LJJIIZ(LJIJJ());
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
        if (visualSearchResultViewModel5 == null || (mutableLiveDataHl12 = visualSearchResultViewModel5.hl1(LJIJJLI())) == null || (value9 = mutableLiveDataHl12.getValue()) == null || value9.isEmpty()) {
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
        if (visualSearchResultViewModel6 != null && (mutableLiveData2 = visualSearchResultViewModel6.d) != null) {
            value2 = mutableLiveData2.getValue();
        } else {
            value2 = null;
        }
        VisualSearchResultViewModel visualSearchResultViewModel7 = this.l;
        if (visualSearchResultViewModel7 != null && (mutableLiveData = visualSearchResultViewModel7.b) != null) {
            value3 = mutableLiveData.getValue();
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
                    j = 0;
                    i = 0;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.con.mix1.mix4", "genre", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            c1194840h5b.LJJJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().putOpt("federation_info", jSONObject)));
        }
        String str3 = SearchImageShrinkExperiment.LJI;
        C1183910gny c1183910gny2 = c1194840h5b.LJIILLIIL;
        KProperty<?>[] kPropertyArr2 = C1194840h5b.LJJIZ;
        c1183910gny2.setValue(c1194840h5b, kPropertyArr2[13], str3);
        c1194840h5b.LJIIZILJ.setValue(c1194840h5b, kPropertyArr2[14], SearchImageShrinkExperiment.LJII);
        VisualSearchResultViewModel visualSearchResultViewModel8 = this.l;
        if (visualSearchResultViewModel8 != null && (mutableLiveDataHl1 = visualSearchResultViewModel8.hl1(LJIJJLI())) != null && (value8 = mutableLiveDataHl1.getValue()) != null && (visualSearchResultViewModel = this.l) != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1(LJIJJLI())) != null && (num = (Integer) mutableLiveDataDl1.getValue()) != null && num.intValue() < value8.size()) {
            c1194840h5b.LJIJ.setValue(c1194840h5b, kPropertyArr2[15], value8.get(num.intValue()).LJ());
        }
        VisualSearchResultViewModel visualSearchResultViewModel9 = this.l;
        if (visualSearchResultViewModel9 != null && (str2 = visualSearchResultViewModel9.o) != null) {
            c1194840h5b.LJJJLZIJ(str2);
        }
        VisualSearchResultViewModel visualSearchResultViewModel10 = this.l;
        if (visualSearchResultViewModel10 != null && (liveDataCl1 = visualSearchResultViewModel10.cl1()) != null && (value7 = liveDataCl1.getValue()) != null) {
            iIntValue = value7.intValue();
        } else {
            iIntValue = 0;
        }
        VisualSearchViewModel visualSearchViewModel2 = this.k;
        if (visualSearchViewModel2 == null || (nextLiveDataZk1 = visualSearchViewModel2.Zk1()) == null || (value4 = nextLiveDataZk1.getValue()) == null) {
            value4 = VisualResultState.NORMAL;
        }
        if (Intrinsics.areEqual(LJIJJLI(), "vision_general") && iIntValue == 0 && value4 == VisualResultState.NORMAL) {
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
        if (visualSearchViewModel3 != null && (nextLiveDataAl1 = visualSearchViewModel3.al1()) != null && (value5 = nextLiveDataAl1.getValue()) != null && value5.isSuggestMode() == 1) {
            VisualSearchViewModel visualSearchViewModel4 = this.k;
            if (visualSearchViewModel4 != null && (nextLiveDataAl12 = visualSearchViewModel4.al1()) != null && (value6 = nextLiveDataAl12.getValue()) != null) {
                vSearchWordsExtra = value6.getVSearchWordsExtra();
            }
            c1194840h5b.LJJII.setValue(c1194840h5b, kPropertyArr2[23], vSearchWordsExtra);
            c1194840h5b.LJJIII.setValue(c1194840h5b, kPropertyArr2[24], ProfileManager.VERSION);
            c1194840h5b.LJIJI(c1194840h5b.LJJJ());
        }
        if (!Intrinsics.areEqual(LJIJJLI(), "vision_question")) {
            c1194840h5b.LJJIIJ.setValue(c1194840h5b, kPropertyArr2[25], 1);
        }
        return c1194840h5b;
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        this.k = C1194790h5W.LIZ(moduleContext.LIZJ);
        this.l = C837900WnB.LIZ(moduleContext.LIZJ);
        VisualSearchViewModel visualSearchViewModel = this.k;
        if (visualSearchViewModel != null && (liveData = (LiveData) visualSearchViewModel.g.getValue()) != null) {
            liveData.observeForever(this.r);
        }
    }

    public final void LJJ(C0ZJ6<C1194880h5f> c0zj6) {
        String asString;
        BusinessDataItem next;
        VisualSearchResultViewModel visualSearchResultViewModel;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        String asString2;
        CopyOnWriteArrayList<BusinessDataItem> businessData = c0zj6.LIZIZ.getBusinessData();
        if (businessData != null) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f1  */
    @Override // X.InterfaceC901430ZHu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void iP(X.C1183850gns<?> r8) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1194820h5Z.iP(X.0gns):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIL(boolean z) {
        String str;
        int iIntValue;
        T tLIZ;
        String str2;
        String scanType;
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
        if (visualSearchResultViewModel != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1(LJIJJLI())) != null && (num = (Integer) mutableLiveDataDl1.getValue()) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.l;
        if (visualSearchResultViewModel2 != null && (mutableLiveDataHl1 = visualSearchResultViewModel2.hl1(LJIJJLI())) != null && (value5 = mutableLiveDataHl1.getValue()) != null && iIntValue < value5.size() && (listLJFF = value5.get(iIntValue).LJFF()) != null && (c1195020h5t = (C1195020h5t) CollectionsKt___CollectionsKt.firstOrNull((List) listLJFF)) != null) {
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
        C896120Yyt c896120YytLIZ = C891230Yr0.LIZ(LJIILLIIL().LIZIZ);
        if (c896120YytLIZ != null) {
            String str5 = (String) objectRef.element;
            if (!Intrinsics.areEqual(strLIZIZ, "general")) {
                str4 = strLIZIZ;
            }
            c896120YytLIZ.al1(new C896140Yyv(str, str5, str2, str4), LJIILLIIL().LIZJ, LJIILLIIL().LIZIZ);
        }
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        VisualSearchViewModel visualSearchViewModel3 = this.k;
        if (visualSearchViewModel3 != null) {
            str3 = visualSearchViewModel3.j;
        }
        C1190960gzL.LIZLLL(str, str3);
        Task.callInBackground(new ACallableS0S3311000_26(this, iIntValue, str2, str, strLIZIZ, z, objectRef, objectRef2, 0));
    }

    @Override // X.InterfaceC901430ZHu
    public final void Rx(C1183850gns<?> request) {
        Integer numLJJJIL;
        C1194840h5b c1194840h5b;
        int i;
        String str;
        String str2;
        Integer num;
        C1195330h6O c1195330h6O;
        C1195710h70 c1195710h70LIZIZ;
        String str3;
        MutableLiveData<String> mutableLiveData;
        String value;
        C1194840h5b c1194840h5b2;
        Intrinsics.checkNotNullParameter(request, "request");
        VisualSearchResultViewModel visualSearchResultViewModel = this.l;
        if (visualSearchResultViewModel != null) {
            visualSearchResultViewModel.u = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        VisualSearchResultViewModel visualSearchResultViewModel2 = this.l;
        if (visualSearchResultViewModel2 != null) {
            String tabType = LJIJJLI();
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            visualSearchResultViewModel2.fl1(tabType).LJIILL = Long.valueOf(jCurrentTimeMillis);
        }
        C894450YwC.LIZJ(jCurrentTimeMillis, LJIJJLI());
        boolean z = LJIILLIIL().LJI instanceof C1194840h5b;
        C0ZJD<?> c0zjd = this.f3037m;
        if (c0zjd != null) {
            c0zjd.a = true;
        }
        LJIILLIIL().LJI = request;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("latestRequest: reset to : ");
        if ((request instanceof C1194840h5b) && (c1194840h5b2 = (C1194840h5b) request) != null) {
            numLJJJIL = c1194840h5b2.LJJJIL();
        } else {
            numLJJJIL = null;
        }
        sb.append(numLJJJIL);
        objArr[0] = StringBuilderCache.release(sb);
        C0Y5L.LIZ("latestRequest", objArr);
        request.LJJIZ(0);
        if ((request instanceof C1194840h5b) && (c1194840h5b = (C1194840h5b) request) != null) {
            VisualSearchResultViewModel visualSearchResultViewModel3 = this.l;
            if (visualSearchResultViewModel3 != null && (mutableLiveData = visualSearchResultViewModel3.d) != null && (value = mutableLiveData.getValue()) != null && value.length() != 0) {
                c1194840h5b.LJJJJLL(null);
                c1194840h5b.LJJJJZ(value);
            } else {
                c1194840h5b.LJJJLIIL(1);
            }
            if (c1194840h5b.LJJJJI() == null) {
                i = 25;
            } else {
                i = 24;
            }
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1183050gma c1183050gmaLJIJ = LJIJ();
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            c1182980gmT.getClass();
            SearchResultShowEvent searchResultShowEventLJIIJJI = C1182980gmT.LJIIJJI(i, c1183050gmaLJIJ, lValueOf, 0L);
            if (searchResultShowEventLJIIJJI != null) {
                C900850ZFo.LIZIZ(searchResultShowEventLJIIJJI, LJIJI(), LJIJJLI());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1194840h5b c1194840h5b3 = (C1194840h5b) request;
                String strLJFF = c1194840h5b3.LJFF();
                String str4 = "";
                if (strLJFF == null) {
                    strLJFF = "";
                }
                linkedHashMap.put("enter_from", strLJFF);
                String strLJJJJ = c1194840h5b3.LJJJJ();
                if (strLJJJJ == null) {
                    strLJJJJ = "";
                }
                linkedHashMap.put("enter_from_second", strLJJJJ);
                String strLJIILIIL = c1194840h5b3.LJIILIIL();
                if (strLJIILIIL != null) {
                    str4 = strLJIILIIL;
                }
                linkedHashMap.put("enter_method", str4);
                searchResultShowEventLJIIJJI.LJJIFFI(linkedHashMap);
            }
            long j = C220200mL.LIZ;
            if (j > 0) {
                List<SearchHistory> listLIZJ = NormalSearchHistoryManager.LJIIZILJ().LIZJ();
                Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
                SearchHistory searchHistory = (SearchHistory) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ);
                if (searchHistory != null && System.currentTimeMillis() - searchHistory.LJIIJ() <= j) {
                    c1194840h5b.LJIIIZ.setValue(c1194840h5b, C1194840h5b.LJJIZ[6], searchHistory.LIZLLL());
                }
            }
            VisualSearchResultViewModel visualSearchResultViewModel4 = this.l;
            if (visualSearchResultViewModel4 != null && (str3 = visualSearchResultViewModel4.j) != null) {
                c1194840h5b.LJJIJIIJI(str3);
            }
            if (SearchBcmChainSettings.LIZ()) {
                c1194840h5b.LJJJJJ(C1211500hWT.LIZIZ());
            }
            VisualSearchViewModel visualSearchViewModel = this.k;
            if (visualSearchViewModel != null && (c1195330h6O = visualSearchViewModel.f12218m) != null && (c1195710h70LIZIZ = c1195330h6O.LIZIZ()) != null) {
                ((C1194840h5b) request).LJJJJJL(C1195720h71.LIZJ(C1195720h71.LJI(c1195710h70LIZIZ)));
                VisualSearchViewModel visualSearchViewModel2 = this.k;
                if (visualSearchViewModel2 != null) {
                    visualSearchViewModel2.f12218m = null;
                }
            }
            if (C1190240gyB.LIZ(this.k)) {
                C1194840h5b c1194840h5b4 = (C1194840h5b) request;
                c1194840h5b4.LJJIIZ.setValue(c1194840h5b4, C1194840h5b.LJJIZ[27], 1);
            }
            C1194840h5b c1194840h5b5 = (C1194840h5b) request;
            VisualSearchViewModel visualSearchViewModel3 = this.k;
            if (visualSearchViewModel3 != null) {
                str = visualSearchViewModel3.o;
            } else {
                str = null;
            }
            C1183910gny c1183910gny = c1194840h5b5.LJJIIZI;
            KProperty<?>[] kPropertyArr = C1194840h5b.LJJIZ;
            c1183910gny.setValue(c1194840h5b5, kPropertyArr[28], str);
            VisualSearchViewModel visualSearchViewModel4 = this.k;
            if (visualSearchViewModel4 != null && (num = visualSearchViewModel4.n) != null) {
                c1194840h5b5.LJJIJ.setValue(c1194840h5b5, kPropertyArr[29], Integer.valueOf(num.intValue()));
                VisualSearchViewModel visualSearchViewModel5 = this.k;
                if (visualSearchViewModel5 != null) {
                    visualSearchViewModel5.n = null;
                }
            }
            VisualSearchViewModel visualSearchViewModel6 = this.k;
            if (visualSearchViewModel6 != null) {
                str2 = visualSearchViewModel6.j;
            } else {
                str2 = null;
            }
            c1194840h5b5.LJJJLL(str2);
        }
        this.f = null;
        VisualSearchResultViewModel visualSearchResultViewModel5 = this.l;
        if (visualSearchResultViewModel5 != null) {
            visualSearchResultViewModel5.i = System.currentTimeMillis();
        }
        C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(LJIJ());
        searchResultShowEventLJIIIZ.LJIJJ();
        if (((C1194840h5b) request).LJJJJI() != null) {
            searchResultShowEventLJIIIZ.LJIIL();
        }
        this.h = true;
        Rv(new C901420ZHt(INetworkModule.RequestType.REFRESH), request);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0145  */
    @Override // X.InterfaceC901430ZHu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Rv(X.C901420ZHt r13, X.C1183850gns<?> r14) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1194820h5Z.Rv(X.0ZHt, X.0gns):void");
    }
}
