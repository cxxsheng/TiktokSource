package com.bytedance.android.anniex.detect;

import X.C0LTW;
import X.C547650LTc;
import X.C547790LTq;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.AnnieXBlankDetectorManager$observeAViewResult$1", f = "AnnieXBlankDetectorManager.kt", i = {}, l = {246}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AnnieXBlankDetectorManager$observeAViewResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C547790LTq $config;
    public final /* synthetic */ C0LTW $detector;
    public final /* synthetic */ View $view;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXBlankDetectorManager$observeAViewResult$1(C0LTW c0ltw, View view, C547790LTq c547790LTq, Continuation<? super AnnieXBlankDetectorManager$observeAViewResult$1> continuation) {
        super(2, continuation);
        this.$detector = c0ltw;
        this.$view = view;
        this.$config = c547790LTq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnieXBlankDetectorManager$observeAViewResult$1(this.$detector, this.$view, this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C0LTW c0ltw = this.$detector;
            View view = this.$view;
            C547650LTc c547650LTc = new C547650LTc(null);
            c547650LTc.LJII = Boxing.boxBoolean(AnnieXBlankDetectorManager.LIZIZ().LIZIZ);
            c547650LTc.LJIIJJI = Boxing.boxBoolean(AnnieXBlankDetectorManager.LIZIZ().LIZJ);
            c0ltw.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            Flow flowFlowOn = FlowKt.flowOn(FlowKt.flowOn(FlowKt.m3542catch(FlowKt.flow(new AnnieXBlankDetector$asFlow$1(view, c0ltw, c547650LTc, null)), new AnnieXBlankDetector$asFlow$2(c547650LTc, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), Dispatchers.getMain().getImmediate());
            final C547790LTq c547790LTq = this.$config;
            FlowCollector<C547650LTc> flowCollector = new FlowCollector<C547650LTc>() { // from class: X.0LTe
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(C547650LTc c547650LTc2, Continuation continuation) throws JSONException {
                    boolean z;
                    String str;
                    C547650LTc detectionStatus = c547650LTc2;
                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("检测结束，检测结果: ");
                    sb.append(detectionStatus);
                    hybridLogger.i("AnnieXBlankDetect", StringBuilderCache.release(sb), null, null);
                    C547790LTq config = c547790LTq;
                    Intrinsics.checkNotNullParameter(detectionStatus, "detectionStatus");
                    Intrinsics.checkNotNullParameter(config, "config");
                    IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
                    if (iMonitorReportService != null) {
                        ReportInfo reportInfo = new ReportInfo("bdx_monitor_anniex_blank_detect_result", null, null, null, null, Boolean.FALSE, null, null);
                        reportInfo.setPageIdentifier(config.LIZJ);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("is_detect_finish", detectionStatus.LIZ);
                        jSONObject.put("is_pitaya_ready", detectionStatus.LIZIZ);
                        jSONObject.put("is_enable_pure_blank_check", detectionStatus.LJII);
                        jSONObject.put("is_enable_partial_blank_check", detectionStatus.LJIIJJI);
                        jSONObject.put("is_pitaya_ready", detectionStatus.LIZIZ);
                        if (!detectionStatus.LJ && !detectionStatus.LJIIIIZZ) {
                            z = false;
                        } else {
                            z = true;
                        }
                        jSONObject.put("is_blank", z);
                        jSONObject.put("is_pixel_copy_success", detectionStatus.LIZJ);
                        jSONObject.put("is_pixel_copy_cost", detectionStatus.LIZLLL);
                        jSONObject.put("is_pure_blank", detectionStatus.LJ);
                        jSONObject.put("is_pure_blank_timeout", detectionStatus.LJFF);
                        jSONObject.put("pure_blank_cost", detectionStatus.LJI);
                        jSONObject.put("is_partial_blank", detectionStatus.LJIIIIZZ);
                        jSONObject.put("is_partial_blank_timeout", detectionStatus.LJIIIZ);
                        jSONObject.put("partial_blank_cost", detectionStatus.LJIIJ);
                        jSONObject.put("error_msg", detectionStatus.LJIIL.toString());
                        jSONObject.put("bboxs", detectionStatus.LJIILIIL);
                        jSONObject.put("class_labels", detectionStatus.LJIILJJIL);
                        jSONObject.put("scores", detectionStatus.LJIILL);
                        if (detectionStatus.LJIIIIZZ) {
                            str = "partial_blank";
                        } else if (detectionStatus.LJ) {
                            str = "pure_blank";
                        } else {
                            str = "";
                        }
                        jSONObject.put("render_error_type", str);
                        jSONObject.put("origin_schema_url", config.LIZLLL.toString());
                        reportInfo.setCategory(jSONObject);
                        reportInfo.setBizTag(config.LIZ);
                        iMonitorReportService.report(reportInfo);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowFlowOn.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
