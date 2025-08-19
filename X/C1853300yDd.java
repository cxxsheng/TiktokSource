package X;

import Y.AObjectS173S0100000_36;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853300yDd {
    public final FragmentActivity LIZ;
    public final ConcurrentHashMap<String, C1853330yDg> LIZIZ;
    public final ConcurrentHashMap<String, C1853330yDg> LIZJ;
    public final SessionListUserActiveViewModel LIZLLL;
    public final AObjectS173S0100000_36 LJ;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.util.List<X.C1853330yDg> r8, java.util.List<X.C1853330yDg> r9) {
        /*
            r7 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r6 = r8.iterator()
        L9:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L50
            java.lang.Object r4 = r6.next()
            r3 = r4
            X.0yDg r3 = (X.C1853330yDg) r3
            int r1 = r3.LIZLLL
            r0 = 20
            if (r1 != r0) goto L45
            java.lang.String r1 = r3.LIZ
            if (r1 == 0) goto L43
            com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel r0 = r7.LIZLLL
            com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo r0 = r0.al1(r1)
            if (r0 == 0) goto L43
            boolean r1 = r0.getOnline()
            java.lang.String r0 = r0.getToastContent()
            if (r1 == 0) goto L43
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L43
            r1 = 1
        L39:
            boolean r0 = r3.LJII
            if (r1 == r0) goto L9
            r3.LJII = r1
            r5.add(r4)
            goto L9
        L43:
            r1 = 0
            goto L39
        L45:
            java.lang.String r2 = r3.LIZIZ
            int r1 = r3.LJI
            java.lang.String r0 = r3.LIZ
            boolean r1 = r7.LIZ(r1, r2, r0)
            goto L39
        L50:
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            r9.addAll(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1853300yDd.LIZIZ(java.util.List, java.util.List):void");
    }

    public C1853300yDd(FragmentActivity activity, ConcurrentHashMap<String, C1853330yDg> unreadSessionMap, ConcurrentHashMap<String, C1853330yDg> recentlySessionMap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(unreadSessionMap, "unreadSessionMap");
        Intrinsics.checkNotNullParameter(recentlySessionMap, "recentlySessionMap");
        this.LIZ = activity;
        this.LIZIZ = unreadSessionMap;
        this.LIZJ = recentlySessionMap;
        this.LIZLLL = C504990JkU.LIZ(activity);
        this.LJ = new AObjectS173S0100000_36(this, 57);
    }

    public final boolean LIZ(int i, String str, String str2) {
        if (!C568800MCl.LJ() || i > 0 || str == null) {
            return false;
        }
        long jLJ = C522410KUa.LJ(str);
        if (jLJ == -1 || str2 == null) {
            return false;
        }
        Long lCl1 = this.LIZLLL.cl1(jLJ, str2);
        if (lCl1 == null) {
            lCl1 = 0L;
        }
        return UserActiveStatusManager.LJJIFFI(lCl1.longValue()).getFirst().booleanValue();
    }
}
