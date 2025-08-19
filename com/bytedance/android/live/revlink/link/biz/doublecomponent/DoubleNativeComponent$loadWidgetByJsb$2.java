package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.AbstractC20969316uu;
import X.C170P;
import X.C17MI;
import X.C20969116us;
import X.C21223317um;
import X.InterfaceC1641530si4;
import Y.AObjectS332S0100000_43;
import android.net.Uri;
import com.bytedance.android.live.revlink.scopeui.LynxBizType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleNativeComponent$loadWidgetByJsb$2 extends FunctionReferenceImpl implements Function3<AbstractC20969316uu<C20969116us>, Uri, Function1<? super InterfaceC1641530si4, ? extends Unit>, C17MI> {
    public DoubleNativeComponent$loadWidgetByJsb$2(Object obj) {
        super(3, obj, BreakThroughUIOperationImpl.class, "createCardFunc", "createCardFunc(Lcom/bytedance/android/live/revenue/platform/hybrid/api/HybridCardType;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;)Lcom/bytedance/android/live/revenue/platform/hybrid/api/ui/IHybridCard;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ C17MI invoke(AbstractC20969316uu<C20969116us> abstractC20969316uu, Uri uri, Function1<? super InterfaceC1641530si4, ? extends Unit> function1) {
        return invoke2(abstractC20969316uu, uri, (Function1<? super InterfaceC1641530si4, Unit>) function1);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final C17MI invoke2(AbstractC20969316uu<C20969116us> p0, Uri uri, Function1<? super InterfaceC1641530si4, Unit> function1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        BreakThroughUIOperationImpl breakThroughUIOperationImpl = (BreakThroughUIOperationImpl) this.receiver;
        breakThroughUIOperationImpl.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BreakThroughUIOperationImpl createCardFunc with url: ");
        sb.append(uri);
        C21223317um.LIZJ(4, "DoubleNativeComponent", StringBuilderCache.release(sb), null);
        breakThroughUIOperationImpl.LJIIJJI();
        breakThroughUIOperationImpl.b = breakThroughUIOperationImpl.a.n0().LIZJ(LynxBizType.BreakThrough, C170P.LIZIZ, uri, new AObjectS332S0100000_43((Function1) function1, 354));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BreakThroughUIOperationImpl createCardFunc with card: ");
        sb2.append(breakThroughUIOperationImpl.b);
        C21223317um.LIZJ(4, "DoubleNativeComponent", StringBuilderCache.release(sb2), null);
        return breakThroughUIOperationImpl.b;
    }
}
