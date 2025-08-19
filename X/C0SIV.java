package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment;
import com.ss.ugc.android.editor.base.functions.ShowPanelFragmentEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SIV, reason: invalid class name */
/* loaded from: classes10.dex */
public abstract class C0SIV implements C0SIY {
    public final FragmentActivity LIZ;
    public final C0SIW LIZIZ;
    public Fragment LIZJ;

    public C0SIV(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        C0SIW c0siw = new C0SIW(Integer.valueOf(R.id.gp4));
        this.LIZIZ = c0siw;
        c0siw.LIZIZ = activity;
    }

    public final void LIZJ(DouyinResourcePanelFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZJ = fragment;
        C0SIW c0siw = this.LIZIZ;
        c0siw.getClass();
        Integer num = c0siw.LIZ;
        if ((num == null || num.intValue() != 0) && c0siw.LIZIZ != null) {
            FragmentActivity fragmentActivity = c0siw.LIZIZ;
            Intrinsics.checkNotNull(fragmentActivity);
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(fragment.getClass().getCanonicalName());
            if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded()) {
                if (fragmentFindFragmentByTag.isHidden()) {
                    fragmentTransactionBeginTransaction.show(fragmentFindFragmentByTag);
                }
            } else {
                Integer num2 = c0siw.LIZ;
                Intrinsics.checkNotNull(num2);
                fragmentTransactionBeginTransaction.add(num2.intValue(), fragment, fragment.getClass().getCanonicalName());
                Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
            }
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            ((ShowPanelFragmentEvent) C724930SOy.LIZIZ(this.LIZ).get(ShowPanelFragmentEvent.class)).setPanelFragmentTag(fragment.getClass().getCanonicalName());
            return;
        }
        throw new IllegalStateException("containerId or hostActivity is null.");
    }
}
