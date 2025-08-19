package X;

import android.view.KeyEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AIE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AIE implements InterfaceC714370RtQ {
    public static final C1AIE a = new C1AIE();

    @Override // X.InterfaceC714370RtQ
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (keyEvent.getKeyCode() == 4) {
            C1240930iHw.LIZIZ.i("FeedExitOptComponent", "拦截 back 事件");
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Intrinsics.checkNotNull(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = boolValueOf.booleanValue();
        if (zBooleanValue) {
            C0XNK.LJII.LJIILIIL("onKeyDown", false, String.valueOf(i), keyEvent.toString());
        }
        return zBooleanValue;
    }
}
