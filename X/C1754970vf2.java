package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vf2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754970vf2 {
    public static boolean LIZ() {
        if (C0FQE.LIZIZ() != null && Intrinsics.areEqual(C0FQE.LIZIZ().getPigeonDarenStatus(), ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(IMUser iMUser) {
        if ((iMUser != null && Intrinsics.areEqual(iMUser.getPigeonDarenStatus(), ProfileManager.VERSION)) || LIZ()) {
            return true;
        }
        return false;
    }
}
