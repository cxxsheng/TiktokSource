package com.bytedance.android.anniex.detect.detection;

import X.C0IUD;
import X.C0IUE;
import X.C0LTX;
import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.detection.PureColorDetectionStep$execute$duration$1$1", f = "PureColorDetectionStep.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PureColorDetectionStep$execute$duration$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0IUD>, Object> {
    public final /* synthetic */ C0LTX $context;
    public int label;
    public final /* synthetic */ PureColorDetectionStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PureColorDetectionStep$execute$duration$1$1(C0LTX c0ltx, PureColorDetectionStep pureColorDetectionStep, Continuation<? super PureColorDetectionStep$execute$duration$1$1> continuation) {
        super(2, continuation);
        this.$context = c0ltx;
        this.this$0 = pureColorDetectionStep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PureColorDetectionStep$execute$duration$1$1(this.$context, this.this$0, continuation);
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.bytedance.android.anniex.detect.detection.PureColorDetectionStep$execute$duration$1$1$1", f = "PureColorDetectionStep.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.anniex.detect.detection.PureColorDetectionStep$execute$duration$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0IUD>, Object> {
        public final /* synthetic */ C0LTX $context;
        public int label;
        public final /* synthetic */ PureColorDetectionStep this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0LTX c0ltx, PureColorDetectionStep pureColorDetectionStep, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = c0ltx;
            this.this$0 = pureColorDetectionStep;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0IUD> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmap = this.$context.LIZ;
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                int i2 = 0;
                int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, 0, 0);
                IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, bitmap.getHeight()), 10);
                int first = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                if (step <= 0 ? step >= 0 || last > first : first > last) {
                    i = 0;
                } else {
                    i = 0;
                    int i3 = 0;
                    while (true) {
                        IntProgression intProgressionStep2 = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, bitmap.getWidth()), 10);
                        int first2 = intProgressionStep2.getFirst();
                        int last2 = intProgressionStep2.getLast();
                        int step2 = intProgressionStep2.getStep();
                        if (step2 <= 0 ? !(step2 >= 0 || last2 > first2) : first2 <= last2) {
                            while (true) {
                                i++;
                                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, first2, first) == iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) {
                                    i3++;
                                }
                                if (first2 == last2) {
                                    break;
                                }
                                first2 += step2;
                            }
                        }
                        if (first == last) {
                            break;
                        }
                        first += step;
                    }
                    i2 = i3;
                }
                final float f = i2 / i;
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("纯色检测概率为：");
                sb.append(f);
                String strRelease = StringBuilderCache.release(sb);
                hybridLogger.getClass();
                HybridLogger.LIZIZ("AnnieXBlankDetect", strRelease, null, null);
                if (f > this.this$0.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("纯色白屏检测异常，probability：");
                    sb2.append(f);
                    hybridLogger.e("AnnieXBlankDetect", StringBuilderCache.release(sb2), null, null);
                    C0IUD c0iud = new C0IUD(f) { // from class: X.0IUB
                        public final int LIZ = 1000;
                        public final float LIZIZ;

                        public final Object[] LIZ() {
                            return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
                        }

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (obj2 instanceof C0IUB) {
                                return CheckNpe.checkEqual(((C0IUB) obj2).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("BlankCheckResult$PureWhite:%s,%s", LIZ());
                        }

                        {
                            this.LIZIZ = f;
                        }
                    };
                    this.$context.LIZIZ.LJ = true;
                    return c0iud;
                }
                return new C0IUE();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
