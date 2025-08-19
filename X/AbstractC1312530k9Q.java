package X;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.widget.Utils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k9Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1312530k9Q implements C0M49 {
    public final ViewGroup a;
    public final Fragment b;
    public final FragmentActivity c;
    public Aweme d;
    public C0M43 e;
    public final TransmitHandler f;
    public final Handler g;
    public boolean h;

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public abstract void LJI(Fragment fragment);

    public abstract void LJII();

    public abstract void LJIIJ();

    public final Aweme LJ() {
        Aweme aweme = this.d;
        if (aweme != null) {
            return aweme;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aweme");
        return null;
    }

    public final C0M43 LJFF() {
        C0M43 c0m43 = this.e;
        if (c0m43 != null) {
            return c0m43;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedVM");
        return null;
    }

    @Override // X.C0M49
    public final void unbind() {
        LJIIJ();
        this.g.post(new Runnable() { // from class: X.0k9T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ();
            }
        });
        this.h = false;
    }

    @Override // X.C0M49
    public final void LIZ(C0M4A feedItemParam) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(feedItemParam, "feedItemParam");
        if (this.h || (aweme = feedItemParam.LIZ) == null) {
            return;
        }
        this.d = aweme;
        C0M43 c0m43 = feedItemParam.LIZIZ;
        Intrinsics.checkNotNullParameter(c0m43, "<set-?>");
        this.e = c0m43;
        LJI(this.b);
        LJII();
        this.g.post(new Runnable() { // from class: X.0k9S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
            }
        });
        this.h = true;
    }

    public AbstractC1312530k9Q(Fragment fragment, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = Utils.LIZ;
        this.g = (Handler) Utils.LIZIZ.getValue();
        this.a = (ViewGroup) view;
        this.b = fragment;
        FragmentActivity activity = fragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        this.c = activity;
    }
}
