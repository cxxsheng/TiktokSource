package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuserbiz.profile.container.BelowHeaderRecCardView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10PY, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10PY implements C10PZ {
    public final BelowHeaderRecCardView LIZ;

    @Override // X.C10PZ
    public final BelowHeaderRecCardView LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(User user) {
        this.LIZ.LIZ(1, user);
    }

    public C10PY(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = new BelowHeaderRecCardView(activity, null, 6);
    }
}
