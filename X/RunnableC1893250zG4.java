package X;

import com.ss.android.ugc.aweme.im.sdk.utils.ImageSaveHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0zG4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1893250zG4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ImageSaveHelper.SaveImageListener a;
    public final /* synthetic */ C1893270zG6 b;

    @Override // java.lang.Runnable
    public final void run() {
        ImageSaveHelper.SaveImageListener saveImageListener = this.a;
        if (saveImageListener != null) {
            saveImageListener.onSaveSuccess();
            ImageSaveHelper.LIZJ(this.b);
        }
    }

    public RunnableC1893250zG4(ImageSaveHelper.SaveImageListener saveImageListener, C1893270zG6 c1893270zG6) {
        this.a = saveImageListener;
        this.b = c1893270zG6;
    }
}
