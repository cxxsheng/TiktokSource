package X;

import android.view.KeyEvent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike.C2ActionPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AIF, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AIF implements InterfaceC714370RtQ {
    public final /* synthetic */ C2ActionPanel a;

    public C1AIF(C2ActionPanel c2ActionPanel) {
        this.a = c2ActionPanel;
    }

    @Override // X.InterfaceC714370RtQ
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (keyEvent.getKeyCode() == 4) {
            C1240930iHw.LIZIZ.i("C2ActionPanel", "拦截 back 事件");
            this.a.LIZLLL();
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
