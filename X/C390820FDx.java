package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;

/* renamed from: X.0FDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390820FDx {
    public static final boolean LIZ(IMContact iMContact) {
        if (iMContact == null) {
            return false;
        }
        if (iMContact.getType() != 22 && iMContact.getType() != 20 && iMContact.getType() != 21) {
            return false;
        }
        return true;
    }
}
