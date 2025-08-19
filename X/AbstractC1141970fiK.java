package X;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ViewType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1141970fiK<T> {
    public final Dialog LIZ;

    public abstract void LIZ(T t2);

    public abstract View LIZJ(ViewType viewType);

    public void LIZLLL(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    public void LJ(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    public abstract void LJFF();

    public boolean LJI() {
        return this instanceof C1142260fin;
    }

    public final View LIZIZ() {
        Window window = this.LIZ.getWindow();
        if (window != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }

    public AbstractC1141970fiK(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.LIZ = dialog;
    }

    public void LJII(C1141910fiE callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onAnimationStart(ObjectAnimator.ofInt(new int[0]));
    }

    public final View LJIIIIZZ(ViewType viewType) {
        Intrinsics.checkNotNullParameter(viewType, "<this>");
        return LIZJ(viewType);
    }
}
