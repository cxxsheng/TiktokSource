package com.bytedance.android.live.broadcast.preview.base;

import X.C1627510sLS;
import X.C183Q;
import X.C302980BnR;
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

/* loaded from: classes52.dex */
public abstract class PreviewDataContext extends C1627510sLS {
    public static final C302980BnR c;
    public static final /* synthetic */ KProperty<Object>[] d;
    public final C951570alE b = ConstantKt.LIZ(this, new CompositeDisposable(), AFLambdaS390S0000000_32.get$arr$(19));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewDataContext.class, "compositeDisposable", "getCompositeDisposable()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
        c = new C302980BnR();
    }

    public final void share() {
        C183Q.LIZ(getClass(), this);
        C302980BnR c302980BnR = c;
        Class<?> clazz = getClass();
        c302980BnR.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.bytedance.android.live.broadcast.preview.base");
        sb.append(clazz.getName());
        C183Q.LIZ(StringBuilderCache.release(sb), this);
    }

    public final boolean Zk1(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return ((CompositeDisposable) ((InterfaceC1702506eq) this.b.LIZ(this, d[0])).getValue()).add(disposable);
    }
}
