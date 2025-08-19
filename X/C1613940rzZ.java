package X;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613940rzZ implements InterfaceC1613960rzb {
    @Override // X.InterfaceC1613960rzb
    public final void LIZ() {
    }

    @Override // X.InterfaceC1613960rzb
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1613960rzb
    public final Animation LIZJ() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 1, 0.0f, 2, -1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        return translateAnimation;
    }

    @Override // X.InterfaceC1613960rzb
    public final Animation LIZLLL() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 2, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        return translateAnimation;
    }

    public final void LJ(View enterView, C1613930rzY listener) {
        Intrinsics.checkNotNullParameter(enterView, "enterView");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }
}
