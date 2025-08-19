package com.bytedance.android.livesdk.chatroom.helper;

import X.AbstractC1443570nYm;
import X.C1629670sOw;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import android.graphics.Bitmap;
import com.bytedance.live.datacontext.ConstantMemberConfig;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.subjects.MaybeSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LazyConstantNullable<T> extends LazyConstantMember<T> implements InterfaceC1702406ep<T> {
    public MaybeSubject<AbstractC1443570nYm<T>> LJII;
    public Maybe<AbstractC1443570nYm<T>> LJIIIIZZ;

    @Override // X.InterfaceC1702506eq
    public final Maybe<AbstractC1443570nYm<T>> LIZIZ() {
        Maybe<AbstractC1443570nYm<T>> maybe = this.LJIIIIZZ;
        if (maybe == null) {
            C1629670sOw c1629670sOw = C1629670sOw.a;
            Intrinsics.checkNotNullExpressionValue(c1629670sOw, "empty()");
            return c1629670sOw;
        }
        return maybe;
    }

    @Override // X.InterfaceC1702406ep
    public final void LIZ(Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        T t2 = this.LIZIZ;
        if (hasValue()) {
            if (t2 != null) {
                action.invoke(t2);
                return;
            }
            if (this.LJFF) {
                this.LJI++;
                LIZIZ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS886S0100000_2(action, (Function1<? super Bitmap, Unit>) 68), 111));
                return;
            } else {
                Object objLJ = LJ();
                if (objLJ == null) {
                    return;
                }
                action.invoke(objLJ);
                return;
            }
        }
        this.LJI++;
        LIZIZ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS886S0100000_2(action, (Function1<? super Bitmap, Unit>) 69), 111));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyConstantNullable(String name, ConstantMemberConfig<T> config) {
        super(name, config);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        Maybe<AbstractC1443570nYm<T>> maybeCreate = MaybeSubject.create();
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "create()");
        this.LJII = maybeCreate;
        Scheduler scheduler = this.LIZ.LIZJ;
        if (scheduler != null) {
            maybeCreate = maybeCreate.observeOn(scheduler);
            Intrinsics.checkNotNull(maybeCreate);
        }
        this.LJIIIIZZ = maybeCreate;
    }
}
