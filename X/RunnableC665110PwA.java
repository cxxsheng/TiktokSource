package X;

import android.graphics.Path;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ui.ClipImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0PwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC665110PwA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ List<Integer> a;
    public final /* synthetic */ C664730PvY b;

    public RunnableC665110PwA(List<Integer> list, C664730PvY c664730PvY) {
        this.a = list;
        this.b = c664730PvY;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ClipImageView clipImageView;
        Path path;
        ClipImageView clipImageView2;
        Path mClipPath;
        if (C311760C3v.LIZ(this.a)) {
            HSImageView hSImageView = this.b.f;
            if ((hSImageView instanceof ClipImageView) && (clipImageView2 = (ClipImageView) hSImageView) != null && (mClipPath = clipImageView2.getMClipPath()) != null) {
                mClipPath.reset();
                return;
            }
            return;
        }
        List<Integer> list = this.a;
        if (list == null) {
            return;
        }
        C664730PvY c664730PvY = this.b;
        Path path2 = new Path();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            C666690Pyi c666690Pyi = c664730PvY.v;
            if (c666690Pyi != null) {
                path = c666690Pyi.LIZ(0.0f, 0.0f, iIntValue);
            } else {
                path = new Path();
            }
            path2.addPath(path);
        }
        HSImageView hSImageView2 = c664730PvY.f;
        if (!(hSImageView2 instanceof ClipImageView) || (clipImageView = (ClipImageView) hSImageView2) == null) {
            return;
        }
        clipImageView.setMClipPath(path2);
    }
}
