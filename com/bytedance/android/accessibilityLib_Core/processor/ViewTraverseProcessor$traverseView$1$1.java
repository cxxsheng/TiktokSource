package com.bytedance.android.accessibilityLib_Core.processor;

import O.O;
import X.C563370LwS;
import X.C563420LwX;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Core.processor.TraverseFromType;
import com.bytedance.android.accessibilityLib_Core.processor.ViewTraverseProcessor;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS117S0101000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.accessibilityLib_Core.processor.ViewTraverseProcessor$traverseView$1$1", f = "ViewTraverseProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ViewTraverseProcessor$traverseView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $resource;
    public final /* synthetic */ TraverseFromType $traverseFromType;
    public final /* synthetic */ WeakReference<View> $weakRefRoot;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTraverseProcessor$traverseView$1$1(WeakReference<View> weakReference, TraverseFromType traverseFromType, int i, Continuation<? super ViewTraverseProcessor$traverseView$1$1> continuation) {
        super(2, continuation);
        this.$weakRefRoot = weakReference;
        this.$traverseFromType = traverseFromType;
        this.$resource = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ViewTraverseProcessor$traverseView$1$1(this.$weakRefRoot, this.$traverseFromType, this.$resource, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View view;
        ViewTreeObserver viewTreeObserver;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            View view2 = this.$weakRefRoot.get();
            if (view2 == null) {
                return Unit.INSTANCE;
            }
            if (!view2.isAttachedToWindow()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(view2);
                sb.append(" don't attached window again ,return ");
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
            WeakHashMap<View, WeakHashMap<View, Boolean>> weakHashMap = ViewTraverseProcessor.LIZLLL;
            WeakHashMap<View, Boolean> weakHashMap2 = weakHashMap.get(view2);
            if (weakHashMap2 == null) {
                weakHashMap2 = new WeakHashMap<>();
            }
            int i = this.$resource;
            TraverseFromType traverseFromType = this.$traverseFromType;
            synchronized (weakHashMap2) {
                AccessibilityCommonToolExtKt.LIZIZ(view2, new ALambdaS486S0200000_13(traverseFromType, (TraverseFromType) weakHashMap2, (WeakHashMap<View, Boolean>) 4), new ALambdaS117S0101000_13(weakHashMap2, (WeakHashMap<View, Boolean>) i, 0));
            }
            synchronized (weakHashMap) {
                weakHashMap.put(view2, weakHashMap2);
            }
            final WeakReference<View> weakReference = this.$weakRefRoot;
            try {
                if (C563420LwX.LIZ(this.$traverseFromType) && C563370LwS.LIZJ && (view = weakReference.get()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0LwT
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            try {
                                View view3 = weakReference.get();
                                if (view3 == null || !view3.isAttachedToWindow()) {
                                    return;
                                }
                                Lazy lazy = ViewTraverseProcessor.LIZ;
                                ViewTraverseProcessor.LIZIZ(view3, C563480Lwd.LIZ(view3), TraverseFromType.ActivityGlobalLayoutChange);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.acc.pro13.ViewTraverseProcessor$addGlobalLayoutListenerIfNeed$1$1", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                                AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
                            }
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.acc.pro13.vie18", "agllaylisifnee", "java/lang/Exception", ProfileManager.VERSION);
                AccessibilityCommonToolExtKt.LJ("Try exception occur " + e.getMessage());
                AccessibilityCommonToolExtKt.LJ("addGlobalLayoutListenerIfNeed func error");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
