package com.bytedance.android.livesdk.chatroom.helper;

import X.AbstractC1443570nYm;
import X.C1579790r6U;
import X.InterfaceC1702506eq;
import Y.AActionS592S0100000_32;
import com.bytedance.live.datacontext.ConstantMemberConfig;
import io.reactivex.subjects.MaybeSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class LazyConstantMember<T> implements InterfaceC1702506eq<T> {
    public final ConstantMemberConfig<T> LIZ;
    public T LIZIZ;
    public final AtomicBoolean LIZJ;
    public boolean LIZLLL;
    public Function0<? extends T> LJ;
    public boolean LJFF;
    public int LJI;

    @Override // X.InterfaceC1702506eq
    public final T getValue() {
        return LJ();
    }

    @Override // X.InterfaceC1702506eq
    public final boolean hasValue() {
        return this.LIZJ.get();
    }

    public final T LJ() {
        int i;
        if (hasValue()) {
            T t2 = this.LIZIZ;
            if (t2 == null && !this.LJFF) {
                Function0<? extends T> function0 = this.LJ;
                if (function0 != null) {
                    this.LJFF = true;
                    T tInvoke = function0.invoke();
                    this.LIZIZ = tInvoke;
                    this.LJFF = false;
                    if (tInvoke != null && (i = this.LJI) > 0) {
                        this.LJI = i - 1;
                        MaybeSubject<AbstractC1443570nYm<T>> maybeSubject = ((LazyConstantNullable) this).LJII;
                        if (maybeSubject != null) {
                            maybeSubject.onSuccess(C1579790r6U.LIZ(tInvoke));
                        }
                    }
                    return tInvoke;
                }
                return null;
            }
            return t2;
        }
        return this.LIZ.LIZLLL.invoke();
    }

    @Override // X.InterfaceC1702506eq
    public final boolean LIZLLL(T t2) {
        return LIZJ(new ALambdaS854S0100000_23(t2, 9));
    }

    @Override // X.InterfaceC1702506eq
    public final boolean LIZJ(Function0<? extends T> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        if (!this.LIZLLL || !this.LIZJ.compareAndSet(false, true)) {
            return false;
        }
        this.LJ = creator;
        if (this.LJI > 0) {
            LJ();
        }
        return true;
    }

    public LazyConstantMember(String name, ConstantMemberConfig<T> config) throws Throwable {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZJ = new AtomicBoolean(false);
        this.LIZLLL = true;
        config.LIZ.subscribe(new AActionS592S0100000_32(this, 10));
    }
}
