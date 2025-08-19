package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BK3, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BK3 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1BKF a;
    public final /* synthetic */ C1BK1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public C1BK3(C1BKF c1bkf, C1BK1 c1bk1, String str, String str2) {
        this.a = c1bkf;
        this.b = c1bk1;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Aweme awemeAl1;
        Object obj = this.a;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        if (!((Fragment) obj).isAdded()) {
            return;
        }
        C1BKF c1bkf = this.a;
        C1BK1 c1bk1 = this.b;
        String method = this.c;
        c1bk1.getClass();
        if (Intrinsics.areEqual(method, "click")) {
            method = EnterMethod.HANGOUT_CLICK.getMethod();
        } else if (Intrinsics.areEqual(method, "slide")) {
            method = EnterMethod.HANGOUT_SLIDE.getMethod();
        } else if (Intrinsics.areEqual(method, "click_button_icon")) {
            method = EnterMethod.HANGOUT_CLICK_HOMEPAGE_HOME.getMethod();
        } else {
            EnterMethod enterMethod = EnterMethod.CLICK_TRANS_TAB;
            if (Intrinsics.areEqual(method, enterMethod.getMethod())) {
                method = enterMethod.getMethod();
            } else {
                EnterMethod enterMethod2 = EnterMethod.LEAVE_DETAIL_PAGE;
                if (Intrinsics.areEqual(method, enterMethod2.getMethod())) {
                    method = enterMethod2.getMethod();
                }
            }
        }
        String processId = C2VariableStore.INSTANCE.getProcessId("homepage_hangout");
        FragmentActivity fragmentActivityLJJIJLIJ = this.b.LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ == null) {
            awemeAl1 = null;
        } else {
            awemeAl1 = C2002107m4.al1(fragmentActivityLJJIJLIJ);
        }
        c1bkf.li(new C1BCP(awemeAl1, this.d, method, processId));
    }
}
