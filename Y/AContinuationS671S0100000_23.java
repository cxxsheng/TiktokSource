package Y;

import X.AbstractC542220L8f;
import X.C0G0D;
import X.C1004220c89;
import X.C1006000cB1;
import X.C1006140cBF;
import X.C1006620cC1;
import X.C1006630cC2;
import X.C1008400cEt;
import X.C1023600cdP;
import X.C1023620cdR;
import X.C1023860cdp;
import X.C1023910cdu;
import X.C1024850cfQ;
import X.C1025020cfh;
import X.C1025110cfq;
import X.C192364107j;
import X.C19353610gt;
import X.C2003107mE;
import X.C2227308hI;
import X.C2254131D4m;
import X.C986103ma;
import X.InterfaceC1007240cD1;
import X.InterfaceC1008420cEv;
import X.InterfaceC20123613hn;
import X.InterfaceC2248271CsQ;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2DiamondImageManager;
import com.ss.android.ugc.aweme.familiar.dot.FTDHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter;
import com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse;
import com.ss.android.ugc.aweme.profile.api.BrandNameDetailApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class AContinuationS671S0100000_23 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task<PoiSameCityActiveResponse> task) {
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
            default:
                return null;
        }
    }

    public AContinuationS671S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0cEr] */
    public static final Object then$2(AContinuationS671S0100000_23 aContinuationS671S0100000_23, Task task) {
        Intrinsics.checkNotNull(task);
        C1008400cEt c1008400cEt = (C1008400cEt) aContinuationS671S0100000_23.l0;
        if (c1008400cEt != null) {
            final ?? r2 = new InterfaceC1008420cEv() { // from class: X.0cEr
                @Override // X.InterfaceC1008420cEv
                public final void LIZ() {
                    C1008350cEo.LIZIZ++;
                    C1008350cEo.LIZIZ(0L);
                }
            };
            System.currentTimeMillis();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c1008400cEt.LIZ));
            lightenImageRequestBuilderLoad.callerId("NearbyPicturePreloadTas");
            Bitmap.Config config = c1008400cEt.LIZIZ;
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            lightenImageRequestBuilderLoad.bitmapConfig(config);
            lightenImageRequestBuilderLoad.download(new AbstractC542220L8f() { // from class: X.0cEs
                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onFailed(Throwable th) {
                    r2.LIZ();
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCompleted(File file) {
                    String absolutePath;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCompleted: file = ");
                    if (file != null) {
                        absolutePath = file.getAbsolutePath();
                    } else {
                        absolutePath = null;
                    }
                    sb.append(absolutePath);
                    StringBuilderCache.release(sb);
                    r2.LIZ();
                }
            });
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$1(AContinuationS671S0100000_23 aContinuationS671S0100000_23, Task task) {
        Object objCreateFailure;
        NearbyC2DiamondImageManager nearbyC2DiamondImageManager = (NearbyC2DiamondImageManager) aContinuationS671S0100000_23.l0;
        try {
            C2003107mE c2003107mE = nearbyC2DiamondImageManager.LIZIZ;
            if (c2003107mE != null) {
                NearbyC2DiamondImageManager.LIZJ(c2003107mE.LIZJ(), new ALambdaS907S0100000_23(nearbyC2DiamondImageManager, 275));
                NearbyC2DiamondImageManager.LIZJ(c2003107mE.LIZIZ(), new ALambdaS907S0100000_23(nearbyC2DiamondImageManager, 276));
                NearbyC2DiamondImageManager.LIZJ(c2003107mE.LIZ(), new ALambdaS907S0100000_23(nearbyC2DiamondImageManager, 277));
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.pre1.NearbyC2DiamondImageManager$preloadDiamondIconsAsync$1", "then-CmtIpJM", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object then$3(AContinuationS671S0100000_23 aContinuationS671S0100000_23, Task task) {
        Integer status;
        if (task != null && !task.isCancelled() && !task.isFaulted() && task.getResult() != null) {
            Object result = task.getResult();
            Intrinsics.checkNotNull(result);
            List<BrandNameDetailApi.BrandNameConfig> brandNameList = ((BrandNameDetailApi.BrandNameDetailResponse) result).getBrandNameList();
            if (brandNameList == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            int size = brandNameList.size();
            for (int i = 0; i < size; i++) {
                BrandNameDetailApi.BrandNameConfig brandNameConfig = brandNameList.get(i);
                if (brandNameConfig != null && brandNameConfig.getStatus() != null && (status = brandNameConfig.getStatus()) != null && status.intValue() == 1 && !TextUtils.isEmpty(brandNameConfig.getBrandName())) {
                    sb.append(brandNameConfig.getBrandName());
                    if (i != brandNameList.size() - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
            ((C192364107j) aContinuationS671S0100000_23.l0).LIZJ().setRightText(sb.toString());
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    public static final Object then$4(AContinuationS671S0100000_23 aContinuationS671S0100000_23, Task task) {
        int size;
        C1006000cB1 c1006000cB1 = (C1006000cB1) aContinuationS671S0100000_23.l0;
        c1006000cB1.getClass();
        if (task.isCompleted() && c1006000cB1.isViewValid()) {
            ?? r5 = (FeedItemList) task.getResult();
            if (r5 != 0 && r5.isCurrentCity(C1006140cBF.LIZJ()) && !CollectionUtils.isEmpty(r5.getItems())) {
                C1004220c89 c1004220c89 = c1006000cB1.r;
                if (2 == c1006000cB1.f.getItemCount()) {
                    C1006630cC2 c1006630cC2 = C1006620cC1.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("begin use cache time = ");
                    sb.append(jCurrentTimeMillis);
                    StringBuilderCache.release(sb);
                    C1006630cC2 c1006630cC22 = C1006620cC1.LIZ;
                    if (c1006630cC22 != null) {
                        c1006630cC22.LJFF = jCurrentTimeMillis;
                        c1006630cC22.LJII = true;
                    }
                    C1006620cC1.LIZIZ = true;
                    InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ(c1006000cB1.o);
                    if (r5.getItems() != null) {
                        size = r5.getItems().size();
                    } else {
                        size = 0;
                    }
                    interfaceC20123613hnLIZJ.LJIIIZ(size);
                    c1006000cB1.f.setData(r5.getItems());
                    if (c1006000cB1.f.LLLZIL() != null) {
                        Iterator<InterfaceC1007240cD1<List<? extends Aweme>>> it = c1006000cB1.f.LLLZIL().iterator();
                        while (it.hasNext()) {
                            it.next().LIZ();
                        }
                    }
                    if (c1004220c89 != null && c1004220c89.getModel() != 0) {
                        c1004220c89.getModel().mData = r5;
                    }
                    c1006000cB1.v = true;
                    c1006000cB1.V = true;
                    c1006000cB1.f.showLoadMoreLoading();
                    c1006000cB1.LLILLIZIL(true);
                    c1006000cB1.d.reset();
                    c1006000cB1.d.setVisibility(8);
                }
            } else {
                c1006000cB1.W = false;
                if (c1006000cB1.K) {
                    c1006000cB1.d.setVisibility(0);
                    c1006000cB1.d.showError();
                    return null;
                }
                return null;
            }
        }
        c1006000cB1.W = false;
        return null;
    }

    public static final Object then$5(AContinuationS671S0100000_23 aContinuationS671S0100000_23, Task task) {
        boolean z;
        Pair pair;
        C1025020cfh c1025020cfh;
        QArchLiveData<C1024850cfQ> qArchLiveData;
        C1024850cfQ value;
        String str;
        Boolean boolValueOf;
        boolean z2;
        int i;
        QArchLiveData<C1024850cfQ> qArchLiveData2;
        C1024850cfQ c1024850cfQLIZJ;
        Fragment fragment;
        boolean z3 = C1023600cdP.LIZ;
        C986103ma.LIZ("FamiliarFeedPreRequestManager", "读完缓存");
        FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
        FeedDrawStatistics.LJIIJ();
        Collection collection = (Collection) task.getResult();
        if (collection != null && !collection.isEmpty()) {
            C1023600cdP.LIZJ.setValue(new Pair<>(task.getResult(), (FamiliarFeedStashType) aContinuationS671S0100000_23.l0));
            C1023600cdP.LIZ((FamiliarFeedStashType) aContinuationS671S0100000_23.l0, true);
        } else {
            FamiliarFeedStashType familiarFeedStashType = (FamiliarFeedStashType) aContinuationS671S0100000_23.l0;
            FeedDrawStatistics.LJIIJJI();
            FullFeedFamiliarFetchPresenter fullFeedFamiliarFetchPresenter = C1023600cdP.LIZLLL;
            String strLIZ = C1023910cdu.LIZ(7);
            fullFeedFamiliarFetchPresenter.getClass();
            if (!TextUtils.isEmpty(strLIZ)) {
                fullFeedFamiliarFetchPresenter.b = strLIZ;
            }
            if (familiarFeedStashType == FamiliarFeedStashType.PRELOAD) {
                z = true;
            } else {
                z = false;
            }
            LegouBizServiceDefault.LJJIJLIJ().LJIJI();
            String strLJJIL = null;
            if (StringExtKt.isNotNullOrEmpty(null)) {
                pair = new Pair(null, null);
            } else {
                pair = null;
            }
            Object objLIZIZ = C1025110cfq.LIZIZ();
            if ((objLIZIZ instanceof FeedFamiliarFragment) && (fragment = (Fragment) objLIZIZ) != null && fragment.getActivity() != null && C0G0D.LIZLLL(Boolean.valueOf(fragment.isAdded()))) {
                c1025020cfh = (C1025020cfh) ViewModelProviders.of(fragment).get(C1025020cfh.class);
            } else {
                c1025020cfh = null;
            }
            InterfaceC2248271CsQ interfaceC2248271CsQLJFF = C1025110cfq.LJFF();
            if (((interfaceC2248271CsQLJFF != null && (c1024850cfQLIZJ = ((FTDHelper) interfaceC2248271CsQLJFF).LIZJ()) != null && (str = c1024850cfQLIZJ.LIZ) != null && str.length() != 0) || (c1025020cfh != null && (qArchLiveData = c1025020cfh.f) != null && (value = qArchLiveData.getValue()) != null && (str = value.LIZ) != null)) && str.length() != 0) {
                FamiliarFeedModelUtils.INSTANCE.getClass();
                FamiliarFeedModelUtils.LIZJ(true);
                if (c1025020cfh != null && (qArchLiveData2 = c1025020cfh.f) != null) {
                    qArchLiveData2.setValue(null);
                }
                if (pair == null) {
                    pair = TuplesKt.to(str, Boolean.FALSE);
                }
            } else {
                FamiliarFeedModelUtils.INSTANCE.getClass();
                String strLIZJ = FamiliarFeedModelUtils.LIZJ(true);
                if (strLIZJ != null) {
                    if (strLIZJ.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolValueOf = Boolean.valueOf(z2);
                } else {
                    boolValueOf = null;
                }
                Pair pair2 = TuplesKt.to(strLIZJ, boolValueOf);
                if (pair == null) {
                    pair = pair2;
                }
            }
            if (C1023620cdR.LIZ(familiarFeedStashType, C0G0D.LIZLLL((Boolean) pair.getSecond()))) {
                i = 100;
            } else {
                i = 0;
            }
            if (z) {
                FamiliarFeedPreloadManager familiarFeedPreloadManager = FamiliarFeedPreloadManager.f;
                if (familiarFeedPreloadManager.LJJI(true)) {
                    strLJJIL = familiarFeedPreloadManager.LJJIL();
                }
            }
            fullFeedFamiliarFetchPresenter.getClass();
            boolean zLJJJLL = FullFeedFamiliarFetchPresenter.LJJJLL();
            String str2 = (String) pair.getFirst();
            C2254131D4m.LIZ.getClass();
            fullFeedFamiliarFetchPresenter.sendRequest(1, new C1023860cdp(i, 0L, 0, null, str2, null, 0, null, 0, strLJJIL, Boolean.valueOf(zLJJJLL), C2254131D4m.LIZIZ(), false, null, null, 1034206));
            C1023600cdP.LIZJ.setValue(new Pair<>(new ArrayList(), (FamiliarFeedStashType) aContinuationS671S0100000_23.l0));
            C1023600cdP.LIZ((FamiliarFeedStashType) aContinuationS671S0100000_23.l0, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x02ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$0(Y.AContinuationS671S0100000_23 r14, bolts.Task r15) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS671S0100000_23.then$0(Y.AContinuationS671S0100000_23, bolts.Task):java.lang.Object");
    }
}
