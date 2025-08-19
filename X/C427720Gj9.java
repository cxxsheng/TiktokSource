package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;

/* renamed from: X.0Gj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427720Gj9 {
    public static void LIZ(FragmentActivity fragmentActivity, LiveDataWrapper liveDataWrapper) {
        if ((liveDataWrapper == null || liveDataWrapper.LIZIZ == LiveDataWrapper.STATUS.ERROR) && fragmentActivity != null && liveDataWrapper != null) {
            Throwable th = liveDataWrapper.LIZLLL;
            if (th instanceof ApiServerException) {
                String errorMsg = ((ApiServerException) th).getErrorMsg();
                if (!TextUtils.isEmpty(errorMsg)) {
                    DmtToast.makeNegativeToast(fragmentActivity, errorMsg).show();
                }
            }
        }
    }
}
