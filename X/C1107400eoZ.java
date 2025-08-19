package X;

import Y.AObjectS163S0100000_25;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eoZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107400eoZ extends AbstractC806900VeH<Boolean> implements C0UKM {
    public boolean c;

    public C1107400eoZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        CleanModeExecutor.INSTANCE.observeNonHolderClean(fragmentActivity, new AObjectS163S0100000_25(this, 35));
    }
}
