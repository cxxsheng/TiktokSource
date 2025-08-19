package com.bytedance.android.gamecp.business.gamedetail.legacy.viewmodel;

import X.C1603580rir;
import X.C1627510sLS;
import X.C183Q;
import X.C951570alE;
import X.InterfaceC1702506eq;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public abstract class BaseGamePromoteDetailViewModel extends C1627510sLS {
    public static final C1603580rir c;
    public static final /* synthetic */ KProperty<Object>[] d;
    public final C951570alE b = ConstantKt.LIZ(this, new CompositeDisposable(), AFLambdaS390S0000000_32.get$arr$(2));

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rir] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BaseGamePromoteDetailViewModel.class, "compositeDisposable", "getCompositeDisposable()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
        c = new Object() { // from class: X.0rir
        };
    }

    public final void share() {
        C183Q.LIZ(getClass(), this);
        C1603580rir c1603580rir = c;
        Class<?> clazz = getClass();
        c1603580rir.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.bytedance.android.gamecp.broadcast.gamedetail");
        sb.append(clazz.getName());
        C183Q.LIZ(StringBuilderCache.release(sb), this);
    }

    public final boolean Zk1(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return ((CompositeDisposable) ((InterfaceC1702506eq) this.b.LIZ(this, d[0])).getValue()).add(disposable);
    }
}
