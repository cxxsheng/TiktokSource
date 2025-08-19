package X;

import android.view.animation.Animation;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.minigame.merge.miniapp.secrecy.ui.SecrecyUIHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;

/* renamed from: X.0JF4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JF4 extends C0JF7 {
    public final /* synthetic */ C0JF1 a;

    public C0JF4(C0JF1 c0jf1) {
        this.a = c0jf1;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JF3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0JF8 c0jf8;
                int iIndexOf;
                SecrecyUIHelper secrecyUIHelper = this.a.a.LIZ;
                int size = ((LinkedList) secrecyUIHelper.c).size() - 1;
                if (size < 0) {
                    c0jf8 = null;
                } else {
                    C0JF8 c0jf82 = secrecyUIHelper.d;
                    if (c0jf82 != null && (iIndexOf = ((LinkedList) secrecyUIHelper.c).indexOf(c0jf82)) >= 0) {
                        c0jf8 = (C0JF8) ((LinkedList) secrecyUIHelper.c).get((iIndexOf + 1) % (size + 1));
                    } else {
                        c0jf8 = (C0JF8) ((LinkedList) secrecyUIHelper.c).get(size);
                    }
                }
                secrecyUIHelper.d = c0jf8;
                secrecyUIHelper.b.LIZIZ(2);
            }
        });
    }
}
