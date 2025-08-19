package com.bytedance.android.ec.core.hybrid.prefetch;

import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.ec.core.hybrid.prefetch.EcRegisterDynamicCP$reportPreloadDynamic$scope$1", f = "EcRegisterDynamicCP.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class EcRegisterDynamicCP$reportPreloadDynamic$scope$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $errorCode;
    public final /* synthetic */ boolean $isSuccess;
    public final /* synthetic */ String $url;
    public int label;
    public final /* synthetic */ EcRegisterDynamicCP this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcRegisterDynamicCP$reportPreloadDynamic$scope$1(String str, boolean z, Integer num, EcRegisterDynamicCP ecRegisterDynamicCP, Continuation<? super EcRegisterDynamicCP$reportPreloadDynamic$scope$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$isSuccess = z;
        this.$errorCode = num;
        this.this$0 = ecRegisterDynamicCP;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcRegisterDynamicCP$reportPreloadDynamic$scope$1(this.$url, this.$isSuccess, this.$errorCode, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IECHostLogService iECHostLogService;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$url;
            boolean z = this.$isSuccess;
            Integer num = this.$errorCode;
            EcRegisterDynamicCP ecRegisterDynamicCP = this.this$0;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("client_preload_dynamic_url", str);
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.putOpt("client_preload_dynamic_result", Boxing.boxInt(i));
                jSONObject.putOpt("error_code", num);
                jSONObject.putOpt("client_load_dynamic_start", Boxing.boxLong(ecRegisterDynamicCP.LIZLLL));
                jSONObject.putOpt("client_load_dynamic_end", Boxing.boxLong(ecRegisterDynamicCP.LJ));
                jSONObject.putOpt("client_decode_dynamic_start", Boxing.boxLong(ecRegisterDynamicCP.LJ));
                jSONObject.putOpt("client_decode_dynamic_end", Boxing.boxLong(ecRegisterDynamicCP.LJFF));
                jSONObject.putOpt("client_register_dynamic_start", Boxing.boxLong(ecRegisterDynamicCP.LJI));
                jSONObject.putOpt("client_register_dynamic_end", Boxing.boxLong(ecRegisterDynamicCP.LJII));
                IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                if (iECHostService != null && (iECHostLogService = iECHostService.getIECHostLogService()) != null) {
                    iECHostLogService.logV3("gyl_perf_preload_dynamic", jSONObject);
                }
                Result.m1866constructorimpl(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.EcRegisterDynamicCP$reportPreloadDynamic$scope$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
