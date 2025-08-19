package com.bytedance.android.anniex.lite.flow.web;

import X.AbstractC1527950pks;
import X.C1525890phY;
import X.C1528010pky;
import X.C1528140plB;
import X.InterfaceC1526250pi8;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import java.lang.ref.WeakReference;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes26.dex */
public final class AnnieXWebDispatchManager extends AbstractC1527950pks implements InterfaceC1526250pi8 {
    public final C1528140plB LJI;
    public WeakReference<AnnieXWebKit> LJII;

    @Override // X.InterfaceC1526270piA
    public final void onRelease() {
        LIZIZ();
    }

    @Override // X.AbstractC1527950pks
    public final void LIZIZ() {
        super.LIZIZ();
        WeakReference<AnnieXWebKit> weakReference = this.LJII;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    @Override // X.InterfaceC1526250pi8
    public final void m0() {
        if (IConditionCallKt.enableAnniexFlowCancelFix()) {
            CoroutineScopeKt.cancel$default(this.LIZLLL, null, 1, null);
        }
    }

    @Override // X.InterfaceC1526250pi8
    public final AnnieXWebKit o0() {
        WeakReference<AnnieXWebKit> weakReference = this.LJII;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @DebugMetadata(c = "com.bytedance.android.anniex.lite.flow.web.AnnieXWebDispatchManager$1", f = "AnnieXWebDispatchManager.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.anniex.lite.flow.web.AnnieXWebDispatchManager$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnnieXWebDispatchManager.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow stateFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                final AnnieXWebDispatchManager annieXWebDispatchManager = AnnieXWebDispatchManager.this;
                C1528140plB c1528140plB = annieXWebDispatchManager.LJI;
                if (c1528140plB != null && (stateFlow = c1528140plB.LJI) != null) {
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0LRi
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            annieXWebDispatchManager.LJII = new WeakReference<>(obj2);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXWebDispatchManager(String bid, String sessionId) {
        C1528140plB c1528140plB;
        super(bid, sessionId);
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C1528010pky c1528010pky = this.LJ;
        if (c1528010pky != null) {
            c1528140plB = (C1528140plB) c1528010pky.LIZ(C1528140plB.class);
        } else {
            c1528140plB = null;
        }
        this.LJI = c1528140plB;
        BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // X.InterfaceC1526250pi8
    public final AnnieXWebModel n0(Uri schema, String bid, String sessionId) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return C1525890phY.LIZJ(schema, bid, sessionId);
    }
}
