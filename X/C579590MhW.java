package X;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView;
import java.lang.ref.WeakReference;

/* renamed from: X.0MhW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C579590MhW {
    public Message a;
    public boolean b;
    public boolean c;
    public final ImageView d;
    public final View e;
    public final CircleProgressView f;
    public C579610MhY g;
    public C0MZ9 h;
    public InterfaceC579650Mhc i;

    public void LIZ() {
        LIZJ();
        ImageView imageView = this.d;
        if (imageView != null) {
            C308080Bvf.LIZJ(imageView);
            this.d.setVisibility(8);
        }
    }

    public final void LIZJ() {
        int i;
        VideoMsgSender.LJFF.LJIIIIZZ(this.a);
        View view = this.e;
        if (!this.b && this.c) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.0MhY] */
    public void LIZIZ() {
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
                        ImageView imageView = this.d;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                            C308080Bvf.LIZJ(this.d);
                        }
                        LIZJ();
                        this.f.setVisibility(8);
                        InterfaceC579650Mhc interfaceC579650Mhc = this.i;
                        if (interfaceC579650Mhc == null) {
                            return;
                        }
                        interfaceC579650Mhc.LIZ(this.a);
                        return;
                    }
                }
                LIZ();
                InterfaceC579650Mhc interfaceC579650Mhc2 = this.i;
                if (interfaceC579650Mhc2 == null) {
                    return;
                }
                interfaceC579650Mhc2.LIZJ(this.a);
                return;
            }
            LIZJ();
            this.f.setProgress(0.75d);
            InterfaceC579650Mhc interfaceC579650Mhc3 = this.i;
            if (interfaceC579650Mhc3 == null) {
                return;
            }
            interfaceC579650Mhc3.LIZIZ(this.a);
            return;
        }
        this.f.setVisibility(0);
        this.f.setProgress(0.05d);
        if (this.g == null) {
            final CircleProgressView circleProgressView = this.f;
            this.g = new InterfaceC579730Mhk(circleProgressView) { // from class: X.0MhY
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

                @Override // X.InterfaceC579730Mhk
                public final void LJIIJ(EncryptUrlModel encryptUrlModel, EncryptedVideoContent encryptedVideoContent, String str, boolean z) {
                    CircleProgressView circleProgressView2 = this.a.get();
                    if (circleProgressView2 != null) {
                        circleProgressView2.setProgress(0.75d);
                    }
                }
            };
        }
        VideoMsgSender.LJFF.LJ(this.a, this.g);
        InterfaceC579650Mhc interfaceC579650Mhc4 = this.i;
        if (interfaceC579650Mhc4 == null) {
            return;
        }
        interfaceC579650Mhc4.LIZIZ(this.a);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0MZ9] */
    public C579590MhW(View view, ImageView imageView, CircleProgressView circleProgressView) {
        this.e = view;
        this.f = circleProgressView;
        this.d = imageView;
        if (this.h == null) {
            this.h = new View.OnAttachStateChangeListener() { // from class: X.0MZ9
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                    this.a.LIZIZ();
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                    VideoMsgSender.LJFF.LJIIIIZZ(this.a.a);
                }
            };
        }
        circleProgressView.removeOnAttachStateChangeListener(this.h);
        circleProgressView.addOnAttachStateChangeListener(this.h);
    }
}
