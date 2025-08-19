package androidx.compose.runtime;

/* loaded from: classes54.dex */
public final class ComposeRuntimeError extends IllegalStateException {
    public static final int $stable = 0;
    public final String message;

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public ComposeRuntimeError(String str) {
        this.message = str;
    }
}
