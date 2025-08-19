package X;

import X.C0NFR;
import X.C5643021u;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.api.mall.model.SingleCardData;
import com.bytedance.android.shopping.api.mall.opt.ECMallPopupRenderOptConfig;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment$firstScreenFetch$9$onResult$1;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment$firstScreenFetch$9$onResult$postFirstScreenDataRunnable$1;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS19S0000100_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0MnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583280MnT implements ECHybridNetworkTask.Callback {
    public String LIZ;
    public volatile boolean LIZIZ;
    public boolean LIZJ;
    public final /* synthetic */ boolean LIZLLL;
    public final /* synthetic */ ECMallFragment LJ;
    public final /* synthetic */ boolean LJFF;
    public final /* synthetic */ C583970Moa LJI;
    public final /* synthetic */ boolean LJII;
    public final /* synthetic */ Function1<Boolean, Unit> LJIIIIZZ;
    public final /* synthetic */ int LJIIIZ;

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        if (!this.LJ.isAdded()) {
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(apiKey, "homepage");
        if (zAreEqual && requestVO.LJFF) {
            if (this.LJFF) {
                this.LJI.LJFF(apiKey, requestVO);
                return;
            }
            return;
        }
        if (this.LJII) {
            if (zAreEqual) {
                if (this.LIZJ) {
                    return;
                }
                Lazy lazy = ECMallLogUtil.LIZ;
                C0NFR c0nfr = C0NFR.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle homepage response, duration = ");
                sb.append(System.currentTimeMillis() - this.LJ.W4);
                ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb));
            }
        } else if (zAreEqual) {
            Lazy lazy2 = ECMallLogUtil.LIZ;
            C0NFR c0nfr2 = C0NFR.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handle homepage response, duration = ");
            sb2.append(System.currentTimeMillis() - this.LJ.W4);
            ECMallLogUtil.LIZLLL(c0nfr2, StringBuilderCache.release(sb2));
        }
        this.LJ.EV(apiKey, result, requestVO, this.LJIIIIZZ, "");
        if (zAreEqual) {
            this.LIZJ = true;
        }
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) throws JSONException {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(t2, "t");
        if (!this.LJ.isAdded()) {
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch api on first screen failed, apiKey = ");
        sb.append(apiKey);
        sb.append(", isChunked = ");
        if (eCHybridNetworkVO != null) {
            boolValueOf = Boolean.valueOf(eCHybridNetworkVO.LJFF);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", error = ");
        sb.append(t2.getMessage());
        ECMallLogUtil.LIZIZ(c588560Mvz, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(apiKey, "homepage") && eCHybridNetworkVO != null && eCHybridNetworkVO.LJFF) {
            if (this.LJFF) {
                this.LJI.LJ(apiKey, t2, eCHybridNetworkVO);
                return;
            }
            return;
        }
        this.LJ.BV(apiKey, t2, this.LJIIIIZZ);
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZIZ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
        DataEngineWrapper dataEngineWrapper;
        String extra;
        SingleCardData popup;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        C582800Mmh.LIZIZ(apiKey, result, requestVO);
        if (!this.LJ.isAdded()) {
            return;
        }
        boolean z2 = false;
        if (Intrinsics.areEqual(apiKey, "popup_get")) {
            ECMallFragment eCMallFragment = this.LJ;
            eCMallFragment.getClass();
            try {
                HomePageDTO homePageDTO = (HomePageDTO) new Gson().fromJson(result, HomePageDTO.class);
                Gson gson = new Gson();
                HomePageBffDTO bff = homePageDTO.getBff();
                if (bff != null && (popup = bff.getPopup()) != null) {
                    extra = popup.getExtra();
                } else {
                    extra = null;
                }
                Map map = (Map) gson.fromJson(extra, (Type) Map.class);
                if (map != null && map.containsKey("dialog_data_is_valid") && Intrinsics.areEqual(map.get("dialog_data_is_valid"), Boolean.TRUE) && map.containsKey("popup_dialog_optimize_ab") && Intrinsics.areEqual(map.get("popup_dialog_optimize_ab"), ProfileManager.VERSION)) {
                    z2 = true;
                    DataEngineWrapper dataEngineWrapper2 = eCMallFragment.b1;
                    if (dataEngineWrapper2 != null) {
                        dataEngineWrapper2.LIZJ = C583450Mnk.LIZ(dataEngineWrapper2.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -8388609, -1, 1073741823);
                    }
                    eCMallFragment.d.LJ(homePageDTO);
                    DataEngineWrapper dataEngineWrapper3 = eCMallFragment.b1;
                    if (dataEngineWrapper3 != null) {
                        dataEngineWrapper3.LJJI(System.currentTimeMillis());
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.ecm", "hpopgapibemai", "java/lang/Exception", ProfileManager.VERSION);
                if (z2 && (dataEngineWrapper = eCMallFragment.b1) != null) {
                    dataEngineWrapper.LJJI(System.currentTimeMillis());
                    return;
                }
                return;
            }
        }
        if (Intrinsics.areEqual(apiKey, "marketing_resource_get") && this.LIZIZ) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C589400MxL c589400MxL = C589400MxL.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PopupRenderOpt, handle in onPreMainApiSuccess, timestamp = ");
            sb.append(System.currentTimeMillis());
            ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
            this.LIZIZ = false;
            this.LJ.d.LJIIIZ(result);
        }
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [com.bytedance.android.shopping.mall.homepage.ECMallFragment$firstScreenFetch$9$onResult$setFirstScreenDataRunnable$1] */
    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZLLL(final ECHybridNetworkVO requestVO, final String apiKey, final String result, boolean z) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        if (Intrinsics.areEqual(apiKey, "homepage")) {
            if (requestVO.LJFF) {
                if (this.LJFF) {
                    this.LJI.LIZLLL(requestVO, apiKey, result);
                    return;
                }
                return;
            }
            ECMallFragment eCMallFragment = this.LJ;
            eCMallFragment.H2 = true;
            DataEngineWrapper dataEngineWrapper = eCMallFragment.b1;
            if (dataEngineWrapper != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (dataEngineWrapper.LIZJ.LJIIZILJ() == null) {
                    dataEngineWrapper.LIZJ = C583450Mnk.LIZ(dataEngineWrapper.LIZJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(jCurrentTimeMillis), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1048577, -1, -1, 1073741823);
                }
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive homepage response, duration = ");
            sb.append(System.currentTimeMillis() - this.LJ.W4);
            ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
            if (this.LJII) {
                final ECMallFragment eCMallFragment2 = this.LJ;
                final Function1<Boolean, Unit> function1 = this.LJIIIIZZ;
                ECMallFragment$firstScreenFetch$9$onResult$postFirstScreenDataRunnable$1 eCMallFragment$firstScreenFetch$9$onResult$postFirstScreenDataRunnable$1 = new ECMallFragment$firstScreenFetch$9$onResult$postFirstScreenDataRunnable$1(eCMallFragment2, new Runnable() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$firstScreenFetch$9$onResult$setFirstScreenDataRunnable$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (eCMallFragment2.isAdded() && !this.LIZJ) {
                            Lazy lazy2 = ECMallLogUtil.LIZ;
                            C0NFR c0nfr = C0NFR.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handle first screen data, duration = ");
                            sb2.append(System.currentTimeMillis() - eCMallFragment2.W4);
                            ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb2));
                            eCMallFragment2.EV(apiKey, result, requestVO, function1, "");
                            this.LIZJ = true;
                            DataEngineWrapper dataEngineWrapper2 = eCMallFragment2.b1;
                            if (dataEngineWrapper2 != null) {
                                dataEngineWrapper2.LJIIZILJ(new ALambdaS19S0000100_14(jCurrentTimeMillis2, 4));
                                return;
                            }
                            return;
                        }
                        Lazy lazy3 = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LIZLLL(C0NFR.LIZIZ, "fragment is not added or first screen data has been handled");
                    }
                }, this);
                if (this.LJIIIZ == 2 && Intrinsics.areEqual(eCMallFragment2.M, Boolean.FALSE)) {
                    this.LJ.N = eCMallFragment$firstScreenFetch$9$onResult$postFirstScreenDataRunnable$1;
                    ECMallLogUtil.LIZLLL(C0NFR.LIZIZ, "post first screen data holding, waiting for render with cached data");
                } else {
                    if (this.LJIIIZ == 2) {
                        this.LJ.P = true;
                    }
                    eCMallFragment$firstScreenFetch$9$onResult$postFirstScreenDataRunnable$1.run();
                    ECMallLogUtil.LIZLLL(C0NFR.LIZIZ, "post first screen data at front of queue");
                }
            }
            final ECMallFragment eCMallFragment3 = this.LJ;
            Runnable runnable = new Runnable() { // from class: com.bytedance.android.shopping.mall.homepage.ECMallFragment$firstScreenFetch$9$onResult$prepareDataRunnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DataEngineWrapper dataEngineWrapper2 = eCMallFragment3.b1;
                    if (dataEngineWrapper2 != null && !dataEngineWrapper2.LJIILLIIL && !eCMallFragment3.m4) {
                        dataEngineWrapper2.LJJJIL();
                        dataEngineWrapper2.LJIILLIIL = true;
                        if (((Boolean) eCMallFragment3.G.getValue()).booleanValue()) {
                            C5643021u.LIZIZ(new ALambdaS190S1100000_14(dataEngineWrapper2, result, 17));
                        }
                        if (((Boolean) eCMallFragment3.I.getValue()).booleanValue()) {
                            C5643021u.LIZIZ(new ALambdaS143S1200000_14(dataEngineWrapper2, result, eCMallFragment3, 15));
                        }
                    }
                }
            };
            if (((Boolean) eCMallFragment3.F.getValue()).booleanValue()) {
                Intrinsics.checkNotNull(Schedulers.io().createWorker().LIZIZ(runnable));
            } else {
                runnable.run();
            }
        }
        if (Intrinsics.areEqual(apiKey, "marketing_resource_get")) {
            this.LJ.c.LJIILJJIL = System.currentTimeMillis();
            this.LIZ = result;
            Lazy lazy2 = ECMallLogUtil.LIZ;
            C589400MxL c589400MxL = C589400MxL.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PopupRenderOpt, receive marketing_resource_get result, timestamp = ");
            sb2.append(System.currentTimeMillis());
            ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb2));
            C583670Mo6 c583670Mo6 = ECMallPopupRenderOptConfig.Companion;
            String strLJIIJ = this.LJ.c.LJIIJ();
            c583670Mo6.getClass();
            int iLIZIZ = C583670Mo6.LIZIZ(strLJIIJ);
            if (iLIZIZ > 0 && this.LIZLLL) {
                ECMallFragment eCMallFragment4 = this.LJ;
                eCMallFragment4.f7162O = new ECMallFragment$firstScreenFetch$9$onResult$1(eCMallFragment4, this, result);
                IECNativeHomeHost iECNativeHomeHost = this.LJ.V0;
                if (iECNativeHomeHost != null) {
                    boolValueOf = Boolean.valueOf(iECNativeHomeHost.w2());
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (iLIZIZ == 1 || !Intrinsics.areEqual(this.LJ.M, Boolean.FALSE))) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PopupRenderOpt, invoke in onResult, timestamp = ");
                    sb3.append(System.currentTimeMillis());
                    ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb3));
                    ECMallFragment$firstScreenFetch$9$onResult$1 eCMallFragment$firstScreenFetch$9$onResult$1 = this.LJ.f7162O;
                    if (eCMallFragment$firstScreenFetch$9$onResult$1 != null) {
                        eCMallFragment$firstScreenFetch$9$onResult$1.run();
                        return;
                    }
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("PopupRenderOpt, can't invoke in onResult immediately, timestamp = ");
                sb4.append(System.currentTimeMillis());
                sb4.append(", pageName = ");
                sb4.append(this.LJ.c.LJIIJ());
                sb4.append(", strategy = ");
                sb4.append(iLIZIZ);
                sb4.append(", isMallVisible = ");
                sb4.append(boolValueOf);
                sb4.append(", renderWithCachedDataFinished = ");
                sb4.append(this.LJ.M);
                ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb4));
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("PopupRenderOpt, won't invoke in onResult, timestamp = ");
            sb5.append(System.currentTimeMillis());
            sb5.append(", pageName = ");
            sb5.append(this.LJ.c.LJIIJ());
            sb5.append(", strategy = ");
            sb5.append(iLIZIZ);
            sb5.append(", needHandleMarketingResource = ");
            sb5.append(this.LIZLLL);
            ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb5));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C583280MnT(boolean z, ECMallFragment eCMallFragment, boolean z2, C583970Moa c583970Moa, boolean z3, Function1<? super Boolean, Unit> function1, int i) {
        this.LIZLLL = z;
        this.LJ = eCMallFragment;
        this.LJFF = z2;
        this.LJI = c583970Moa;
        this.LJII = z3;
        this.LJIIIIZZ = function1;
        this.LJIIIZ = i;
        this.LIZIZ = z;
    }
}
