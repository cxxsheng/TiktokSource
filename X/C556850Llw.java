package X;

import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* renamed from: X.0Llw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556850Llw {
    public static final void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.SHARED_ALBUM, str, null);
    }

    public static final void LIZ(String str, Throwable th) {
        if (str == null) {
            return;
        }
        if (th == null) {
            IMLog2.LIZJ(IMModuleTag.SHARED_ALBUM, str);
        } else {
            IMLog2.LIZLLL(IMModuleTag.SHARED_ALBUM, str, th);
        }
    }
}
