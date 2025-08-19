package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C425701eO {
    public static final int LIZ(int i, String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            Intrinsics.checkNotNull(str);
            i = Integer.parseInt(str);
            return i;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.par25", "patint3", "java/lang/NumberFormatException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return i;
        }
    }
}
