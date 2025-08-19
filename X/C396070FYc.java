package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396070FYc {
    public final AbstractC1832310xfm<?, ? extends ViewGroup.MarginLayoutParams> LIZ;
    public final FragmentActivity LIZIZ;
    public final Fragment LIZJ;

    public C396070FYc(C396080FYd builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        C1832220xfd c1832220xfd = new C1832220xfd();
        C394640FSp c394640FSp = new C394640FSp(builder.LIZIZ);
        FragmentActivity fragmentActivity = builder.LIZJ;
        if (fragmentActivity != null) {
            this.LIZIZ = fragmentActivity;
            c394640FSp.LIZIZ = fragmentActivity;
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            c394640FSp.LIZJ = supportFragmentManager;
        }
        Fragment fragment = builder.LIZLLL;
        if (fragment != null) {
            this.LIZJ = fragment;
            c394640FSp.LIZLLL = fragment;
            c394640FSp.LIZIZ = fragment;
            FragmentManager fragmentManagerRequireFragmentManager = fragment.requireFragmentManager();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerRequireFragmentManager, "requireFragmentManager(...)");
            c394640FSp.LIZJ = fragmentManagerRequireFragmentManager;
        }
        AbstractC1832310xfm<?, ? extends ViewGroup.MarginLayoutParams> abstractC1832310xfm = builder.LIZ;
        this.LIZ = abstractC1832310xfm;
        abstractC1832310xfm.getClass();
        abstractC1832310xfm.b = c1832220xfd;
        abstractC1832310xfm.LJJIII(c394640FSp);
    }
}
