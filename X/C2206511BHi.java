package X;

import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1BHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206511BHi {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public final C2206531BHk LIZJ;
    public AbstractC2206581BHp LIZLLL = C2206601BHr.LIZ;
    public long LJ = -1;

    public final void LIZ() {
        MutableLiveData<AbstractC2206581BHp> mutableLiveData;
        C2206601BHr c2206601BHr = C2206601BHr.LIZ;
        this.LIZLLL = c2206601BHr;
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
            viewGroup.setScaleX(1.0f);
            viewGroup.setScaleY(1.0f);
            ViewExtensionsKt.LJIIIIZZ(viewGroup);
        }
        ViewGroup viewGroup2 = this.LIZIZ;
        if (viewGroup2 != null) {
            ViewExtensionsKt.makeGone(viewGroup2);
        }
        C2206531BHk c2206531BHk = this.LIZJ;
        if (c2206531BHk != null && (mutableLiveData = c2206531BHk.d) != null) {
            IMExtKt.setValueSafely(mutableLiveData, c2206601BHr);
        }
    }

    public final void LIZJ() {
        MutableLiveData<AbstractC2206581BHp> mutableLiveData;
        C2206611BHs c2206611BHs = C2206611BHs.LIZ;
        this.LIZLLL = c2206611BHs;
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
            viewGroup.setScaleX(1.0f);
            viewGroup.setScaleY(1.0f);
            ViewExtensionsKt.LJIIIIZZ(viewGroup);
        }
        ViewGroup viewGroup2 = this.LIZ;
        if (viewGroup2 != null) {
            ViewExtensionsKt.makeGone(viewGroup2);
        }
        C2206531BHk c2206531BHk = this.LIZJ;
        if (c2206531BHk != null && (mutableLiveData = c2206531BHk.d) != null) {
            IMExtKt.setValueSafely(mutableLiveData, c2206611BHs);
        }
    }

    public final void LIZIZ(final ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (viewGroup2 != null) {
            viewGroup2.setPivotX(viewGroup2.getWidth() / 2.0f);
            viewGroup2.setPivotY(viewGroup2.getHeight() / 2.0f);
            ViewExtensionsKt.LJIIIIZZ(viewGroup2);
            viewGroup2.setAlpha(0.0f);
            viewGroup2.setScaleX(0.53f);
            viewGroup2.setScaleY(0.53f);
            viewGroup2.animate().cancel();
            viewGroup2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(150L).setInterpolator(new InterpolatorC699100RNp(0.33d, 1.0d, 0.68d, 1.0d)).start();
        }
        if (viewGroup != null) {
            viewGroup.setPivotX(viewGroup.getWidth() / 2.0f);
            viewGroup.setPivotY(viewGroup.getHeight() / 2.0f);
            ViewExtensionsKt.LJIIIIZZ(viewGroup);
            viewGroup.setAlpha(1.0f);
            viewGroup.setScaleX(1.0f);
            viewGroup.setScaleY(1.0f);
            viewGroup.animate().cancel();
            viewGroup.animate().scaleX(0.53f).scaleY(0.53f).alpha(0.0f).setDuration(150L).setInterpolator(new InterpolatorC699100RNp(0.33d, 1.0d, 0.68d, 1.0d)).withEndAction(new Runnable() { // from class: X.085s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.makeGone(viewGroup);
                }
            }).start();
        }
        this.LJ = System.currentTimeMillis();
    }

    public C2206511BHi(ViewGroup viewGroup, ViewGroup viewGroup2, C2206531BHk c2206531BHk) {
        this.LIZ = viewGroup;
        this.LIZIZ = viewGroup2;
        this.LIZJ = c2206531BHk;
    }
}
