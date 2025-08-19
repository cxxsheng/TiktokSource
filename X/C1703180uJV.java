package X;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0uJV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1703180uJV {
    public Message a;
    public final ImageView b;
    public ViewOnAttachStateChangeListenerC1703190uJW c;
    public InterfaceC579650Mhc d;

    public void LIZIZ() {
        ImageView imageView = this.b;
        if (imageView == null) {
            return;
        }
        C308080Bvf.LIZJ(imageView);
        this.b.setVisibility(8);
    }

    public void LIZ() {
        ImageView imageView = this.b;
        if (imageView == null) {
            return;
        }
        C308080Bvf.LIZJ(imageView);
        this.b.setImageResource(R.drawable.im_ic_warning);
        this.b.setContentDescription(C0FEA.LIZ(R.string.__res_0x7f1112e0));
        this.b.setVisibility(0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0uJW] */
    public C1703180uJV(ImageView imageView) {
        this.b = imageView;
        if (this.c == null) {
            this.c = new View.OnAttachStateChangeListener(this) { // from class: X.0uJW
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    C1730050v0q.LIZ().getClass();
                }
            };
        }
        imageView.removeOnAttachStateChangeListener(this.c);
        imageView.addOnAttachStateChangeListener(this.c);
    }
}
