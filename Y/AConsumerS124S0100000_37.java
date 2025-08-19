package Y;

import X.C0UPR;
import X.C1015280cPz;
import X.C1276160jCl;
import X.C1875330ynA;
import X.C1875690ynk;
import X.C1878450ysC;
import X.C1903130zW0;
import X.C1906960zcB;
import X.C1908290zeK;
import X.C1908990zfS;
import X.C1909030zfW;
import X.C1909230zfq;
import X.C1911500zjV;
import X.C1915670zqE;
import X.C1915710zqI;
import X.C1915720zqJ;
import X.C1915740zqL;
import X.C1916390zrO;
import X.C1916460zrV;
import X.C786010Ulg;
import X.InterfaceC207658167p;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.bytedance.locallife.model.poi.resp.PoiUgcBottomBarResponse;
import com.bytedance.locallife.model.poi.resp.PoiUgcBottomBarStruct;
import com.bytedance.locallife.poi.newdetail.widget.PoiInDoorBottomBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.lynx.fresco.FrescoImagePrefetchHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class AConsumerS124S0100000_37 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$1(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$10(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$11(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$12(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$13(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$14(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$15(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$16(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$17(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$18(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$19(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$20(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$23(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$24(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$25(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$29(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$3(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$30(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        Intrinsics.checkExpressionValueIsNotNull(((Function1) aConsumerS124S0100000_37.l0).invoke(obj), "invoke(...)");
    }

    public static final /* synthetic */ void accept$31(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$32(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$33(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$34(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$35(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$36(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$37(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$38(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$39(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$4(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$40(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$41(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$42(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$43(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$44(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$45(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$46(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$47(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$48(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$49(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$5(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$50(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$51(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$52(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$53(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$54(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$6(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$7(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$8(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$9(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        ((Function1) aConsumerS124S0100000_37.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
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
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
            case 20:
                accept$20(this, obj);
                break;
            case 21:
                accept$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                accept$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                accept$23(this, obj);
                break;
            case 24:
                accept$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                accept$25(this, obj);
                break;
            case 26:
                accept$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                accept$27(this, obj);
                break;
            case 28:
                accept$28(this, obj);
                break;
            case 29:
                accept$29(this, obj);
                break;
            case 30:
                accept$30(this, obj);
                break;
            case 31:
                accept$31(this, obj);
                break;
            case 32:
                accept$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                accept$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                accept$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                accept$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                accept$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                accept$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                accept$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                accept$39(this, obj);
                break;
            case 40:
                accept$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                accept$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                accept$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                accept$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                accept$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                accept$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                accept$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                accept$47(this, obj);
                break;
            case 48:
                accept$48(this, obj);
                break;
            case 49:
                accept$49(this, obj);
                break;
            case 50:
                accept$50(this, obj);
                break;
            case 51:
                accept$51(this, obj);
                break;
            case 52:
                accept$52(this, obj);
                break;
            case 53:
                accept$53(this, obj);
                break;
            case 54:
                accept$54(this, obj);
                break;
            case 55:
                accept$55(this, obj);
                break;
        }
    }

    public AConsumerS124S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$21(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        C1875330ynA this$0 = (C1875330ynA) aConsumerS124S0100000_37.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BehaviorSubject<String> behaviorSubject = this$0.LIZJ;
        if (behaviorSubject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configFinish");
            behaviorSubject = null;
        }
        behaviorSubject.onNext(obj);
    }

    public static final void accept$22(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        C1875330ynA this$0 = (C1875330ynA) aConsumerS124S0100000_37.l0;
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0) {
            BehaviorSubject<String> behaviorSubject = this$0.LIZJ;
            if (behaviorSubject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configFinish");
                behaviorSubject = null;
            }
            behaviorSubject.onError(th);
        }
    }

    public static final void accept$26(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("retryToScrollToTarget.invoke(), times = ");
        sb.append(obj);
        c1916390zrO.i("Dito", StringBuilderCache.release(sb));
        ((Function0) aConsumerS124S0100000_37.l0).invoke();
    }

    public static final void accept$55(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        C1875690ynk this$0 = (C1875690ynk) aConsumerS124S0100000_37.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZIZ.onNext(new LinkedHashMap());
    }

    public AConsumerS124S0100000_37(Function1 function, int i) {
        this.$t = i;
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
            case 19:
            case 20:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case 24:
            case MotionEventCompat.AXIS_TILT /* 25 */:
            case 29:
            case 31:
            case 32:
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
            case 40:
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
                Intrinsics.checkNotNullParameter(function, "function");
                this.l0 = function;
                break;
            case 21:
            case MotionEventCompat.AXIS_GAS /* 22 */:
            case 26:
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
            case 28:
            case 30:
            default:
                this.l0 = function;
                break;
        }
    }

    public static final void accept$0(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        Object objCreateFailure;
        C1903130zW0 c1903130zW0 = (C1903130zW0) ((SsResponse) obj).body();
        if (c1903130zW0 == null) {
            C1915720zqJ.LIZIZ("goodsDetailEntity is null", true);
            return;
        }
        if (c1903130zW0.LIZLLL() == null) {
            C1915720zqJ.LIZIZ("goodsDetailEntity realData is null", true);
            return;
        }
        DitoPage ditoPageLIZLLL = c1903130zW0.LIZLLL();
        List list = (List) aConsumerS124S0100000_37.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start preload,thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1915720zqJ.LIZIZ(StringBuilderCache.release(sb), false);
        Regex regex = C1915670zqE.LIZ;
        ArrayList arrayList = (ArrayList) C1915740zqL.LIZ(ditoPageLIZLLL, list);
        if (arrayList.isEmpty()) {
            C1915720zqJ.LIZIZ("imageList null", false);
            return;
        }
        C1915710zqI.LIZIZ = 1;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final String imageUrl = (String) it.next();
            Object obj2 = null;
            try {
                C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                objCreateFailure = FrescoImagePrefetchHelper.prefetchImageToBitmapCache(imageUrl, Bitmap.Config.ARGB_8888, null);
                Intrinsics.checkNotNullExpressionValue(objCreateFailure, "prefetchImageToBitmapCac…ARGB_8888, null\n        )");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.pd.img.goo32", "doimpretmem3", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj2 = objCreateFailure;
            }
            DataSource dataSource = (DataSource) obj2;
            if (dataSource != null) {
                dataSource.subscribe(new BaseDataSubscriber<Void>() { // from class: X.0zqH
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onNewResultImpl(DataSource<Void> dataSource2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("img(");
                        sb2.append(imageUrl);
                        sb2.append(") load success");
                        C1915720zqJ.LIZIZ(StringBuilderCache.release(sb2), false);
                        C1915710zqI.LIZIZ = 2;
                    }

                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<Void> dataSource2) {
                        Throwable failureCause;
                        String stackTraceString;
                        C1915710zqI.LIZIZ = 3;
                        if (dataSource2 != null) {
                            failureCause = dataSource2.getFailureCause();
                        } else {
                            failureCause = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("img(");
                        sb2.append(imageUrl);
                        sb2.append(") load failed,throwable:");
                        if (failureCause == null) {
                            stackTraceString = "null";
                        } else {
                            stackTraceString = Log.getStackTraceString(failureCause);
                            Intrinsics.checkNotNullExpressionValue(stackTraceString, "{\n                      …                        }");
                        }
                        sb2.append(stackTraceString);
                        C1915720zqJ.LIZIZ(StringBuilderCache.release(sb2), true);
                    }
                }, UiThreadImmediateExecutorService.getInstance());
            }
        }
    }

    public static final void accept$27(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) {
        int iIntValue;
        int itemCount;
        DitoViewModel ditoViewModel;
        DitoFragment ditoFragment;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        C1916460zrV c1916460zrV = (C1916460zrV) aConsumerS124S0100000_37.l0;
        String str = c1916460zrV.A;
        if (c1916460zrV.D) {
            c1916460zrV.D = false;
            if (c1916460zrV.B) {
                Integer num = (Integer) ((LinkedHashMap) c1916460zrV.F).get(str);
                Integer num2 = (Integer) ((LinkedHashMap) c1916460zrV.G).get(str);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                C1908990zfS model = c1916460zrV.getModel();
                if (model != null && (ditoViewModel = model.LIZ) != null && (ditoFragment = ditoViewModel.a) != null && (recyclerView = ditoFragment.l) != null && (adapter = recyclerView.getAdapter()) != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (num != null && RangesKt___RangesKt.until(0, itemCount).contains(num.intValue())) {
                    c1916460zrV.getDataCenter().LJLJJL().setValue(new C1911500zjV(null, iIntValue, false, 0.0f, num.intValue(), false, false, false, null, 488));
                } else {
                    if (c1916460zrV.getModel() == null) {
                        return;
                    }
                    c1916460zrV.getDataCenter().LJLJJL().setValue(new C1911500zjV(c1916460zrV.getModel(), (int) C1878450ysC.LIZ(c1916460zrV.getContext(), -10.0f), false, 0.0f, 0, false, false, false, null, 508));
                }
            }
        }
    }

    public static final void accept$28(AConsumerS124S0100000_37 aConsumerS124S0100000_37, Object obj) throws JSONException {
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String cityCode;
        String str7;
        String str8;
        PoiStruct poiStruct;
        String str9;
        int iLIZ;
        C0UPR c0uprLIZJ;
        String str10;
        PoiUgcBottomBarStruct struct = ((PoiUgcBottomBarResponse) obj).getStruct();
        C1908290zeK c1908290zeK = (C1908290zeK) aConsumerS124S0100000_37.l0;
        String str11 = "0";
        if (struct == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        PoiDetail poiDetail = c1908290zeK.w;
        if (poiDetail != null) {
            i = poiDetail.actualSourceType;
            if (i == 7) {
                str = ProfileManager.VERSION;
            }
        } else {
            i = 0;
        }
        C1909230zfq c1909230zfq = new C1909230zfq();
        PoiBundle poiBundle = c1908290zeK.v;
        String str12 = null;
        if (poiBundle != null) {
            str2 = poiBundle.poiId;
        } else {
            str2 = null;
        }
        String str13 = "";
        if (str2 == null) {
            str2 = "";
        }
        c1909230zfq.LJ("poi_id", str2);
        PoiBundle poiBundle2 = c1908290zeK.v;
        if (poiBundle2 == null || (str3 = poiBundle2.sessionId) == null) {
            str3 = "";
        }
        c1909230zfq.LJ("poi_enter_id", str3);
        PoiBundle poiBundle3 = c1908290zeK.v;
        if (poiBundle3 == null || (str4 = poiBundle3.backendType) == null) {
            str4 = "";
        }
        c1909230zfq.LJ("poi_backend_type", str4);
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        PoiBundle poiBundle4 = c1908290zeK.v;
        if (poiBundle4 != null) {
            str5 = poiBundle4.cityCode;
        } else {
            str5 = null;
        }
        if (interfaceC207658167pLJIILL.LIZ(str5)) {
            str11 = ProfileManager.VERSION;
        }
        c1909230zfq.LJ("poi_device_samecity", str11);
        PoiBundle poiBundle5 = c1908290zeK.v;
        if (poiBundle5 == null || (str6 = poiBundle5.from) == null) {
            str6 = "";
        }
        c1909230zfq.LJ("enter_from", str6);
        PoiDetail poiDetail2 = c1908290zeK.w;
        if (poiDetail2 == null || (cityCode = poiDetail2.getCityCode()) == null) {
            cityCode = "";
        }
        c1909230zfq.LJ("poi_city", cityCode);
        PoiBundle poiBundle6 = c1908290zeK.v;
        if (poiBundle6 == null || (str7 = poiBundle6.enterMethod) == null) {
            str7 = "";
        }
        c1909230zfq.LJ("enter_method", str7);
        PoiBundle poiBundle7 = c1908290zeK.v;
        if (poiBundle7 == null || (str8 = poiBundle7.previousEnterFrom) == null) {
            str8 = "";
        }
        c1909230zfq.LJ("previous_enter_from", str8);
        c1909230zfq.LJ("is_daodian_comment", str);
        if (i != 0) {
            c1909230zfq.LIZLLL("source_type", String.valueOf(i));
        }
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "eventMapBuilder.builder()");
        C1015280cPz.LIZJ("enter_poi_detail_comment_bhv", map);
        if (struct != null) {
            C1908290zeK c1908290zeK2 = (C1908290zeK) aConsumerS124S0100000_37.l0;
            Context context = ((C1908290zeK) aConsumerS124S0100000_37.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            PoiInDoorBottomBar poiInDoorBottomBar = new PoiInDoorBottomBar(context);
            C1908290zeK c1908290zeK3 = (C1908290zeK) aConsumerS124S0100000_37.l0;
            c1908290zeK3.y = poiInDoorBottomBar;
            PoiDetail poiDetail3 = c1908290zeK3.w;
            if (poiDetail3 != null) {
                poiStruct = poiDetail3.poiStruct;
            } else {
                poiStruct = null;
            }
            poiInDoorBottomBar.LIZIZ(struct, poiStruct, c1908290zeK3.v, c1908290zeK3.w, c1908290zeK3.x);
            c1908290zeK3.getDataCenter().LJJJJLL().observe(c1908290zeK3, new AObserverS267S0100000_37(poiInDoorBottomBar, NitaOptAB.OPEN_ALL));
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            PoiBundle poiBundle8 = c1908290zeK3.v;
            if (poiBundle8 != null) {
                str9 = poiBundle8.sessionId;
            } else {
                str9 = null;
            }
            if (str9 == null) {
                str9 = "";
            }
            jSONObject.put("session_id", str9);
            EventCenter.enqueueEvent(new Event("poi_ugc_bottom_bar_show", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
            MutableLiveData mutableLiveDataLJJJJZI = c1908290zeK3.getDataCenter().LJJJJZI(1, "poi_ugc_bottom_bar_show");
            JSONObject jSONObject2 = new JSONObject();
            try {
                PoiBundle poiBundle9 = c1908290zeK3.v;
                if (poiBundle9 != null && (str10 = poiBundle9.sessionId) != null) {
                    str13 = str10;
                }
                Result.m1866constructorimpl(jSONObject2.put("session_id", str13));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.com3.poi137", "sencarse", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            mutableLiveDataLJJJJZI.setValue(jSONObject2);
            String strLJJIJIIJI = c1908290zeK3.LJJIJIIJI();
            C1909030zfW model = c1908290zeK3.getModel();
            if (model != null && (c0uprLIZJ = model.LIZJ()) != null) {
                iLIZ = c0uprLIZJ.LIZ();
            } else {
                iLIZ = UserPublishActiveness.INVALID_VALUE;
            }
            C786010Ulg c786010Ulg = new C786010Ulg(strLJJIJIIJI, iLIZ);
            PoiBundle poiBundle10 = c1908290zeK3.v;
            if (poiBundle10 != null) {
                str12 = poiBundle10.sessionId;
            }
            C1906960zcB.LIZ(c786010Ulg, str12);
            c1908290zeK2.addView(poiInDoorBottomBar);
        }
    }
}
