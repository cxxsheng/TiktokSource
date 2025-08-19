package X;

import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.app.SharePrefCache;

/* renamed from: X.1CXd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236101CXd {
    public static C2236111CXe LIZ;

    public static void LIZ(C2236111CXe c2236111CXe) {
        if (c2236111CXe == null) {
            return;
        }
        LIZ = c2236111CXe;
        SharedPreferences.Editor editorEdit = SharePrefCache.inst().getSharePref().edit();
        editorEdit.putString("page_charge", c2236111CXe.LIZ);
        editorEdit.putString("page_index", c2236111CXe.LIZIZ);
    }
}
