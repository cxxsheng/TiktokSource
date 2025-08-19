package X;

import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07qE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2027907qE {
    @JvmStatic
    public static final void LIZ(final Context context, boolean z) {
        if (!z) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.07qD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtToast.makeNeutralToast(context, R.string.__res_0x7f118016).show();
                }
            });
        }
    }
}
