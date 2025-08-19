package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Vul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817120Vul {
    public static final boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            if (!TextUtils.equals(new JSONObject(str).optString("enter_from"), "general_search")) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ro.int2.sti22", "inblsce", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public static final boolean LIZIZ(FragmentActivity fragmentActivity, String isFeedAnchor) {
        Intrinsics.checkNotNullParameter(isFeedAnchor, "isFeedAnchor");
        if (fragmentActivity == null || PadCommonServiceImpl.LIZJ().isPad() || FoldCommonServiceImpl.LJFF().isFoldDevice() || !Intrinsics.areEqual(isFeedAnchor, ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }
}
