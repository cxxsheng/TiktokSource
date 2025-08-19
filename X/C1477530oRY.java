package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477530oRY implements Disposable {
    public final AbstractC1633080sUR<InterfaceC644720PAl> a;
    public boolean b;
    public boolean c;
    public boolean d;
    public ByteBuffer e;
    public final int f;
    public long g;
    public int h;
    public int i;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (!this.b) {
            ByteBuffer byteBuffer = this.e;
            if (byteBuffer != null) {
                byteBuffer.clear();
            }
            this.e = null;
            this.a.onComplete();
            this.b = true;
        }
    }

    public C1477530oRY(PublishSubject frameSink) {
        Intrinsics.checkNotNullParameter(frameSink, "frameSink");
        this.a = frameSink;
        this.d = true;
        this.f = 1000;
        this.g = System.currentTimeMillis();
    }
}
