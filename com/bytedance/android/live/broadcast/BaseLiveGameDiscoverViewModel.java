package com.bytedance.android.live.broadcast;

import X.C1479910oVO;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1702506eq;
import com.bytedance.live.datacontext.ConstantKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public abstract class BaseLiveGameDiscoverViewModel extends C1627510sLS {
    public static final C1479910oVO c;
    public static final /* synthetic */ KProperty<Object>[] d;
    public final C951570alE b = ConstantKt.LIZ(this, new CompositeDisposable(), AFLambdaS390S0000000_32.get$arr$(16));

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0oVO] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BaseLiveGameDiscoverViewModel.class, "compositeDisposable", "getCompositeDisposable()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
        c = new Object() { // from class: X.0oVO
        };
    }

    public final boolean Zk1(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return ((CompositeDisposable) ((InterfaceC1702506eq) this.b.LIZ(this, d[0])).getValue()).add(disposable);
    }
}
