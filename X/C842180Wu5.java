package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842180Wu5 {
    public static final InterfaceC843780Wwf LIZIZ(QPresenter qPresenter) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        return C842160Wu3.LIZ(qPresenter.getQContext().context());
    }

    public static final boolean LIZLLL(FragmentActivity fragmentActivity) {
        InterfaceC843780Wwf interfaceC843780WwfLIZ;
        InterfaceC842820Wv7 videoStateInquirer;
        if (fragmentActivity == null || (interfaceC843780WwfLIZ = C842160Wu3.LIZ(fragmentActivity)) == null || (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) == null || !videoStateInquirer.isFullScreen()) {
            return false;
        }
        return true;
    }

    public static final boolean LJFF(FragmentActivity fragmentActivity) {
        InterfaceC842820Wv7 videoStateInquirer;
        boolean z = false;
        if (fragmentActivity == null) {
            return false;
        }
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(fragmentActivity);
        if (interfaceC843780WwfLIZ != null && (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) != null && videoStateInquirer.isFullScreen()) {
            z = true;
        }
        return !z;
    }

    public static final InterfaceC843780Wwf LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        try {
            Context contextRequireContext = fragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            return C842160Wu3.LIZ(contextRequireContext);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.ut.epp", "gpla", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final boolean LIZJ(QPresenter qPresenter) {
        InterfaceC842820Wv7 videoStateInquirer;
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(qPresenter.getQContext().context());
        if (interfaceC843780WwfLIZ != null && (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) != null && videoStateInquirer.isFullScreen()) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(QPresenter qPresenter) {
        InterfaceC842820Wv7 videoStateInquirer;
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(qPresenter.getQContext().context());
        if (interfaceC843780WwfLIZ != null && (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) != null && videoStateInquirer.isFullScreen()) {
            return true;
        }
        return false;
    }

    public static final boolean LJI(QPresenter qPresenter) {
        boolean z;
        InterfaceC842820Wv7 videoStateInquirer;
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(qPresenter.getQContext().context());
        if (interfaceC843780WwfLIZ != null && (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) != null && videoStateInquirer.isFullScreen()) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public static final boolean LJII(QPresenter qPresenter) {
        InterfaceC842820Wv7 videoStateInquirer;
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(qPresenter.getQContext().context());
        if (interfaceC843780WwfLIZ != null && (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) != null && videoStateInquirer.isFullScreen() && !LJIILIIL(qPresenter)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIJ(QPresenter qPresenter) {
        InterfaceC842820Wv7 videoStateInquirer;
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(qPresenter.getQContext().context());
        if (interfaceC843780WwfLIZ != null && (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) != null && videoStateInquirer.LIZJ()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILIIL(QPresenter qPresenter) {
        InterfaceC842820Wv7 videoStateInquirer;
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(qPresenter.getQContext().context());
        if (interfaceC843780WwfLIZ != null && (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) != null && videoStateInquirer.LJ()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIZ(QPresenter qPresenter, Integer num) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        return LJIIIIZZ(qPresenter.getQContext().context(), num);
    }

    public static final boolean LJIIL(QPresenter qPresenter, Integer num) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        return LJIIJJI(qPresenter.getQContext().context(), num);
    }

    public static final void LJIILJJIL(QPresenter qPresenter, InterfaceC2362161HRz listener) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = LIZIZ(qPresenter);
        if (interfaceC843780WwfLIZIZ != null) {
            interfaceC843780WwfLIZIZ.LJIILIIL(listener);
        }
    }

    public static final void LJIILL(QPresenter qPresenter, InterfaceC2362161HRz listener) {
        Intrinsics.checkNotNullParameter(qPresenter, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = LIZIZ(qPresenter);
        if (interfaceC843780WwfLIZIZ != null) {
            interfaceC843780WwfLIZIZ.LIZ(listener);
        }
    }

    public static final boolean LJIIIIZZ(Context context, Integer num) {
        boolean zLIZJ;
        InterfaceC842820Wv7 videoStateInquirer;
        if (context == null) {
            return false;
        }
        if (num != null) {
            zLIZJ = C842130Wu0.LIZLLL(num);
        } else {
            zLIZJ = C842130Wu0.LIZJ(context);
        }
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(context);
        if (interfaceC843780WwfLIZ == null || (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) == null || !videoStateInquirer.isFullScreen() || !zLIZJ) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJJI(Context context, Integer num) {
        boolean zLIZJ;
        InterfaceC842820Wv7 videoStateInquirer;
        if (context == null) {
            return false;
        }
        if (num != null) {
            zLIZJ = C842130Wu0.LIZLLL(num);
        } else {
            zLIZJ = C842130Wu0.LIZJ(context);
        }
        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(context);
        if (interfaceC843780WwfLIZ == null || (videoStateInquirer = interfaceC843780WwfLIZ.getVideoStateInquirer()) == null || !videoStateInquirer.isFullScreen() || zLIZJ) {
            return false;
        }
        return true;
    }
}
