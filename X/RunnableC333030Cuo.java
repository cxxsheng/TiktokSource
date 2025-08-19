package X;

import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.NextVideoIndicator;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cuo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC333030Cuo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NextVideoIndicator a;
    public final /* synthetic */ GalleryContext b;
    public final /* synthetic */ int c;

    public RunnableC333030Cuo(NextVideoIndicator nextVideoIndicator, GalleryContext galleryContext, int i) {
        this.a = nextVideoIndicator;
        this.b = galleryContext;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        this.a.f = null;
        List<C332790CuQ> list = this.b.LIZIZ;
        if (list != null) {
            int i = this.c;
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C332790CuQ tab = (C332790CuQ) next;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    int i2 = tab.LIZ;
                    if (i2 <= i && i < i2 + tab.LIZIZ) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C332790CuQ c332790CuQ = (C332790CuQ) next;
            if (c332790CuQ != null) {
                int i3 = this.c;
                NextVideoIndicator nextVideoIndicator = this.a;
                nextVideoIndicator.setVideoLabel(C332800CuR.LIZ(c332790CuQ.LIZ(i3)));
                nextVideoIndicator.c.setVisibility(0);
                nextVideoIndicator.c.setAlpha(0.0f);
                nextVideoIndicator.c.animate().alpha(1.0f).setDuration(300L).setListener(null).start();
                Lazy lazy = UIUtils.LIZ;
                QmiHandler.removeCallbacks2(UIUtils.LIZIZ(), nextVideoIndicator.e);
                UIUtils.LIZIZ().postDelayed(nextVideoIndicator.e, PageSessionHandleDelay.DEFAULT);
            }
        }
        this.a.b.add(Integer.valueOf(this.c));
    }
}
