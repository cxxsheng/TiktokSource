package X;

import android.graphics.drawable.Drawable;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ws0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1801450ws0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RoundedImageView a;
    public final /* synthetic */ C1801440wrz b;

    @Override // java.lang.Runnable
    public final void run() {
        RoundedImageView roundedImageView = this.a;
        C1801440wrz c1801440wrz = this.b;
        roundedImageView.setBorderWidth(c1801440wrz.j);
        roundedImageView.setBorderColor(C1801430wry.LIZLLL(c1801440wrz.g, 0));
        roundedImageView.setCornerRadius(c1801440wrz.k);
        RoundedImageView roundedImageView2 = this.a;
        C1801440wrz c1801440wrz2 = this.b;
        C1801430wry.LIZ(roundedImageView2, c1801440wrz2.a, c1801440wrz2.d, c1801440wrz2.e, new InterfaceC1801480ws3() { // from class: X.0ws2
            @Override // X.InterfaceC1801480ws3
            public final void LIZ(Drawable drawable) {
                this.LIZ.a.setImageDrawable(drawable);
            }
        });
    }

    public RunnableC1801450ws0(RoundedImageView roundedImageView, C1801440wrz c1801440wrz) {
        this.a = roundedImageView;
        this.b = c1801440wrz;
    }
}
