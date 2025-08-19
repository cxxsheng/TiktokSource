package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;

/* renamed from: X.0TLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749600TLv {
    public static final String LIZIZ(BaseShortVideoContext baseShortVideoContext) {
        C749610TLw c749610TLwLIZ = LIZ(baseShortVideoContext);
        if (c749610TLwLIZ != null && c749610TLwLIZ.LIZ() == 13009 && c749610TLwLIZ.LIZIZ() != null) {
            return c749610TLwLIZ.LIZIZ();
        }
        return null;
    }

    public static final C749610TLw LIZ(BaseShortVideoContext baseShortVideoContext) {
        CommerceModel commerceModel;
        Anchor anchor;
        if (baseShortVideoContext == null || (commerceModel = baseShortVideoContext.getCommerceModel()) == null || (anchor = commerceModel.getAnchor()) == null) {
            return null;
        }
        C749610TLw c749610TLw = new C749610TLw(-1, 0, null, null);
        c749610TLw.LIZLLL(anchor.getType());
        c749610TLw.LJFF(anchor.getId());
        c749610TLw.LJI(anchor.getSource());
        c749610TLw.LJ(anchor.getContent());
        return c749610TLw;
    }
}
