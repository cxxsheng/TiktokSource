package Y;

import X.C02A9;
import X.C1652010syy;
import X.C1874860ymP;
import X.C1875090ymm;
import X.C1875110ymo;
import X.C1875470ynO;
import X.C1916570zrg;
import X.C1916690zrs;
import X.C1916700zrt;
import X.C1916770zs0;
import X.C2182401AMp;
import X.InterfaceC1293610jeu;
import X.InterfaceC1293660jez;
import X.InterfaceC1875220ymz;
import X.InterfaceC1885990z4M;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.recommend.NetRecommend;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.bytedance.locallife.dito.common.request.ChunkData;
import com.bytedance.locallife.dito.common.request.DowngradeReason;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.model.response.BaseResponse;
import com.bytedance.locallife.poi.dito.container.api.DitoPoiApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.ss.android.ugc.aweme.shortvideo.widget.NoOpBitmapReleaser;
import io.reactivex.ObservableEmitter;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes32.dex */
public class AConsumerS285S0200000_37 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS285S0200000_37 aConsumerS285S0200000_37, Object obj) {
        ((C1652010syy) aConsumerS285S0200000_37.l0).LJII((Runnable) aConsumerS285S0200000_37.l1, true);
    }

    public static final void accept$0(AConsumerS285S0200000_37 aConsumerS285S0200000_37, Object obj) {
        C1652010syy c1652010syy = (C1652010syy) aConsumerS285S0200000_37.l0;
        Runnable runnable = (Runnable) aConsumerS285S0200000_37.l1;
        c1652010syy.q += 1000;
        c1652010syy.LJIIIIZZ(runnable);
    }

    public static final void accept$7(AConsumerS285S0200000_37 aConsumerS285S0200000_37, Object obj) {
        NoOpBitmapReleaser value;
        C2182401AMp c2182401AMp = (C2182401AMp) aConsumerS285S0200000_37.l0;
        InterfaceC1885990z4M interfaceC1885990z4M = (InterfaceC1885990z4M) aConsumerS285S0200000_37.l1;
        c2182401AMp.getClass();
        Bitmap bitmap = (Bitmap) ((Pair) obj).getSecond();
        if (bitmap != null && !bitmap.isRecycled()) {
            if (c2182401AMp.b) {
                value = SimpleBitmapReleaser.getInstance();
            } else {
                value = NoOpBitmapReleaser.a.getValue();
            }
            interfaceC1885990z4M.LIZ(CloseableReference.of(new CloseableStaticBitmap(bitmap, (ResourceReleaser<Bitmap>) value, ImmutableQualityInfo.FULL_QUALITY, 0)));
        }
    }

    public static final void accept$2(AConsumerS285S0200000_37 aConsumerS285S0200000_37, Object obj) {
        String string;
        HashMap<String, CKGenericTemplateRecommendList> data_map;
        Set<String> setKeySet;
        C1875110ymo this$0 = (C1875110ymo) aConsumerS285S0200000_37.l0;
        C1875090ymm this$1 = (C1875090ymm) aConsumerS285S0200000_37.l1;
        CKGenericTemplateRecommendData recommendData = (CKGenericTemplateRecommendData) obj;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch recommend template success, ");
        sb.append(this$0.LIZIZ);
        sb.append(": ");
        if (recommendData != null && (data_map = recommendData.getData_map()) != null && (setKeySet = data_map.keySet()) != null) {
            string = setKeySet.toString();
        } else {
            string = null;
        }
        sb.append((Object) string);
        C1874860ymP.LIZJ("recommend_scheduler ", StringBuilderCache.release(sb));
        InterfaceC1875220ymz interfaceC1875220ymz = this$0.LIZJ;
        Intrinsics.checkNotNullExpressionValue(recommendData, "recommendData");
        interfaceC1875220ymz.LIZ(recommendData);
        C1875470ynO.LIZ().scheduleDirect(new ARunnableS168S0200000_37(this$1, this$0, 5));
    }

    public static final void accept$3(AConsumerS285S0200000_37 aConsumerS285S0200000_37, Object obj) {
        int code;
        String logId;
        C1875110ymo this$0 = (C1875110ymo) aConsumerS285S0200000_37.l0;
        C1875090ymm this$1 = (C1875090ymm) aConsumerS285S0200000_37.l1;
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        String message = th.getMessage();
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            code = cronetIOException.getStatusCode();
            logId = cronetIOException.traceCode;
            Intrinsics.checkNotNullExpressionValue(logId, "it.traceCode");
        } else if (th instanceof NetRecommend.RecommendResultNullException) {
            NetRecommend.RecommendResultNullException recommendResultNullException = (NetRecommend.RecommendResultNullException) th;
            code = recommendResultNullException.getCode();
            message = recommendResultNullException.getMsg();
            logId = recommendResultNullException.getLogId();
        } else {
            code = -2;
            logId = "";
        }
        InterfaceC1875220ymz interfaceC1875220ymz = this$0.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch recommend template net error: ");
        sb.append((Object) message);
        sb.append(" | ");
        sb.append(code);
        sb.append(" | ");
        sb.append(logId);
        interfaceC1875220ymz.onError(code, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fetch recommend template net error: ");
        sb2.append((Object) message);
        sb2.append(" | ");
        sb2.append(code);
        sb2.append(" | ");
        sb2.append(logId);
        sb2.append("， ");
        sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
        C1874860ymP.LIZIZ("recommend_scheduler ", StringBuilderCache.release(sb2));
        C1875470ynO.LIZ().scheduleDirect(new ARunnableS168S0200000_37(this$1, this$0, 6));
    }

    public static final void accept$4(AConsumerS285S0200000_37 aConsumerS285S0200000_37, Object obj) {
        Object obj2;
        Object obj3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Map<String, String> map;
        C1916570zrg c1916570zrg = (C1916570zrg) obj;
        C1916690zrs c1916690zrs = (C1916690zrs) aConsumerS285S0200000_37.l0;
        ConcurrentHashMap<String, Object> concurrentHashMap = c1916690zrs.LIZJ.i().A;
        String str8 = "";
        if (c1916570zrg == null) {
            obj2 = "";
        } else {
            obj2 = c1916570zrg;
        }
        concurrentHashMap.put("goods_detail_request_response", obj2);
        c1916690zrs.LIZJ.i().A.put("goods_detail_error_stack_trace", "");
        ConcurrentHashMap<String, Object> concurrentHashMap2 = c1916690zrs.LIZJ.i().A;
        if (c1916570zrg == null) {
            obj3 = "";
        } else {
            obj3 = c1916570zrg;
        }
        concurrentHashMap2.put("response_info_for_error_view", obj3);
        String string = null;
        if (c1916570zrg != null) {
            str = c1916570zrg.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "0")) {
            C1916690zrs c1916690zrs2 = (C1916690zrs) aConsumerS285S0200000_37.l0;
            Pair[] pairArr = new Pair[6];
            C1916700zrt c1916700zrt = ((C1916770zs0) aConsumerS285S0200000_37.l1).LIZ;
            if (c1916700zrt != null) {
                str4 = c1916700zrt.LIZ;
            } else {
                str4 = null;
            }
            pairArr[0] = TuplesKt.to("api_path", str4);
            if (c1916570zrg != null) {
                str5 = c1916570zrg.LIZLLL;
            } else {
                str5 = null;
            }
            pairArr[1] = TuplesKt.to("api_log_id", str5);
            if (c1916570zrg != null) {
                str6 = c1916570zrg.LIZ;
            } else {
                str6 = null;
            }
            pairArr[2] = TuplesKt.to("status_code", str6);
            if (c1916570zrg != null) {
                str7 = c1916570zrg.LIZIZ;
            } else {
                str7 = null;
            }
            pairArr[3] = TuplesKt.to("status_msg", str7);
            C1916700zrt c1916700zrt2 = ((C1916770zs0) aConsumerS285S0200000_37.l1).LIZ;
            if (c1916700zrt2 != null) {
                map = c1916700zrt2.LIZIZ;
            } else {
                map = null;
            }
            pairArr[4] = TuplesKt.to("request_params", C02A9.LIZJ(map));
            pairArr[5] = TuplesKt.to("response_body", C02A9.LIZJ(c1916570zrg));
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            if (c1916570zrg != null) {
                string = c1916570zrg.toString();
            }
            c1916690zrs2.LIZIZ.LJFF("request_biz_error", string, mapMapOf);
        }
        ConcurrentHashMap<String, String> concurrentHashMap3 = ((C1916690zrs) aConsumerS285S0200000_37.l0).LIZJ.i().C;
        if (c1916570zrg == null || (str2 = c1916570zrg.LIZ) == null) {
            str2 = "";
        }
        concurrentHashMap3.put("network_status_code", str2);
        if (c1916570zrg != null && (str3 = c1916570zrg.LIZIZ) != null) {
            str8 = str3;
        }
        concurrentHashMap3.put("network_status_message", str8);
    }

    public static final void accept$5(AConsumerS285S0200000_37 aConsumerS285S0200000_37, Object obj) {
        String str;
        Throwable th = (Throwable) obj;
        ((C1916690zrs) aConsumerS285S0200000_37.l0).LJI.invoke(th);
        C1916690zrs c1916690zrs = (C1916690zrs) aConsumerS285S0200000_37.l0;
        c1916690zrs.LIZJ.i().A.put("goods_detail_request_response", "");
        ConcurrentHashMap<String, Object> concurrentHashMap = c1916690zrs.LIZJ.i().A;
        String stackTraceString = Log.getStackTraceString(th);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(throwable)");
        concurrentHashMap.put("goods_detail_error_stack_trace", stackTraceString);
        C1916690zrs c1916690zrs2 = (C1916690zrs) aConsumerS285S0200000_37.l0;
        Pair[] pairArr = new Pair[3];
        C1916700zrt c1916700zrt = ((C1916770zs0) aConsumerS285S0200000_37.l1).LIZ;
        Map<String, String> map = null;
        if (c1916700zrt != null) {
            str = c1916700zrt.LIZ;
        } else {
            str = null;
        }
        pairArr[0] = TuplesKt.to("api_path", str);
        C1916700zrt c1916700zrt2 = ((C1916770zs0) aConsumerS285S0200000_37.l1).LIZ;
        if (c1916700zrt2 != null) {
            map = c1916700zrt2.LIZIZ;
        }
        pairArr[1] = TuplesKt.to("request_params", C02A9.LIZJ(map));
        pairArr[2] = TuplesKt.to("response_body", C02A9.LIZJ(th));
        c1916690zrs2.LIZIZ.LJFF("request_common_error", Log.getStackTraceString(th), MapsKt__MapsKt.mapOf(pairArr));
    }

    public static final void accept$6(AConsumerS285S0200000_37 aConsumerS285S0200000_37, Object obj) {
        final SsResponse ssResponse = (SsResponse) obj;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        DitoViewModel ditoViewModel = ((DitoPoiApi) aConsumerS285S0200000_37.l0).LIZJ;
        if (ditoViewModel != null) {
            ConcurrentHashMap<String, String> concurrentHashMap = ditoViewModel.C;
            concurrentHashMap.put("network_status_code", String.valueOf(ssResponse.code()));
            String strMessage = ssResponse.message();
            if (strMessage == null) {
                strMessage = "";
            }
            concurrentHashMap.put("network_status_message", strMessage);
            List<Header> listHeaders = ssResponse.headers();
            Intrinsics.checkNotNullExpressionValue(listHeaders, "it.headers()");
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHeaders, 10)), 16));
            for (Header header : listHeaders) {
                Pair pair = TuplesKt.to(header.getName(), header.getValue());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            ditoViewModel.F.putAll(linkedHashMap);
        }
        InterfaceC1293660jez interfaceC1293660jez = (InterfaceC1293660jez) ssResponse.body();
        final ObservableEmitter observableEmitter = (ObservableEmitter) aConsumerS285S0200000_37.l1;
        final DitoPoiApi ditoPoiApi = (DitoPoiApi) aConsumerS285S0200000_37.l0;
        interfaceC1293660jez.LIZ(new InterfaceC1293610jeu() { // from class: X.0zVZ
            @Override // X.InterfaceC1293610jeu
            public final void onComplete() {
                DitoDataCenter ditoDataCenter;
                observableEmitter.onComplete();
                DitoViewModel ditoViewModel2 = ditoPoiApi.LIZJ;
                if (ditoViewModel2 != null && (ditoDataCenter = ditoViewModel2.g) != null) {
                    MutableLiveData mutableLiveDataLJJLJ = ditoDataCenter.LJJLJ(0, "http_request_info");
                    SsResponse<InterfaceC1293660jez> it = ssResponse;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    mutableLiveDataLJJLJ.postValue(C1917460zt7.LIZJ(it));
                }
            }

            @Override // X.InterfaceC1293610jeu
            public final void onFailed(Throwable th) {
                observableEmitter.onError(th);
            }

            @Override // X.InterfaceC1293610jeu
            public final void LIZIZ(ChunkData chunkData) {
                Object objCreateFailure;
                DitoPage ditoPage;
                Object obj2;
                DitoPageInfo pageInfo;
                Map<String, Object> data;
                BaseResponse.ServerTimeExtra serverTimeExtra;
                String str;
                DitoPageInfo pageInfo2;
                Map<String, Object> data2;
                Intrinsics.checkNotNullParameter(chunkData, "chunkData");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                try {
                    objCreateFailure = Integer.valueOf(chunkData.getInputStream().available());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.p.dit.con.api.DitoPoiApi$request$2$2$2", "onex", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = 0;
                }
                int iIntValue = ((Number) objCreateFailure).intValue();
                Object obj3 = null;
                DitoPoiApi.DitoResponse ditoResponse = (DitoPoiApi.DitoResponse) chunkData.covert(null, DitoPoiApi.DitoResponse.class);
                SsResponse<InterfaceC1293660jez> it = ssResponse;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (ditoResponse != null) {
                    ditoPage = ditoResponse.getDitoPage();
                } else {
                    ditoPage = null;
                }
                C1914690zoe c1914690zoeLIZ = C1917460zt7.LIZ(it, ditoPage);
                DitoPage ditoPage2 = c1914690zoeLIZ.LIZ;
                if (ditoPage2 != null && (pageInfo2 = ditoPage2.getPageInfo()) != null && (data2 = pageInfo2.getData()) != null) {
                    obj2 = data2.get("end_chunk_for_FMP");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof Boolean) {
                    obj3 = obj2;
                }
                boolean zAreEqual = Intrinsics.areEqual(obj3, Boolean.TRUE);
                Object obj4 = chunkData.getExtra().get("x-tt-logid");
                String str2 = "";
                if (obj4 == null) {
                    obj4 = "";
                }
                if (ditoResponse != null) {
                    DitoPoiApi.LJI.invoke(ditoResponse, Boolean.valueOf(zAreEqual), Integer.valueOf(iIntValue), Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2), obj4.toString());
                }
                DitoPage ditoPage3 = c1914690zoeLIZ.LIZ;
                if (ditoPage3 != null && (pageInfo = ditoPage3.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
                    if (ditoResponse != null && (serverTimeExtra = ditoResponse.extra) != null && (str = serverTimeExtra.logid) != null) {
                        str2 = str;
                    }
                    data.put("extraLogId", str2);
                }
                observableEmitter.onNext(c1914690zoeLIZ);
            }

            @Override // X.InterfaceC1293610jeu
            public final void LIZ(ChunkData chunkData, DowngradeReason downgradeReason) {
                DitoPageInfo pageInfo;
                Map<String, Object> data;
                String str;
                BaseResponse.ServerTimeExtra serverTimeExtra;
                Intrinsics.checkNotNullParameter(chunkData, "chunkData");
                Intrinsics.checkNotNullParameter(downgradeReason, "downgradeReason");
                DitoPage ditoPage = null;
                DitoPoiApi.DitoResponse ditoResponse = (DitoPoiApi.DitoResponse) chunkData.covert(null, DitoPoiApi.DitoResponse.class);
                SsResponse<InterfaceC1293660jez> it = ssResponse;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (ditoResponse != null) {
                    ditoPage = ditoResponse.getDitoPage();
                }
                C1914690zoe c1914690zoeLIZ = C1917460zt7.LIZ(it, ditoPage);
                DitoPage ditoPage2 = c1914690zoeLIZ.LIZ;
                if (ditoPage2 != null && (pageInfo = ditoPage2.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
                    if (ditoResponse == null || (serverTimeExtra = ditoResponse.extra) == null || (str = serverTimeExtra.logid) == null) {
                        str = "";
                    }
                    data.put("extraLogId", str);
                }
                observableEmitter.onNext(c1914690zoeLIZ);
            }
        });
    }

    public AConsumerS285S0200000_37(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
