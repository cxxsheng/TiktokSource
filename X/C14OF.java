package X;

import android.content.Context;

/* renamed from: X.14OF, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OF implements InterfaceC20305814Qr {
    public static volatile C14OF a;

    public static InterfaceC20305814Qr LIZIZ() {
        if (a == null) {
            synchronized (C939470aRi.class) {
                if (a == null) {
                    a = new C14OF();
                }
            }
        }
        return a;
    }

    @Override // X.InterfaceC20305814Qr
    public final boolean showRecordPublishChannelDot(Context context) {
        return C14OE.a.showRecordPublishChannelDot(context);
    }

    @Override // X.InterfaceC20305814Qr
    public final void updateRecordPublishChannel(Context context) {
        C14OE.a.updateRecordPublishChannel(context);
    }
}
