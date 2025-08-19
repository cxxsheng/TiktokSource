package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.107z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192380107z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117086).show();
    }

    public static void LIZ(FragmentActivity fragmentActivity, String toast, boolean z) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (toast.length() == 0) {
            return;
        }
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), toast).show();
        if (z && fragmentActivity != null) {
            fragmentActivity.finish();
        }
    }
}
