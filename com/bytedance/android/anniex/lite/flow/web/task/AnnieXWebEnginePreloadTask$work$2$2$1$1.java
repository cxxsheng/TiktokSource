package com.bytedance.android.anniex.lite.flow.web.task;

import X.C1525890phY;
import X.C1528080pl5;
import X.C1528140plB;
import X.C1G0C;
import android.app.Application;
import android.content.Context;
import android.util.LruCache;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.anniex.web.api.AnnieXWebApi;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import java.util.Map;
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

@DebugMetadata(c = "com.bytedance.android.anniex.lite.flow.web.task.AnnieXWebEnginePreloadTask$work$2$2$1$1", f = "AnnieXWebEnginePreloadTask.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class AnnieXWebEnginePreloadTask$work$2$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AnnieXWebModel $_annieWebXModel;
    public final /* synthetic */ Application $context;
    public final /* synthetic */ C1528140plB $loadStateModel;
    public int label;
    public final /* synthetic */ C1528080pl5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXWebEnginePreloadTask$work$2$2$1$1(Application application, C1528080pl5 c1528080pl5, AnnieXWebModel annieXWebModel, C1528140plB c1528140plB, Continuation<? super AnnieXWebEnginePreloadTask$work$2$2$1$1> continuation) {
        super(2, continuation);
        this.$context = application;
        this.this$0 = c1528080pl5;
        this.$_annieWebXModel = annieXWebModel;
        this.$loadStateModel = c1528140plB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnieXWebEnginePreloadTask$work$2$2$1$1(this.$context, this.this$0, this.$_annieWebXModel, this.$loadStateModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context context;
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
            LruCache<String, AnnieXWebModel> lruCache = C1525890phY.LIZ;
            Application context2 = this.$context;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.content.Context");
            String bid = this.this$0.LIZ.LIZIZ;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(bid, "bid");
            AnnieXWebKit annieXWebKitCreateWebView = AnnieXWebApi.INSTANCE.createWebView(context2, bid);
            Map<String, Object> globalProps = this.$_annieWebXModel.getGlobalProps();
            if (globalProps != null) {
                globalProps.put("isFromEngine", Boxing.boxBoolean(true));
            }
            if (IConditionCallKt.enableFlowPageContextFix()) {
                SSWebView webView = annieXWebKitCreateWebView.getWebView();
                if (webView == null || (context = webView.getContext()) == null) {
                    return Unit.INSTANCE;
                }
            } else {
                context = this.$context;
            }
            annieXWebKitCreateWebView.loadUri(context, new C1G0C(this.$_annieWebXModel.b), this.$_annieWebXModel, new ContextProviderFactory());
            C1528140plB c1528140plB = this.$loadStateModel;
            this.label = 1;
            Object objEmit = c1528140plB.LJFF.emit(annieXWebKitCreateWebView, this);
            if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objEmit = Unit.INSTANCE;
            }
            if (objEmit == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
