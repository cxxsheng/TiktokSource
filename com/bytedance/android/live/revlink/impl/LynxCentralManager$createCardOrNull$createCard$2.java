package com.bytedance.android.live.revlink.impl;

import X.C17AI;
import X.C17MI;
import X.InterfaceC1641530si4;
import android.content.Context;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public /* synthetic */ class LynxCentralManager$createCardOrNull$createCard$2 extends FunctionReferenceImpl implements Function3<Context, Uri, Function1<? super InterfaceC1641530si4, ? extends Unit>, C17MI> {
    public LynxCentralManager$createCardOrNull$createCard$2(Object obj) {
        super(3, obj, C17AI.class, "createCardOrNull", "createCardOrNull(Landroid/content/Context;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;)Lcom/bytedance/android/live/revenue/platform/hybrid/api/ui/IHybridCard;", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final C17MI invoke2(Context p0, Uri uri, Function1<? super InterfaceC1641530si4, Unit> function1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C17AI) this.receiver).bD(p0, uri, function1);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ C17MI invoke(Context context, Uri uri, Function1<? super InterfaceC1641530si4, ? extends Unit> function1) {
        return invoke2(context, uri, (Function1<? super InterfaceC1641530si4, Unit>) function1);
    }
}
