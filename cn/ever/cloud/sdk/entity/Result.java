package cn.ever.cloud.sdk.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class Result<T> {
    public static final Companion Companion = new Companion();
    public final Object value;

    public final Object getValue() {
        return this.value;
    }

    public static final class Failure {
        public final Throwable exception;

        public int hashCode() {
            return this.exception.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failure(");
            sb.append(this.exception);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public Failure(Throwable exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        public boolean equals(Object obj) {
            if ((obj instanceof Failure) && Intrinsics.areEqual(this.exception, ((Failure) obj).exception)) {
                return true;
            }
            return false;
        }
    }

    public final boolean isFailure() {
        return this.value instanceof Failure;
    }

    public final boolean isSuccess() {
        return !(this.value instanceof Failure);
    }

    public final Throwable exceptionOrNull() {
        Object obj = this.value;
        if (obj instanceof Failure) {
            return ((Failure) obj).exception;
        }
        return null;
    }

    public final T getOrNull() {
        if (isFailure()) {
            return null;
        }
        return (T) this.value;
    }

    public String toString() {
        Object obj = this.value;
        if (obj instanceof Failure) {
            return obj.toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success(");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final <T> Result<T> success(T t2) {
            return new Result<>(t2);
        }

        public final <T> Result<T> failure(Throwable exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            return new Result<>(ResultKt.createFailure(exception));
        }
    }

    public Result(Object obj) {
        this.value = obj;
    }
}
