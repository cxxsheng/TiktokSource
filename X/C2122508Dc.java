package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.08Dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2122508Dc {
    public static boolean LIZ;

    @JvmStatic
    public static final void LIZ(SearchResultParam searchResultParam) {
        String toastExtra;
        String strOptString;
        if (!LIZ && searchResultParam != null && (toastExtra = searchResultParam.getToastExtra()) != null && toastExtra.length() != 0) {
            try {
                strOptString = new JSONObject(toastExtra).optString("text");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.sea314", "ssctoa", "org/json/JSONException", ProfileManager.VERSION);
                strOptString = "";
            }
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                LIZ = true;
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), strOptString);
            }
        }
    }
}
