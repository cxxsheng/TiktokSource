package com.bytedance.android.anniex.detect.detection;

import X.C0IUD;
import X.C0LTX;
import X.InterfaceC547680LTf;
import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.detect.FailureStage;
import com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep;
import com.bytedance.android.anniex.pitaya.StrategyError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep$execute$duration$1$1", f = "PartialBlankDetectionStep.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PartialBlankDetectionStep$execute$duration$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0IUD>, Object> {
    public final /* synthetic */ C0LTX $context;
    public final /* synthetic */ CompletableDeferred<C0IUD> $resultDeferred;
    public int label;
    public final /* synthetic */ PartialBlankDetectionStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartialBlankDetectionStep$execute$duration$1$1(PartialBlankDetectionStep partialBlankDetectionStep, C0LTX c0ltx, CompletableDeferred<C0IUD> completableDeferred, Continuation<? super PartialBlankDetectionStep$execute$duration$1$1> continuation) {
        super(2, continuation);
        this.this$0 = partialBlankDetectionStep;
        this.$context = c0ltx;
        this.$resultDeferred = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PartialBlankDetectionStep$execute$duration$1$1(this.this$0, this.$context, this.$resultDeferred, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0IUD> continuation) {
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$context, this.$resultDeferred, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep$execute$duration$1$1$1", f = "PartialBlankDetectionStep.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13, 109}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep$execute$duration$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0IUD>, Object> {
        public final /* synthetic */ C0LTX $context;
        public final /* synthetic */ CompletableDeferred<C0IUD> $resultDeferred;
        public int label;
        public final /* synthetic */ PartialBlankDetectionStep this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PartialBlankDetectionStep partialBlankDetectionStep, C0LTX c0ltx, CompletableDeferred<C0IUD> completableDeferred, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = partialBlankDetectionStep;
            this.$context = c0ltx;
            this.$resultDeferred = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$context, this.$resultDeferred, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0IUD> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final PartialBlankDetectionStep partialBlankDetectionStep = this.this$0;
                Function3<Bitmap, InterfaceC547680LTf, Continuation<? super Unit>, Object> function3 = partialBlankDetectionStep.LIZIZ;
                final C0LTX c0ltx = this.$context;
                Bitmap bitmap = c0ltx.LIZ;
                final CompletableDeferred<C0IUD> completableDeferred = this.$resultDeferred;
                InterfaceC547680LTf interfaceC547680LTf = new InterfaceC547680LTf() { // from class: X.0LTd
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.StringBuilder] */
                    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, java.util.List<java.lang.Float>] */
                    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList] */
                    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List<java.lang.String>] */
                    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
                    @Override // X.InterfaceC547680LTf
                    public final void LIZ(boolean z, boolean z2, StrategyError strategyError, JSONObject jSONObject, JSONObject jSONObject2, C0CZQ c0czq) {
                        Integer numValueOf;
                        boolean z3;
                        JSONArray jSONArrayOptJSONArray;
                        JSONArray jSONArrayOptJSONArray2;
                        ?? EmptyList;
                        JSONArray jSONArrayOptJSONArray3;
                        ?? EmptyList2;
                        C0IUD c0iue;
                        C0CZS c0czs;
                        if (!z) {
                            HybridLogger.INSTANCE.e("AnnieXBlankDetect", "Pitaya 未准备好", null, null);
                            CompletableDeferred<C0IUD> completableDeferred2 = completableDeferred;
                            C0IUF c0iuf = new C0IUF(1003, "Pitaya not ready", FailureStage.PartialBlankDetection);
                            c0ltx.LIZIZ.LIZIZ = false;
                            completableDeferred2.complete(c0iuf);
                            return;
                        }
                        if (jSONObject != null) {
                            try {
                                numValueOf = Integer.valueOf(jSONObject.optInt("result", 0));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.ann1.detect.detection.PartialBlankDetectionStep$execute$duration$1$1$1$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("半白屏检测 结束 异常:");
                                sb.append(e.getMessage());
                                String strRelease = StringBuilderCache.release(sb);
                                hybridLogger.getClass();
                                HybridLogger.LIZIZ("AnnieXBlankDetect", strRelease, null, null);
                                completableDeferred.completeExceptionally(e);
                                return;
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null && numValueOf.intValue() == 0) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        PartialBlankDetectionStep partialBlankDetectionStep2 = partialBlankDetectionStep;
                        if (jSONObject != null) {
                            jSONArrayOptJSONArray = jSONObject.optJSONArray("bboxs");
                        } else {
                            jSONArrayOptJSONArray = null;
                        }
                        partialBlankDetectionStep2.getClass();
                        List<String> listLIZIZ = PartialBlankDetectionStep.LIZIZ(jSONArrayOptJSONArray);
                        PartialBlankDetectionStep partialBlankDetectionStep3 = partialBlankDetectionStep;
                        if (jSONObject != null) {
                            jSONArrayOptJSONArray2 = jSONObject.optJSONArray("class_labels");
                        } else {
                            jSONArrayOptJSONArray2 = null;
                        }
                        partialBlankDetectionStep3.getClass();
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() != 0) {
                            EmptyList = new ArrayList(jSONArrayOptJSONArray2.length());
                            int length = jSONArrayOptJSONArray2.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                String strOptString = jSONArrayOptJSONArray2.optString(i2);
                                if (strOptString != null && strOptString.length() > 0) {
                                    EmptyList.add(strOptString);
                                }
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        PartialBlankDetectionStep partialBlankDetectionStep4 = partialBlankDetectionStep;
                        if (jSONObject != null) {
                            jSONArrayOptJSONArray3 = jSONObject.optJSONArray("scores");
                        } else {
                            jSONArrayOptJSONArray3 = null;
                        }
                        partialBlankDetectionStep4.getClass();
                        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() != 0) {
                            EmptyList2 = new ArrayList(jSONArrayOptJSONArray3.length());
                            int length2 = jSONArrayOptJSONArray3.length();
                            for (int i3 = 0; i3 < length2; i3++) {
                                if (Integer.valueOf(jSONArrayOptJSONArray3.optInt(i3)).intValue() >= 0) {
                                    EmptyList2.add(Float.valueOf(r1.intValue() / 100.0f));
                                }
                            }
                        } else {
                            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        C547650LTc c547650LTc = c0ltx.LIZIZ;
                        c547650LTc.LJIILIIL = listLIZIZ;
                        c547650LTc.LJIILJJIL = EmptyList;
                        c547650LTc.LJIILL = EmptyList2;
                        c547650LTc.LJIIIIZZ = z3;
                        c547650LTc.LIZIZ = true;
                        if (c0czq != null && (c0czs = c0czq.LIZ) != null && c0czs.LIZIZ) {
                            C547690LTg.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(z3), z2, new C1222890hoq(), strategyError, jSONObject, c0czq);
                        }
                        if (z3) {
                            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                            ?? r1 = StringBuilderCache.get();
                            r1.append("白屏检测异常，result:");
                            r1.append(numValueOf);
                            r1.append(", bboxs:");
                            r1.append(listLIZIZ);
                            r1.append(", classLabels:");
                            r1.append(EmptyList);
                            r1.append(", scores:");
                            r1.append(EmptyList2);
                            hybridLogger2.e("AnnieXBlankDetect", StringBuilderCache.release(r1), null, null);
                            c0iue = new C0IUD() { // from class: X.0IUC
                                public final int LIZ = 1003;

                                public final Object[] LIZ() {
                                    return new Object[]{Integer.valueOf(this.LIZ)};
                                }

                                public final boolean equals(Object obj2) {
                                    if (this == obj2) {
                                        return true;
                                    }
                                    if (obj2 instanceof C0IUC) {
                                        return CheckNpe.checkEqual(((C0IUC) obj2).LIZ(), LIZ());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LIZ());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("BlankCheckResult$PartialWhite:%s", LIZ());
                                }
                            };
                        } else {
                            c0iue = new C0IUE();
                        }
                        HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("半白屏检测 结束 结果:");
                        sb2.append(z3);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        hybridLogger3.getClass();
                        HybridLogger.LIZIZ("AnnieXBlankDetect", strRelease2, null, null);
                        completableDeferred.complete(c0iue);
                    }
                };
                this.label = 1;
                if (function3.invoke(bitmap, interfaceC547680LTf, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            CompletableDeferred<C0IUD> completableDeferred2 = this.$resultDeferred;
            this.label = 2;
            obj = completableDeferred2.await(this);
            if (obj != coroutine_suspended) {
                return obj;
            }
            return coroutine_suspended;
        }
    }
}
