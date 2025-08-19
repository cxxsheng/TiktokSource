package X;

import android.graphics.Matrix;
import android.widget.ImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC839760WqB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ImageView a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public RunnableC839760WqB(SmartImageView smartImageView, int i, int i2, int i3) {
        this.a = smartImageView;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float height = this.a.getHeight() / this.b;
        Matrix matrix = new Matrix();
        matrix.setScale(height, height);
        matrix.postTranslate(-((this.c * height) - this.d), 0.0f);
        this.a.setImageMatrix(matrix);
    }
}
