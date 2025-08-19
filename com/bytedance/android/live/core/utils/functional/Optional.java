package com.bytedance.android.live.core.utils.functional;

import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class Optional<T> {
    public static final Optional<?> LIZIZ = new Optional<>();
    public final T LIZ;

    public Optional() {
    }

    public final boolean LIZIZ() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    public final T LIZ() {
        T t2 = this.LIZ;
        if (t2 != null) {
            return t2;
        }
        throw new NoSuchElementException("No value present");
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        if (t2 != null) {
            return t2.hashCode();
        }
        return 0;
    }

    public final String toString() {
        T t2 = this.LIZ;
        if (t2 != null) {
            return String.format("Optional[%s]", t2);
        }
        return "Optional.empty";
    }

    public static <T> Optional<T> of(T t2) {
        return new Optional<>(t2);
    }

    public Optional(T t2) {
        Objects.requireNonNull(t2);
        this.LIZ = t2;
    }

    public static <T> Optional<T> LIZJ(T t2) {
        if (t2 == null) {
            return (Optional<T>) LIZIZ;
        }
        return of(t2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Optional)) {
            return false;
        }
        T t2 = this.LIZ;
        T t3 = ((Optional) obj).LIZ;
        if (t2 == t3 || (t2 != null && t2.equals(t3))) {
            return true;
        }
        return false;
    }
}
