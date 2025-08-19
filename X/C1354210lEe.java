package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0lEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354210lEe extends C10TV {
    public LinearLayout d;

    @Override // X.C10TV
    public final void LJJIIZI() {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderContainerB";
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity fragmentActivity) {
        if (viewGroup != null && (viewGroup instanceof LinearLayout)) {
            LinearLayout linearLayout = (LinearLayout) viewGroup;
            this.d = linearLayout;
            return linearLayout;
        }
        throw new IllegalArgumentException("rootView is Illegal");
    }
}
