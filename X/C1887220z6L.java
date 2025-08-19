package X;

import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0z6L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887220z6L extends AbstractC1887260z6P {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1887210z6K b;

    @Override // java.lang.Runnable
    public void run() {
        CloseableReference<CloseableImage> closeableReference;
        int i;
        synchronized (this.b) {
            C1887210z6K c1887210z6K = this.b;
            closeableReference = c1887210z6K.mSourceImageRef;
            i = c1887210z6K.mStatus;
            c1887210z6K.mSourceImageRef = null;
            c1887210z6K.mIsDirty = false;
        }
        if (CloseableReference.isValid(closeableReference)) {
            try {
                this.b.doPostprocessing(closeableReference, i);
            } finally {
                CloseableReference.closeSafely(closeableReference);
            }
        }
        this.b.clearRunningAndStartIfDirty();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1887220z6L(C1887210z6K c1887210z6K, int i) {
        super(i);
        this.b = c1887210z6K;
    }
}
