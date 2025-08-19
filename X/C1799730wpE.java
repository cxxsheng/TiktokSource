package X;

import com.bytedance.grecorder.UnityRecorderV2;
import com.bytedance.grecorder.base.api.IRecorderListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wpE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1799730wpE implements IRecorderListener {
    public final /* synthetic */ IRecorderListener LIZ;
    public final /* synthetic */ UnityRecorderV2 LIZIZ;

    @Override // com.bytedance.grecorder.base.api.IRecorderListener
    public final void onResume() {
        this.LIZIZ.LIZLLL.post(new Runnable() { // from class: X.0wpG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IRecorderListener iRecorderListener = this.a.LIZ;
                if (iRecorderListener != null) {
                    iRecorderListener.onResume();
                }
            }
        });
    }

    @Override // com.bytedance.grecorder.base.api.IRecorderListener
    public final void onStart() {
        this.LIZIZ.LIZLLL.post(new Runnable() { // from class: X.0wpF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IRecorderListener iRecorderListener = this.a.LIZ;
                if (iRecorderListener != null) {
                    iRecorderListener.onStart();
                }
            }
        });
    }

    @Override // com.bytedance.grecorder.base.api.IRecorderListener
    public final void onStop() {
        this.LIZIZ.LIZLLL.post(new Runnable() { // from class: X.0wpH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IRecorderListener iRecorderListener = this.a.LIZ;
                if (iRecorderListener != null) {
                    iRecorderListener.onStop();
                }
            }
        });
    }

    public C1799730wpE(UnityRecorderV2 unityRecorderV2, IRecorderListener iRecorderListener) {
        this.LIZIZ = unityRecorderV2;
        this.LIZ = iRecorderListener;
    }

    @Override // com.bytedance.grecorder.base.api.IRecorderListener
    public final void onError(final int i, final String str) {
        this.LIZIZ.LIZLLL.post(new Runnable() { // from class: X.0wpD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IRecorderListener iRecorderListener = this.c.LIZ;
                if (iRecorderListener != null) {
                    iRecorderListener.onError(i, str);
                }
                this.c.LIZIZ.LIZLLL();
            }
        });
    }
}
