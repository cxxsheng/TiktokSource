package X;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;

/* renamed from: X.0gNz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167800gNz extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public WeakReference<Drawable> a;
    public WeakReference<InterfaceC1172710gVu> b;
    public boolean c;

    public final void Zk1(boolean z) {
        Drawable drawable;
        InterfaceC1172710gVu interfaceC1172710gVu = null;
        if (z) {
            WeakReference<Drawable> weakReference = this.a;
            if (weakReference != null) {
                drawable = weakReference.get();
            } else {
                drawable = null;
            }
            if (this.c && drawable != null) {
                WeakReference<InterfaceC1172710gVu> weakReference2 = this.b;
                if (weakReference2 != null) {
                    interfaceC1172710gVu = weakReference2.get();
                }
                EventBusWrapper.post(new C1163730gHQ(drawable, false, interfaceC1172710gVu));
                return;
            }
            return;
        }
        if (!this.c) {
            return;
        }
        EventBusWrapper.post(new C1163730gHQ(null, true, null));
    }

    public final void Yk1(Drawable drawable, InterfaceC1172710gVu interfaceC1172710gVu) {
        boolean z;
        if (drawable != null) {
            this.a = new WeakReference<>(drawable);
        }
        if (interfaceC1172710gVu != null) {
            this.b = new WeakReference<>(interfaceC1172710gVu);
        }
        boolean z2 = true;
        if (drawable == null) {
            z = true;
        } else {
            z = false;
        }
        EventBusWrapper.post(new C1163730gHQ(drawable, z, interfaceC1172710gVu));
        if (drawable == null) {
            z2 = false;
        }
        this.c = z2;
    }
}
