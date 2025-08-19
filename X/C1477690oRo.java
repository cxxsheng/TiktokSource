package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477690oRo implements Disposable {
    public final AbstractC1633080sUR<InterfaceC644720PAl> a;
    public boolean b;
    public ByteBuffer c;
    public final int d;
    public long e;
    public int f;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (!this.b) {
            ByteBuffer byteBuffer = this.c;
            if (byteBuffer != null) {
                byteBuffer.clear();
            }
            this.c = null;
            this.a.onComplete();
            this.b = true;
        }
    }

    public C1477690oRo(PublishSubject frameSink) {
        Intrinsics.checkNotNullParameter(frameSink, "frameSink");
        this.a = frameSink;
        this.d = 1000;
        this.e = System.currentTimeMillis();
    }
}
