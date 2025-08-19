package X;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView;
import java.lang.ref.WeakReference;

/* renamed from: X.0Mha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C579630Mha {
    public Message a;
    public final ImageView b;
    public final View c;
    public C579620MhZ d;
    public final CircleProgressView e;
    public ViewOnAttachStateChangeListenerC579640Mhb f;
    public InterfaceC579650Mhc g;

    public final void LJ() {
        if (this.a != null) {
            C1744370vNw.LJII().LJIIIZ(this.a);
        }
    }

    public void LIZIZ() {
        LIZLLL();
        ImageView imageView = this.b;
        if (imageView != null) {
            C308080Bvf.LIZJ(imageView);
            this.b.setVisibility(8);
        }
    }

    public final void LIZLLL() {
        C1744370vNw.LJII().LJIIIZ(this.a);
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.0MhZ] */
    public void LIZJ() {
        Message message = this.a;
        if (message == null) {
            return;
        }
        int msgStatus = message.getMsgStatus();
        if (msgStatus != 0) {
            if (msgStatus != 1) {
                if (msgStatus != 2) {
                    if (msgStatus != 3) {
                        if (msgStatus != 5) {
                            return;
                        }
                    } else {
                        LIZLLL();
                        this.e.setVisibility(8);
                        ImageView imageView = this.b;
                        if (imageView != null) {
                            C308080Bvf.LIZJ(imageView);
                            this.b.setVisibility(0);
                        }
                        InterfaceC579650Mhc interfaceC579650Mhc = this.g;
                        if (interfaceC579650Mhc == null) {
                            return;
                        }
                        interfaceC579650Mhc.LIZ(this.a);
                        return;
                    }
                }
                LIZIZ();
                InterfaceC579650Mhc interfaceC579650Mhc2 = this.g;
                if (interfaceC579650Mhc2 == null) {
                    return;
                }
                interfaceC579650Mhc2.LIZJ(this.a);
                return;
            }
            LIZLLL();
            this.e.setProgress(0.75d);
            InterfaceC579650Mhc interfaceC579650Mhc3 = this.g;
            if (interfaceC579650Mhc3 == null) {
                return;
            }
            interfaceC579650Mhc3.LIZIZ(this.a);
            return;
        }
        this.e.setVisibility(0);
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
        }
        this.e.setProgress(0.05d);
        if (this.d == null) {
            final CircleProgressView circleProgressView = this.e;
            this.d = new InterfaceC558330LoK(circleProgressView) { // from class: X.0MhZ
                public final WeakReference<CircleProgressView> a;

                {
                    this.a = new WeakReference<>(circleProgressView);
                }

                @Override // X.InterfaceC558370LoO
                public final void LIZIZ(double d) {
                    CircleProgressView circleProgressView2 = this.a.get();
                    if (circleProgressView2 != null) {
                        circleProgressView2.setProgress((d * 0.7d) + 0.05d);
                    }
                }

                @Override // X.InterfaceC558370LoO
                public final void LIZJ(C558620Lon c558620Lon) {
                    CircleProgressView circleProgressView2 = this.a.get();
                    if (circleProgressView2 != null) {
                        circleProgressView2.setProgress(0.05d);
                    }
                }

                @Override // X.InterfaceC558330LoK
                public final void LJIILL(UrlModel urlModel, String str, boolean z) {
                    CircleProgressView circleProgressView2 = this.a.get();
                    if (circleProgressView2 != null) {
                        circleProgressView2.setProgress(0.75d);
                    }
                }
            };
        }
        C1744370vNw.LJII().LJ(this.a, this.d);
        InterfaceC579650Mhc interfaceC579650Mhc4 = this.g;
        if (interfaceC579650Mhc4 == null) {
            return;
        }
        interfaceC579650Mhc4.LIZIZ(this.a);
    }

    public final void LIZ(Message message) {
        this.a = message;
        LIZJ();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Mhb] */
    public C579630Mha(View view, ImageView imageView, CircleProgressView circleProgressView) {
        this.e = circleProgressView;
        this.b = imageView;
        if (this.f == null) {
            this.f = new View.OnAttachStateChangeListener() { // from class: X.0Mhb
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                    this.a.LIZJ();
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                    C1744370vNw.LJII().LJIIIZ(this.a.a);
                }
            };
        }
        circleProgressView.removeOnAttachStateChangeListener(this.f);
        circleProgressView.addOnAttachStateChangeListener(this.f);
        this.c = view;
    }
}
