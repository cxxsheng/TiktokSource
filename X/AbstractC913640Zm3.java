package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC913640Zm3 implements InterfaceRunnableC436830Gxq {
    public CallbackRunnable _d_p;
    public final int a;
    public final byte[] b;
    public Bitmap c;
    public final InterfaceC913690Zm8 d;
    public final C913580Zlx e;

    @Override // java.lang.Runnable
    public void run() {
    }

    @Override // X.InterfaceRunnableC436830Gxq
    public final int ao() {
        return this.a;
    }

    public AbstractC913640Zm3(int i, Bitmap bitmap, C913630Zm2 callback, byte[] bArr) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = i;
        this.b = bArr;
        this.c = bitmap;
        this.d = callback;
        this.e = new C913580Zlx();
    }
}
