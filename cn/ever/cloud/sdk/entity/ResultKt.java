package cn.ever.cloud.sdk.entity;

import cn.ever.cloud.sdk.entity.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ResultKt {
    public static final Object createFailure(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new Result.Failure(exception);
    }

    public static final <T> T getOrThrow(Result<T> getOrThrow) throws Throwable {
        Intrinsics.checkNotNullParameter(getOrThrow, "$this$getOrThrow");
        throwOnFailure(getOrThrow);
        return (T) getOrThrow.getValue();
    }

    public static final void throwOnFailure(Result<?> throwOnFailure) throws Throwable {
        Intrinsics.checkNotNullParameter(throwOnFailure, "$this$throwOnFailure");
        if (!(throwOnFailure.getValue() instanceof Result.Failure)) {
        } else {
            throw ((Result.Failure) throwOnFailure.getValue()).exception;
        }
    }

    public static final <R> Result<R> runCatching(Function0<? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return Result.Companion.success(block.invoke());
        } catch (Throwable th) {
            return Result.Companion.failure(th);
        }
    }

    public static final <R, T extends R> R getOrDefault(Result<T> getOrDefault, R r) {
        Intrinsics.checkNotNullParameter(getOrDefault, "$this$getOrDefault");
        if (getOrDefault.isFailure()) {
            return r;
        }
        return (R) getOrDefault.getValue();
    }

    public static final <R, T extends R> R getOrElse(Result<T> getOrElse, Function1<? super Throwable, ? extends R> onFailure) {
        Intrinsics.checkNotNullParameter(getOrElse, "$this$getOrElse");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Throwable thExceptionOrNull = getOrElse.exceptionOrNull();
        if (thExceptionOrNull == null) {
            return (R) getOrElse.getValue();
        }
        return onFailure.invoke(thExceptionOrNull);
    }

    public static final <T> Result<T> onFailure(Result<T> onFailure, Function1<? super Throwable, Unit> action) {
        Intrinsics.checkNotNullParameter(onFailure, "$this$onFailure");
        Intrinsics.checkNotNullParameter(action, "action");
        Throwable thExceptionOrNull = onFailure.exceptionOrNull();
        if (thExceptionOrNull != null) {
            action.invoke(thExceptionOrNull);
        }
        return onFailure;
    }

    public static final <T> Result<T> onSuccess(Result<T> onSuccess, Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(onSuccess, "$this$onSuccess");
        Intrinsics.checkNotNullParameter(action, "action");
        if (onSuccess.isSuccess()) {
            action.invoke((Object) onSuccess.getValue());
        }
        return onSuccess;
    }

    public static final <T, R> Result<R> runCatching(T t2, Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return Result.Companion.success(block.invoke(t2));
        } catch (Throwable th) {
            return Result.Companion.failure(th);
        }
    }

    public static final <R, T> Result<R> map(Result<T> map, Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (map.isSuccess()) {
            return Result.Companion.success(transform.invoke((Object) map.getValue()));
        }
        return new Result<>(map.getValue());
    }

    public static final <R, T> Result<R> mapCatching(Result<T> mapCatching, Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(mapCatching, "$this$mapCatching");
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (mapCatching.isSuccess()) {
            try {
                return Result.Companion.success(transform.invoke((Object) mapCatching.getValue()));
            } catch (Throwable th) {
                return Result.Companion.failure(th);
            }
        }
        return new Result<>(mapCatching.getValue());
    }

    public static final <R, T> R fold(Result<T> fold, Function1<? super T, ? extends R> onSuccess, Function1<? super Throwable, ? extends R> onFailure) {
        Intrinsics.checkNotNullParameter(fold, "$this$fold");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Throwable thExceptionOrNull = fold.exceptionOrNull();
        if (thExceptionOrNull == null) {
            return onSuccess.invoke((Object) fold.getValue());
        }
        return onFailure.invoke(thExceptionOrNull);
    }
}
