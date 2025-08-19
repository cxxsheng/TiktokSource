package X;

import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;

/* renamed from: X.0que, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1572450que {
    public static final boolean LIZ(C1566240qkd c1566240qkd) {
        AdLynxContainerModel adLynxContainerModel;
        if (c1566240qkd == null) {
            return false;
        }
        AdLynxContainerModel adLynxContainerModel2 = c1566240qkd.e;
        if ((adLynxContainerModel2 == null || adLynxContainerModel2.getLynxType() != 9) && ((adLynxContainerModel = c1566240qkd.e) == null || adLynxContainerModel.getLynxType() != 16)) {
            return false;
        }
        return true;
    }
}
