package X;

import Y.ARunnableS154S0200000_17;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ChooseCoverActivity;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.io.Serializable;
import t.TimonTransmit;

/* renamed from: X.0SBE, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0SBE extends FragmentManager.FragmentLifecycleCallbacks {
    public final /* synthetic */ ChooseCoverActivity a;

    public C0SBE(ChooseCoverActivity chooseCoverActivity) {
        this.a = chooseCoverActivity;
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        int i;
        super.onFragmentDetached(fragmentManager, fragment);
        if (fragment instanceof C0SBJ) {
            Intent intent = new Intent();
            intent.putExtra("KEY_VIDEO_COVER_CHOOSE_RESULT", (Serializable) this.a.b);
            if (this.a.e.w) {
                i = 0;
            } else {
                i = -1;
            }
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                ChooseCoverActivity chooseCoverActivity = this.a;
                largeTransaction.getClass();
                LargeTransaction.LJII(chooseCoverActivity, i, intent);
            } else {
                this.a.setResult(i, intent);
            }
            this.a.finish();
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        super.onFragmentActivityCreated(fragmentManager, fragment, bundle);
        if (fragment instanceof C0SBJ) {
            C0SBJ c0sbj = (C0SBJ) fragment;
            TimonTransmit.android_view_View_postDelayed(c0sbj.getView(), new ARunnableS154S0200000_17(this, c0sbj, 2), 300L);
        }
    }
}
