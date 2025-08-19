package com.bytedance.android.live.broadcast.preview;

import X.C1606420rnR;
import X.C1606450rnU;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes16.dex */
public final class StartLiveEventViewModel extends PreviewDataContext {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(310));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(16));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(315));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(314));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(312));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(313));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(309));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(311));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5613m = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(317));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(316));
    public final C951570alE o = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE p = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));

    public final NextLiveData<Integer> al1() {
        return (NextLiveData) this.e.getValue();
    }

    public final NextLiveData<Integer> bl1() {
        return (NextLiveData) this.l.getValue();
    }

    public final NextLiveData<Integer> cl1() {
        return (NextLiveData) this.h.getValue();
    }

    public final NextLiveData<Boolean> dl1() {
        return (NextLiveData) this.f5613m.getValue();
    }

    public final InterfaceC1162204Zt<Boolean> el1() {
        return (InterfaceC1162204Zt) this.p.LIZ(this, q[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StartLiveEventViewModel.class, "clickStartLiveBtn", "getClickStartLiveBtn()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StartLiveEventViewModel.class, "widgetLoadCompleted", "getWidgetLoadCompleted()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }
}
