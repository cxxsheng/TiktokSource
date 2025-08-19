package X;

import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;

/* renamed from: X.0k3q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309070k3q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z) {
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        TeenUserSelf teenUserCopy = c1305620jyH.getTeenUserCopy();
        if (teenUserCopy == null) {
            return;
        }
        int teenCollectionCount = teenUserCopy.getTeenCollectionCount();
        if (z) {
            teenUserCopy.setTeenCollectionCount(teenCollectionCount + 1);
        } else {
            teenUserCopy.setTeenCollectionCount(teenCollectionCount - 1);
        }
        c1305620jyH.updateCurrentUser(teenUserCopy);
    }

    public static void LIZIZ(boolean z) {
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        TeenUserSelf teenUserCopy = c1305620jyH.getTeenUserCopy();
        if (teenUserCopy == null) {
            return;
        }
        int minorSubscribingCount = teenUserCopy.getMinorSubscribingCount();
        if (z) {
            teenUserCopy.setMinorSubscribingCount(minorSubscribingCount + 1);
        } else {
            teenUserCopy.setMinorSubscribingCount(minorSubscribingCount - 1);
        }
        c1305620jyH.updateCurrentUser(teenUserCopy);
    }

    public static void LIZJ(boolean z) {
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        TeenUserSelf teenUserCopy = c1305620jyH.getTeenUserCopy();
        if (teenUserCopy == null) {
            return;
        }
        int favoritingCount = teenUserCopy.getFavoritingCount();
        if (z) {
            teenUserCopy.setFavoritingCount(favoritingCount + 1);
        } else {
            teenUserCopy.setFavoritingCount(favoritingCount - 1);
        }
        c1305620jyH.updateCurrentUser(teenUserCopy);
    }
}
