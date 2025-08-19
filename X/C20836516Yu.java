package X;

import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;

/* renamed from: X.16Yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20836516Yu {
    public static final int LIZ(CommerceModel commerceModel) {
        Anchor anchor;
        if (commerceModel == null || commerceModel.getAnchor() == null || (anchor = commerceModel.getAnchor()) == null) {
            return -1;
        }
        return anchor.getType();
    }
}
