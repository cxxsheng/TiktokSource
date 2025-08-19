package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10N5, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10N5 {
    public final MoleQuickTop LIZ;
    public final Map<Fragment, Boolean> LIZIZ;
    public WeakReference<Fragment> LIZJ;
    public final String LIZLLL;

    public C10N5(MoleQuickTop moleQuickTop) {
        Intrinsics.checkNotNullParameter(moleQuickTop, "moleQuickTop");
        this.LIZ = moleQuickTop;
        this.LIZIZ = new LinkedHashMap();
        this.LIZLLL = "MoleQuickTop";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int LIZ(Fragment fragment) {
        AbstractC19287710Rc abstractC19287710Rc;
        if (fragment instanceof C10N4) {
            return ((C10N4) fragment).LJJJ();
        }
        if (fragment instanceof C10HT) {
            return 16;
        }
        if (fragment instanceof AbstractC19287710Rc) {
            return ((AbstractC19287710Rc) fragment).f;
        }
        if (fragment instanceof C10OS) {
            Fragment parentFragment = fragment.getParentFragment();
            if ((parentFragment instanceof AbstractC19287710Rc) && (abstractC19287710Rc = (AbstractC19287710Rc) parentFragment) != null) {
                return abstractC19287710Rc.f;
            }
            return -1;
        }
        return -1;
    }

    public final void LIZIZ(Fragment fragment) {
        Fragment fragment2;
        String str = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideQuickTop, fragment = ");
        sb.append(fragment);
        sb.append(", currentFragment = ");
        WeakReference<Fragment> weakReference = this.LIZJ;
        Fragment fragment3 = null;
        if (weakReference != null) {
            fragment2 = weakReference.get();
        } else {
            fragment2 = null;
        }
        sb.append(fragment2);
        PandaLog.LIZLLL(str, StringBuilderCache.release(sb));
        if (fragment == null) {
            return;
        }
        this.LIZIZ.put(fragment, Boolean.FALSE);
        WeakReference<Fragment> weakReference2 = this.LIZJ;
        if (weakReference2 != null) {
            fragment3 = weakReference2.get();
        }
        if (Intrinsics.areEqual(fragment3, fragment)) {
            this.LIZ.LJIJJ(fragment, false);
        }
    }

    public final void LIZJ(Fragment fragment) {
        Fragment fragment2;
        String str = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showQuickTop, fragment = ");
        sb.append(fragment);
        sb.append(", currentFragment = ");
        WeakReference<Fragment> weakReference = this.LIZJ;
        Fragment fragment3 = null;
        if (weakReference != null) {
            fragment2 = weakReference.get();
        } else {
            fragment2 = null;
        }
        sb.append(fragment2);
        PandaLog.LIZLLL(str, StringBuilderCache.release(sb));
        if (fragment == null) {
            return;
        }
        this.LIZIZ.put(fragment, Boolean.TRUE);
        WeakReference<Fragment> weakReference2 = this.LIZJ;
        if (weakReference2 != null) {
            fragment3 = weakReference2.get();
        }
        if (Intrinsics.areEqual(fragment3, fragment)) {
            this.LIZ.LJJI(fragment, false);
        }
    }
}
