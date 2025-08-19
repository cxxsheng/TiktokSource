package X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329840kbL extends AbstractC1329820kbJ {
    public final ViewGroup c;
    public final FragmentActivity d;
    public LinearLayout e;

    @Override // X.AbstractC1329820kbJ
    public final void LIZ() {
    }

    @Override // X.AbstractC1329820kbJ, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1329820kbJ
    public final void LJI() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.AbstractC1329820kbJ
    public final void LIZIZ() {
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            AbstractC1329820kbJ.LJ(linearLayout, new ALambdaS912S0100000_28(this, 614));
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    @Override // X.AbstractC1329820kbJ
    public final void LJFF(ViewGroup viewGroup) {
        LinearLayout linearLayout;
        if (viewGroup != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.share);
        } else {
            linearLayout = null;
        }
        this.e = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1329840kbL(ViewGroup parent, FragmentActivity activity) {
        super(parent, activity);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.c = parent;
        this.d = activity;
    }
}
