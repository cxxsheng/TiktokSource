package X;

import X.AbstractC2255141D8j;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;

/* renamed from: X.1D9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2255311D9a<T extends AbstractC2255141D8j> implements InterfaceC2255321D9b<T> {
    public abstract String LIZJ(T t2);

    public abstract String LIZLLL(T t2);

    public abstract String LJ(T t2);

    public abstract String LJFF(T t2);

    public abstract String LJI(T t2);

    public abstract String LJII(T t2);

    public abstract String LJIIIIZZ(T t2);

    public abstract String LJIIIZ(T t2);

    public abstract String LJIIJ(T t2);

    public abstract String LJIIJJI(T t2);

    @Override // X.InterfaceC2255321D9b
    public final String LIZIZ(C777270UUg c777270UUg, T t2) {
        Integer num;
        String strLJIIJJI;
        if (c777270UUg == null) {
            return LJIIJJI(t2);
        }
        Aweme aweme = c777270UUg.LIZ;
        if (aweme == null) {
            num = c777270UUg.LIZIZ;
        } else {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.LJJL(aweme)) {
                num = 146;
            } else if (privacyPermissionService.LJIJI(aweme)) {
                num = 164;
            } else if (privacyPermissionService.LJII(aweme)) {
                num = 4;
            } else if (privacyPermissionService.LJJJJLI(aweme)) {
                num = 3;
            } else if (privacyPermissionService.LJIIJJI(aweme) && !privacyPermissionService.LJJL(aweme)) {
                num = 2;
            } else if (privacyPermissionService.LJJIJIL(aweme)) {
                num = 5;
            } else if (privacyPermissionService.LJJIJIIJIL(aweme)) {
                num = 163;
            } else if (privacyPermissionService.LIZ(aweme)) {
                num = 1;
            } else {
                if (privacyPermissionService.LJFF(aweme)) {
                    num = 0;
                }
                return LJIIJJI(t2);
            }
        }
        if (num != null) {
            num.intValue();
            if (num.intValue() == 146) {
                strLJIIJJI = LIZLLL(t2);
            } else if (num.intValue() == 164) {
                strLJIIJJI = LJFF(t2);
            } else if (num.intValue() == 4) {
                strLJIIJJI = LJII(t2);
            } else if (num.intValue() == 3) {
                strLJIIJJI = LJIIIZ(t2);
            } else if (num.intValue() == 2) {
                strLJIIJJI = LJ(t2);
            } else if (num.intValue() == 163) {
                strLJIIJJI = LJI(t2);
            } else if (num.intValue() == 1) {
                strLJIIJJI = LJIIIIZZ(t2);
            } else if (num.intValue() == 0) {
                strLJIIJJI = LJIIJ(t2);
            } else {
                strLJIIJJI = LJIIJJI(t2);
            }
            if (PrivacyPermissionService.LIZIZ.isCloseFriends(num.intValue())) {
                return LIZJ(t2);
            }
            return strLJIIJJI;
        }
        return LJIIJJI(t2);
    }
}
