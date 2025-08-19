package X;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GoL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347661GoL {
    public final Activity LIZ;
    public final InterfaceC441840HEd LIZIZ;
    public final C2347671GoM LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1GoM] */
    public C2347661GoL(Activity activity, InterfaceC441840HEd interfaceC441840HEd) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = interfaceC441840HEd;
        this.LIZJ = new Activity.ScreenCaptureCallback() { // from class: X.1GoM
            @Override // android.app.Activity.ScreenCaptureCallback
            public final void onScreenCaptured() {
                InterfaceC441840HEd interfaceC441840HEd2 = this.LIZ.LIZIZ;
                if (interfaceC441840HEd2 != null) {
                    interfaceC441840HEd2.onChange();
                }
            }
        };
    }
}
