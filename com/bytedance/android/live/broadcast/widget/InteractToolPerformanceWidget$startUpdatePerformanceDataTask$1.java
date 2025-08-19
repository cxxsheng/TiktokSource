package com.bytedance.android.live.broadcast.widget;

import android.widget.TextView;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.live.broadcast.widget.InteractToolPerformanceWidget$startUpdatePerformanceDataTask$1", f = "InteractToolPerformanceWidget.kt", i = {}, l = {NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class InteractToolPerformanceWidget$startUpdatePerformanceDataTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InteractToolPerformanceWidget this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractToolPerformanceWidget$startUpdatePerformanceDataTask$1(InteractToolPerformanceWidget interactToolPerformanceWidget, Continuation<? super InteractToolPerformanceWidget$startUpdatePerformanceDataTask$1> continuation) {
        super(2, continuation);
        this.this$0 = interactToolPerformanceWidget;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractToolPerformanceWidget$startUpdatePerformanceDataTask$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Double dValueOf;
        Long lValueOf;
        Double dValueOf2;
        Double dValueOf3;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        while (this.this$0.isAlive()) {
            InteractToolPerformanceWidget interactToolPerformanceWidget = this.this$0;
            IPerformanceManager iPerformanceManager = (IPerformanceManager) interactToolPerformanceWidget.b.getValue();
            if (iPerformanceManager != null) {
                dValueOf = Double.valueOf(iPerformanceManager.getStreamRealFps());
            } else {
                dValueOf = null;
            }
            if (dValueOf != null && dValueOf.doubleValue() > 0.0d) {
                TextView textView = (TextView) interactToolPerformanceWidget.findViewById(R.id._2aq_res_0x7f0ab827);
                if (textView != null) {
                    String str = String.format("%.1f", Arrays.copyOf(new Object[]{dValueOf}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                }
            } else {
                TextView textView2 = (TextView) interactToolPerformanceWidget.findViewById(R.id._2aq_res_0x7f0ab827);
                if (textView2 != null) {
                    textView2.setText("N/A");
                }
            }
            IPerformanceManager iPerformanceManager2 = (IPerformanceManager) interactToolPerformanceWidget.b.getValue();
            if (iPerformanceManager2 != null) {
                lValueOf = Long.valueOf(iPerformanceManager2.getPssTotal());
            } else {
                lValueOf = null;
            }
            if (lValueOf != null && lValueOf.longValue() > 0) {
                TextView textView3 = (TextView) interactToolPerformanceWidget.findViewById(R.id._2op_res_0x7f0aba5d);
                if (textView3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(lValueOf.longValue() / 1048576.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    sb.append(str2);
                    sb.append('M');
                    textView3.setText(StringBuilderCache.release(sb));
                }
            } else {
                TextView textView4 = (TextView) interactToolPerformanceWidget.findViewById(R.id._2op_res_0x7f0aba5d);
                if (textView4 != null) {
                    textView4.setText("N/A M");
                }
            }
            IPerformanceManager iPerformanceManager3 = (IPerformanceManager) interactToolPerformanceWidget.b.getValue();
            if (iPerformanceManager3 != null) {
                dValueOf2 = Double.valueOf(iPerformanceManager3.getCpuRate());
            } else {
                dValueOf2 = null;
            }
            if (dValueOf2 != null && dValueOf2.doubleValue() > 0.0d) {
                TextView textView5 = (TextView) interactToolPerformanceWidget.findViewById(R.id._11__res_0x7f0ab634);
                if (textView5 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dValueOf2.doubleValue() * 100)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    sb2.append(str3);
                    sb2.append('%');
                    textView5.setText(StringBuilderCache.release(sb2));
                }
            } else {
                TextView textView6 = (TextView) interactToolPerformanceWidget.findViewById(R.id._11__res_0x7f0ab634);
                if (textView6 != null) {
                    textView6.setText("N/A");
                }
            }
            IPerformanceManager iPerformanceManager4 = (IPerformanceManager) interactToolPerformanceWidget.b.getValue();
            if (iPerformanceManager4 != null) {
                dValueOf3 = Double.valueOf(iPerformanceManager4.getGpuUsed());
            } else {
                dValueOf3 = null;
            }
            if (dValueOf3 != null && dValueOf3.doubleValue() > 0.0d) {
                TextView textView7 = (TextView) interactToolPerformanceWidget.findViewById(R.id._2c6_res_0x7f0ab887);
                if (textView7 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    String str4 = String.format("%.1f", Arrays.copyOf(new Object[]{dValueOf3}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    sb3.append(str4);
                    sb3.append('%');
                    textView7.setText(StringBuilderCache.release(sb3));
                }
            } else {
                TextView textView8 = (TextView) interactToolPerformanceWidget.findViewById(R.id._2c6_res_0x7f0ab887);
                if (textView8 != null) {
                    textView8.setText("N/A");
                }
            }
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
