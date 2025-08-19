package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423690Gce {
    public static final boolean LIZ(AbstractC423750Gck abstractC423750Gck) {
        boolean z;
        String strLJII;
        Intrinsics.checkNotNullParameter(abstractC423750Gck, "<this>");
        if ((abstractC423750Gck instanceof C423680Gcd) && (strLJII = C699860RQn.LJII(((C423680Gcd) abstractC423750Gck).LIZ.getExtra(), "ai_creation_ad_url")) != null && strLJII.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }
}
