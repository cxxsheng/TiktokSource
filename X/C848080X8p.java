package X;

import X.C0X8Y;
import X.C848080X8p;
import android.graphics.Paint;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.bytedance.common.ultra.danmaku.features.IDanmakuFilterRegister;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuLineCountResearchAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPublishShowOptAB;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineCountFlow$1;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$maxHeightFlow$1;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$specialLineHeightFlow$1;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* renamed from: X.0X8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848080X8p {
    public static final float LIZ = C834890WiK.LIZJ(2);
    public static final float LIZIZ;
    public static final float LIZJ;
    public static final Paint LIZLLL;

    static {
        float fLIZJ = C834890WiK.LIZJ(3);
        LIZIZ = fLIZJ;
        LIZJ = fLIZJ * 1.3f;
        LIZLLL = new Paint();
    }

    public static long LIZIZ(int i, int i2, long j) {
        long j2;
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            float f = i2 / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
            if (f < 768.0f) {
                j2 = 8000;
            } else if (f < 1024.0f) {
                j2 = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            } else {
                j2 = 14000;
            }
            return (long) (j2 * ((j * 1.0f) / ((InterfaceC830340Waz) DanmakuConfigUtil.LIZIZ.getValue()).LJIJ()));
        }
        return (long) (j * ((i2 * 1.0f) / i));
    }

    public static void LIZ(final DanmakuConfig config, LifecycleCoroutineScope coroutineScope, final MutableStateFlow awemeFlow, final int i, final int i2, IDanmakuPlayer danmakuPlayer) {
        C0X8Y c0x8y;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(awemeFlow, "awemeFlow");
        Intrinsics.checkNotNullParameter(danmakuPlayer, "danmakuPlayer");
        boolean z = true;
        CoroutineDispatcher coroutineDispatcherLimitedParallelism = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().limitedParallelism(1);
        Map<DanmakuConfig, C0X8Y> map = C0X8Y.LJIIIZ;
        synchronized (map) {
            c0x8y = (C0X8Y) ((LinkedHashMap) map).get(config);
            if (c0x8y == null) {
                if (Intrinsics.areEqual(config.LIZ, "landscape")) {
                    z = false;
                }
                c0x8y = new C0X8Y(z);
                config.LIZIZ(c0x8y);
                map.put(config, c0x8y);
            }
        }
        final MutableStateFlow<Float> mutableStateFlow = c0x8y.LIZJ;
        Flow flowFlowOn = FlowKt.flowOn(new Flow<Float>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super Float> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2", f = "DanmakuConfig2Config.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L56
                        r5 = r9
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1 r5 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                        int r2 = r5.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L56
                        int r2 = r2 - r1
                        r5.label = r2
                    L12:
                        java.lang.Object r1 = r5.result
                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r5.label
                        r6 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r6) goto L5c
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r3 = r7.a
                        java.lang.Number r8 = (java.lang.Number) r8
                        float r1 = r8.floatValue()
                        float r2 = X.C848080X8p.LIZJ
                        float r0 = X.C848080X8p.LIZIZ
                        float r2 = r2 + r0
                        r0 = 0
                        float r2 = r2 + r0
                        float r0 = X.C848080X8p.LIZ
                        float r2 = r2 + r0
                        android.graphics.Paint r0 = X.C848080X8p.LIZLLL
                        r0.setTextSize(r1)
                        android.graphics.Paint$FontMetrics r0 = r0.getFontMetrics()
                        float r1 = r0.bottom
                        float r0 = r0.ascent
                        float r1 = r1 - r0
                        float r2 = r2 + r1
                        java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
                        r5.label = r6
                        java.lang.Object r0 = r3.emit(r0, r5)
                        if (r0 != r4) goto L22
                        return r4
                    L56:
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1 r5 = new com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1
                        r5.<init>(r9)
                        goto L12
                    L5c:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, coroutineDispatcherLimitedParallelism);
        final MutableStateFlow<Float> mutableStateFlow2 = c0x8y.LIZJ;
        Flow flowFlowOn2 = FlowKt.flowOn(FlowKt.combine(new Flow<Float>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super Float> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow2.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2", f = "DanmakuConfig2Config.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object v, Continuation v2) {
                    /*
                        this = this;
                        boolean r0 = r9 instanceof com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L56
                        r5 = r9
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1 r5 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                        int r2 = r5.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L56
                        int r2 = r2 - r1
                        r5.label = r2
                    L12:
                        java.lang.Object r1 = r5.result
                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r5.label
                        r6 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r6) goto L5c
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r3 = r7.a
                        java.lang.Number r8 = (java.lang.Number) r8
                        float r1 = r8.floatValue()
                        float r2 = X.C848080X8p.LIZJ
                        float r0 = X.C848080X8p.LIZIZ
                        float r2 = r2 + r0
                        r0 = 0
                        float r2 = r2 + r0
                        float r0 = X.C848080X8p.LIZ
                        float r2 = r2 + r0
                        android.graphics.Paint r0 = X.C848080X8p.LIZLLL
                        r0.setTextSize(r1)
                        android.graphics.Paint$FontMetrics r0 = r0.getFontMetrics()
                        float r1 = r0.bottom
                        float r0 = r0.ascent
                        float r1 = r1 - r0
                        float r2 = r2 + r1
                        java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
                        r5.label = r6
                        java.lang.Object r0 = r3.emit(r0, r5)
                        if (r0 != r4) goto L22
                        return r4
                    L56:
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1 r5 = new com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1
                        r5.<init>(r9)
                        goto L12
                    L5c:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, c0x8y.LJFF, new DanmakuConfig2Config$specialLineHeightFlow$1(c0x8y, null)), coroutineDispatcherLimitedParallelism);
        final MutableStateFlow<Float> mutableStateFlow3 = c0x8y.LIZJ;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new DanmakuConfig2Config$bind$1(c0x8y, coroutineDispatcherLimitedParallelism, danmakuPlayer, mutableStateFlow, flowFlowOn, flowFlowOn2, FlowKt.flowOn(FlowKt.combine(new Flow<Float>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super Float> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow3.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2", f = "DanmakuConfig2Config.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object v, Continuation v2) {
                    /*
                        this = this;
                        boolean r0 = r9 instanceof com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L56
                        r5 = r9
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1 r5 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                        int r2 = r5.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L56
                        int r2 = r2 - r1
                        r5.label = r2
                    L12:
                        java.lang.Object r1 = r5.result
                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r5.label
                        r6 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r6) goto L5c
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r3 = r7.a
                        java.lang.Number r8 = (java.lang.Number) r8
                        float r1 = r8.floatValue()
                        float r2 = X.C848080X8p.LIZJ
                        float r0 = X.C848080X8p.LIZIZ
                        float r2 = r2 + r0
                        r0 = 0
                        float r2 = r2 + r0
                        float r0 = X.C848080X8p.LIZ
                        float r2 = r2 + r0
                        android.graphics.Paint r0 = X.C848080X8p.LIZLLL
                        r0.setTextSize(r1)
                        android.graphics.Paint$FontMetrics r0 = r0.getFontMetrics()
                        float r1 = r0.bottom
                        float r0 = r0.ascent
                        float r1 = r1 - r0
                        float r2 = r2 + r1
                        java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
                        r5.label = r6
                        java.lang.Object r0 = r3.emit(r0, r5)
                        if (r0 != r4) goto L22
                        return r4
                    L56:
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1 r5 = new com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1$2$1
                        r5.<init>(r9)
                        goto L12
                    L5c:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$lineHeightFlow$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, c0x8y.LJFF, FlowKt.combine(c0x8y.LIZLLL, c0x8y.LJ, awemeFlow, new DanmakuConfig2Config$lineCountFlow$1(null)), new DanmakuConfig2Config$maxHeightFlow$1(c0x8y, i2, null)), coroutineDispatcherLimitedParallelism), config, i, null), 2, null);
        danmakuPlayer.invoke(Reflection.getOrCreateKotlinClass(IDanmakuFilterRegister.class), new ALambdaS904S0100000_20(c0x8y, 153));
        final C0X8Y c0x8y2 = c0x8y;
        danmakuPlayer.modifyConfig(new Function1<com.bytedance.common.ultra.danmaku.DanmakuConfig, com.bytedance.common.ultra.danmaku.DanmakuConfig>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ com.bytedance.common.ultra.danmaku.DanmakuConfig invoke(com.bytedance.common.ultra.danmaku.DanmakuConfig danmakuConfig) {
                float f;
                float fFloatValue;
                boolean z2;
                com.bytedance.common.ultra.danmaku.DanmakuConfig old = danmakuConfig;
                Intrinsics.checkNotNullParameter(old, "old");
                float fFloatValue2 = c0x8y2.LIZJ.getValue().floatValue();
                float fVerticalPadding = old.verticalPadding() + old.verticalMargin();
                Paint paint = C848080X8p.LIZLLL;
                paint.setTextSize(fFloatValue2);
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float f2 = fVerticalPadding + (fontMetrics.bottom - fontMetrics.ascent);
                C0X8Y c0x8y3 = c0x8y2;
                if (DanmakuPublishShowOptAB.LIZ() && (c0x8y3.LIZ || c0x8y3.LJFF.getValue().floatValue() < 1.0f)) {
                    f = f2;
                } else {
                    f = 0.0f;
                }
                C0X8Y c0x8y4 = c0x8y2;
                Aweme value = awemeFlow.getValue();
                int i3 = i2;
                if (c0x8y4.LIZ) {
                    boolean zBooleanValue = c0x8y4.LJ.getValue().booleanValue();
                    int iIntValue = c0x8y4.LIZLLL.getValue().intValue();
                    Lazy lazy = DanmakuLineCountResearchAB.LIZ;
                    fFloatValue = DanmakuLineCountResearchAB.LIZ(iIntValue, LongerVideoSizeUtils.isHorizontal(value), zBooleanValue) * f2;
                } else if (c0x8y4.LJFF.getValue().floatValue() > 0.0f) {
                    fFloatValue = c0x8y4.LJFF.getValue().floatValue() * i3;
                } else {
                    fFloatValue = f2;
                }
                float f3 = fFloatValue + f;
                int iIntValue2 = c0x8y2.LIZIZ.getValue().intValue();
                if (f > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return old.copy(iIntValue2, old.textColor, fFloatValue2, old.textStrokeColor, old.textStrokeWidth, old.textLetterSpacing, old.borderWidth, old.borderColor, old.backgroundColor, old.itemMarginStart, f2, f3, z2, old.itemMarginTop, old.itemMarginEnd, old.itemMarginBottom, C848080X8p.LIZIZ(config.LJII.LIZLLL, i, c0x8y2.LJI.getValue().longValue()), old.itemPaddingStart, old.itemPaddingTop, old.itemPaddingEnd, old.itemPaddingBottom, old.itemRadius, old.supportSeamless);
            }
        });
    }
}
