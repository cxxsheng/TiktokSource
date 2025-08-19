package X;

import com.ss.android.ugc.aweme.poi.model.AnchorPostRole;

/* renamed from: X.16XQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16XQ {
    public static AnchorPostRole LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return AnchorPostRole.UNKNOWN;
                            }
                            return AnchorPostRole.DianYuan;
                        }
                        return AnchorPostRole.ZhiRen;
                    }
                    return AnchorPostRole.KEY_USER_MERCHANT;
                }
                return AnchorPostRole.MERCHANT;
            }
            return AnchorPostRole.KEY_USER;
        }
        return AnchorPostRole.UGC;
    }
}
