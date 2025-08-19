package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20528015Ed {
    public static final C2250901Cwf LIZ(IMContact iMContact) {
        String secUid;
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        if (iMContact instanceof IMUser) {
            secUid = iMContact.getSecUid();
        } else {
            secUid = "";
        }
        C2250901Cwf c2250901Cwf = new C2250901Cwf();
        Intrinsics.checkNotNull(secUid);
        Intrinsics.checkNotNullParameter(secUid, "<set-?>");
        c2250901Cwf.LIZ = secUid;
        c2250901Cwf.LIZJ = iMContact;
        return c2250901Cwf;
    }
}
