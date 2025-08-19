package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hG2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201310hG2 {
    public static final /* synthetic */ int LIZJ = 0;
    public final C0L19 LIZ;
    public boolean LIZIZ;

    public C1201310hG2(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0L19 c0l19CreateRequestPermissionPopup = ComplianceServiceProvider.businessService().createRequestPermissionPopup(activity);
        this.LIZ = c0l19CreateRequestPermissionPopup;
        c0l19CreateRequestPermissionPopup.LIZJ();
        SearchTool.LJII().postDelayed(new Runnable() { // from class: X.0hG3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1201310hG2 c1201310hG2 = this.a;
                c1201310hG2.LIZIZ = true;
                c1201310hG2.LIZ.LJIIIIZZ();
            }
        }, 300L);
    }
}
