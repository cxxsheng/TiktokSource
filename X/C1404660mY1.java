package X;

import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;

/* renamed from: X.0mY1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404660mY1 {
    public static final boolean LIZ(InterfaceC1400690mRc interfaceC1400690mRc, C1404670mY2 c1404670mY2) {
        if (c1404670mY2.LJ && (interfaceC1400690mRc instanceof C1400670mRa)) {
            return true;
        }
        if (interfaceC1400690mRc instanceof IMomentPost) {
            if (c1404670mY2.LIZ && PrivacyPermissionService.LIZIZ.LJFF(interfaceC1400690mRc.LJII())) {
                return true;
            }
            if (c1404670mY2.LIZIZ && C1405120mYl.LIZIZ.LIZ(interfaceC1400690mRc.LJII())) {
                return true;
            }
            if (c1404670mY2.LIZJ && PrivacyPermissionService.LIZIZ.LJJIJIL(interfaceC1400690mRc.LJII())) {
                return true;
            }
            if (c1404670mY2.LIZLLL && PrivacyPermissionService.LIZIZ.LJII(interfaceC1400690mRc.LJII())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
