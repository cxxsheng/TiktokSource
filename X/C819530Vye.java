package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0Vye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C819530Vye {
    public final String LIZ;

    public C819530Vye() {
        if (TextUtils.isEmpty("UpdateUserInfoDialog_onUserUpdateSuccess")) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("invalid profileSource"));
        }
        this.LIZ = "UpdateUserInfoDialog_onUserUpdateSuccess";
    }
}
