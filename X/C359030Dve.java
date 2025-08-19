package X;

import O.O;
import android.os.Handler;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.initalizer.ECInitLogger;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Dve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359030Dve {
    public static void LIZ(final ECInitLogger initLogger) {
        Intrinsics.checkNotNullParameter(initLogger, "initLogger");
        if (!PluginHelper.isPluginEnv()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.sdk.plugin.MainInitializer").getMethod("init", new Class[0]), null, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.sd.ini4.ecb12", "in", "java/lang/Exception", ProfileManager.VERSION);
                String stackTraceString = Log.getStackTraceString(e);
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                final String errorMessage = O.C("ECBusinessInitializer init e: ", stackTraceString);
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                ((Handler) initLogger.LIZJ.getValue()).postDelayed(new Runnable() { // from class: com.bytedance.android.ec.sdk.initalizer.ECInitLogger$logInitExceptionEvent$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(initLogger, errorMessage, null), 3, null);
                    }

                    @DebugMetadata(c = "com.bytedance.android.ec.sdk.initalizer.ECInitLogger$logInitExceptionEvent$1$1", f = "ECInitLogger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.bytedance.android.ec.sdk.initalizer.ECInitLogger$logInitExceptionEvent$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public final /* synthetic */ String $errorMessage;
                        public int label;
                        public final /* synthetic */ ECInitLogger this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(ECInitLogger eCInitLogger, String str, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.this$0 = eCInitLogger;
                            this.$errorMessage = str;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.this$0, this.$errorMessage, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) throws JSONException {
                            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label == 0) {
                                ResultKt.throwOnFailure(obj);
                                ECEventService eCEventService = ECEventService.INSTANCE;
                                JSONObject jSONObject = new JSONObject();
                                ECInitLogger eCInitLogger = this.this$0;
                                String str = this.$errorMessage;
                                jSONObject.put("init_id", eCInitLogger.LIZIZ);
                                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str);
                                jSONObject.put("init_type", eCInitLogger.LIZ);
                                eCEventService.logV3("ecsdk_init_exception", jSONObject);
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }, 30000L);
            }
        }
    }
}
