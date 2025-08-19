package com.bytedance.android.accessibilityLib_Core.processor;

import O.O;
import android.view.View;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.WeakHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.accessibilityLib_Core.processor.ViewTraverseProcessor$rootViewOut$1", f = "ViewTraverseProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ViewTraverseProcessor$rootViewOut$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    public final /* synthetic */ View $activityRootView;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTraverseProcessor$rootViewOut$1(View view, Continuation<? super ViewTraverseProcessor$rootViewOut$1> continuation) {
        super(2, continuation);
        this.$activityRootView = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ViewTraverseProcessor$rootViewOut$1(this.$activityRootView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, (Continuation<Object>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WeakHashMap<View, Boolean> weakHashMapRemove;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            View view = this.$activityRootView;
            try {
                WeakHashMap<View, WeakHashMap<View, Boolean>> weakHashMap = ViewTraverseProcessor.LIZLLL;
                WeakHashMap<View, Boolean> weakHashMap2 = weakHashMap.get(view);
                if (weakHashMap2 != null) {
                    synchronized (weakHashMap2) {
                        weakHashMap2.clear();
                    }
                }
                synchronized (weakHashMap) {
                    weakHashMapRemove = weakHashMap.remove(view);
                }
                return weakHashMapRemove;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.acc.pro13.ViewTraverseProcessor$rootViewOut$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
