package X;

import com.ss.android.ugc.aweme.im.sdk.utils.BlockPromoteOwner;
import com.ss.android.ugc.aweme.im.sdk.utils.BlockRequireLikeNotice;
import com.ss.android.ugc.aweme.im.sdk.utils.ExpTag;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01At, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C332801At {
    @JvmStatic
    public static C332901Au LIZ() {
        C332901Au c332901Au = C332901Au.LJ;
        if (c332901Au != null) {
            Intrinsics.checkNotNull(c332901Au);
            return c332901Au;
        }
        C332901Au c332901Au2 = new C332901Au();
        BlockPromoteOwner.LIZ.getClass();
        c332901Au2.LIZ = ((Boolean) BlockPromoteOwner.LIZIZ.getValue()).booleanValue();
        ExpTag.LIZ.getClass();
        String str = (String) ExpTag.LIZIZ.getValue();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c332901Au2.LIZIZ = str;
        c332901Au2.LIZJ = false;
        BlockRequireLikeNotice.LIZ.getClass();
        c332901Au2.LIZLLL = ((Boolean) BlockRequireLikeNotice.LIZIZ.getValue()).booleanValue();
        C332901Au.LJ = c332901Au2;
        return c332901Au2;
    }
}
