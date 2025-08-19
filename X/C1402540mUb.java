package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402540mUb {
    public static final IMomentPost LIZLLL(InterfaceC1400690mRc interfaceC1400690mRc) {
        Intrinsics.checkNotNullParameter(interfaceC1400690mRc, "<this>");
        if (interfaceC1400690mRc instanceof IMomentPost) {
            return (IMomentPost) interfaceC1400690mRc;
        }
        return null;
    }

    public static final String LIZ(InterfaceC1400690mRc interfaceC1400690mRc) {
        Intrinsics.checkNotNullParameter(interfaceC1400690mRc, "<this>");
        IMomentPost iMomentPostLIZLLL = LIZLLL(interfaceC1400690mRc);
        if (iMomentPostLIZLLL instanceof InterfaceC1402560mUd) {
            return "voice_moment";
        }
        if (iMomentPostLIZLLL instanceof InterfaceC1401570mT2) {
            return "live_photo_moment";
        }
        if (iMomentPostLIZLLL instanceof InterfaceC1400820mRp) {
            return "notes_moment";
        }
        if (iMomentPostLIZLLL instanceof InterfaceC1400710mRe) {
            return "video_moment";
        }
        if (iMomentPostLIZLLL instanceof InterfaceC1400700mRd) {
            return "photo_moment";
        }
        return null;
    }

    public static final Uri LIZIZ(InterfaceC1400690mRc interfaceC1400690mRc) {
        Intrinsics.checkNotNullParameter(interfaceC1400690mRc, "<this>");
        IMomentPost iMomentPostLIZLLL = LIZLLL(interfaceC1400690mRc);
        if (iMomentPostLIZLLL instanceof InterfaceC1400810mRo) {
            return ((InterfaceC1400810mRo) iMomentPostLIZLLL).LJIJ(IMomentPost.SCENE.LOW_RES);
        }
        if (iMomentPostLIZLLL instanceof InterfaceC1400710mRe) {
            return ((InterfaceC1400710mRe) iMomentPostLIZLLL).LJIJI(IMomentPost.SCENE.LOW_RES);
        }
        if (iMomentPostLIZLLL instanceof InterfaceC1400700mRd) {
            return ((InterfaceC1400700mRd) iMomentPostLIZLLL).LJ(IMomentPost.SCENE.LOW_RES);
        }
        return null;
    }

    public static final boolean LIZJ(InterfaceC1400690mRc interfaceC1400690mRc) {
        Intrinsics.checkNotNullParameter(interfaceC1400690mRc, "<this>");
        if (!Intrinsics.areEqual(interfaceC1400690mRc, C1402590mUg.LIZJ) && !Intrinsics.areEqual(interfaceC1400690mRc, C1402600mUh.LIZJ) && !Intrinsics.areEqual(interfaceC1400690mRc, C1402610mUi.LIZJ)) {
            return false;
        }
        return true;
    }
}
