package X;

import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0LbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC550300LbN extends AbstractC550510Lbi {
    public InterfaceC550250LbI i;
    public View j;
    public View k;
    public FragmentManager.FragmentLifecycleCallbacks l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1653m;
    public int n;
    public FeedParam o;
    public boolean p;

    public boolean LJIILLIIL() {
        return true;
    }

    public boolean LJIIZILJ() {
        return !(this instanceof C550370LbU);
    }

    public void LJIJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    public void LJIJI() {
    }

    public void onShow() {
    }

    public final View LJIILJJIL() {
        View view = this.k;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContentLayout");
        return null;
    }

    public final View LJIILL() {
        View view = this.j;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
        return null;
    }

    public void LJIJJLI(int i) {
        this.n = i;
    }

    public final void LJIL(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.k = view;
    }

    public final void LJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.j = view;
    }

    public void LJJI(boolean z) {
        int i;
        View viewLJIILJJIL = LJIILJJIL();
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        viewLJIILJJIL.setVisibility(i);
    }

    public final FragmentActivity LJIILIIL(Context context) {
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (context instanceof ContextWrapper) {
            return LJIILIIL(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC550300LbN(View view, InterfaceC550250LbI managerContext) {
        LifecycleOwner lifecycleOwnerHa;
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.i = managerContext;
        this.f1653m = true;
        this.n = -1;
        if (LJIILLIIL() && (lifecycleOwnerHa = this.i.Ha()) != null) {
            C547910LUc viewModel = this.i.getViewModel();
            viewModel.f.observe(lifecycleOwnerHa, new AObjectS151S0100000_13(this, 28));
            viewModel.c.observe(lifecycleOwnerHa, new AObjectS151S0100000_13(this, 29));
            viewModel.d.observe(lifecycleOwnerHa, new AObjectS151S0100000_13(this, 30));
            viewModel.h.observe(lifecycleOwnerHa, new AObjectS151S0100000_13(this, 31));
            viewModel.e.observe(lifecycleOwnerHa, new AObjectS151S0100000_13(this, 32));
        }
    }

    public void LJIJJ(int i, float f, int i2) {
        boolean z;
        int i3 = this.n;
        if (i3 == -1) {
            if (f == 0.0f && i2 == 0) {
                this.n = i;
                return;
            }
            return;
        }
        if (i3 == i) {
            z = true;
        } else {
            z = false;
        }
        if (f == 0.0f) {
            LJIILJJIL().setAlpha(1.0f);
            return;
        }
        if (z) {
            if (!LJIIZILJ()) {
                return;
            }
            LJIILJJIL().setAlpha(RangesKt___RangesKt.coerceAtLeast((0.5f - f) / 0.5f, 0.0f));
        } else {
            if (!LJIIZILJ()) {
                return;
            }
            LJIILJJIL().setAlpha(RangesKt___RangesKt.coerceAtLeast((f - 0.5f) / 0.5f, 0.0f));
        }
    }
}
