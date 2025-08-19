package com.bytedance.android.live.core.utils.rxutils.autodispose;

/* loaded from: classes27.dex */
public final class ExceptionHelper {
    public static final Throwable LIZ = new Termination();

    public static final class Termination extends Throwable {
        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }

        public Termination() {
            super("No further exceptions");
        }
    }
}
