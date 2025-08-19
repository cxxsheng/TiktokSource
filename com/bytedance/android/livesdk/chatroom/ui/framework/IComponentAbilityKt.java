package com.bytedance.android.livesdk.chatroom.ui.framework;

import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.arch.mvvm.Property;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public final class IComponentAbilityKt {
    public static final Disposable LIZ(Property<LoadState> property, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LJI(property, LoadState.P0_BEGIN, callback);
    }

    public static final Disposable LIZIZ(Property<LoadState> property, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LJI(property, LoadState.P0_END, callback);
    }

    public static final Disposable LIZJ(Property<LoadState> property, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LJI(property, LoadState.P1_BEGIN, callback);
    }

    public static final Disposable LIZLLL(Property<LoadState> property, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LJI(property, LoadState.P2_BEGIN, callback);
    }

    public static final Disposable LJ(Property<LoadState> property, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LJI(property, LoadState.P3_BEGIN, callback);
    }

    public static final Disposable LJFF(Property<LoadState> property, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LJI(property, LoadState.P3_END, callback);
    }

    public static final Disposable LJI(Property<LoadState> property, LoadState loadState, Function0<Unit> function0) {
        if (property.getValue().getValue() >= loadState.getValue()) {
            function0.invoke();
            return null;
        }
        return property.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(new Ref.BooleanRef(), (Ref.BooleanRef) loadState, (LoadState) function0, (Function0<Unit>) 12), 261));
    }
}
