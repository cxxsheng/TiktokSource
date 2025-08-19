package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21632719ec {
    public static final Map<Integer, WeakReference<C21632719ec>> LIZLLL = new LinkedHashMap();
    public final FragmentActivity LIZ;
    public C0W7I LIZIZ;
    public C858760Xfj LIZJ;

    public final void LIZ() {
        C2209211BRs.LIZ(this.LIZ).g.LIZ("page_main_activity");
        if (this.LIZ.getSupportFragmentManager().findFragmentByTag("tag_main_root_fragment") == null && !this.LIZ.getSupportFragmentManager().isDestroyed() && !this.LIZ.getSupportFragmentManager().isStateSaved()) {
            C21632919ee c21632919ee = new C21632919ee();
            FragmentTransaction fragmentTransactionBeginTransaction = this.LIZ.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.rmz, c21632919ee, "tag_main_root_fragment");
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public C21632719ec(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
    }
}
