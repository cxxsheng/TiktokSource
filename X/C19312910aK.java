package X;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10aK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19312910aK {
    public static final C19312910aK LIZ = new C19312910aK();

    public final boolean LIZ(User user) {
        String str;
        if (user == null) {
            return false;
        }
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        if (!c19343610fH.LIZIZ().LIZ() || C10W6.LJIIJJI(user) || (str = user.mkey) == null || StringsKt__StringsKt.isBlank(str) || StringsKt__StringsKt.isBlank(c19343610fH.LJIILJJIL().LIZIZ(str)) || C556160Lkp.LIZ.LJJLI().LIZLLL(user).length() > 0) {
            return false;
        }
        return true;
    }
}
