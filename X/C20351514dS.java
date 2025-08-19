package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.ugc.aweme.LabelCandidate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14dS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20351514dS extends C14FV {
    public static final C20351514dS LIZ = new C20351514dS();

    /* JADX WARN: Removed duplicated region for block: B:44:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d3  */
    @Override // X.C14FR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.C1672530tW4 r19) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20351514dS.LIZIZ(X.0tW4):boolean");
    }

    @Override // X.C14FV, X.C14FR
    public final boolean LJIIL(Aweme aweme, String str, LabelCandidate labelCandidate) {
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        if (!super.LJIIL(aweme, str, labelCandidate) || aweme == null) {
            return false;
        }
        if (!C20351814dV.LIZ(aweme) && !PrivacyPermissionService.LIZIZ.LJJIJIL(aweme)) {
            return false;
        }
        return true;
    }
}
