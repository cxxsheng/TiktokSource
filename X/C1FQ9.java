package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FQ9, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FQ9 {
    public C836280WkZ LIZ;
    public String LIZIZ;
    public final Keva LIZJ = Keva.getRepo("pendant_remind_popup_manager");

    public final boolean LIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((context instanceof Activity) && context.isFinishing()) || this.LIZJ.getInt("REMINDED_POPUP_SHOWED_TIME", 0) >= 3) {
            return false;
        }
        C836280WkZ c836280WkZ = this.LIZ;
        if (c836280WkZ != null && c836280WkZ.isShowing()) {
            return false;
        }
        return true;
    }
}
