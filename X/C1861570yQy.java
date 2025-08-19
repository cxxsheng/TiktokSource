package X;

import Y.AObjectS173S0100000_36;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861570yQy {
    public final FragmentActivity LIZ;
    public final Function0<Unit> LIZIZ;
    public final SessionListUserActiveViewModel LIZJ;
    public final AObjectS173S0100000_36 LIZLLL;

    public final boolean LIZ(String str) {
        GroupActiveInfo groupActiveInfoAl1;
        if (str == null || (groupActiveInfoAl1 = this.LIZJ.al1(str)) == null) {
            return false;
        }
        boolean online = groupActiveInfoAl1.getOnline();
        String toastContent = groupActiveInfoAl1.getToastContent();
        if (!online || TextUtils.isEmpty(toastContent)) {
            return false;
        }
        return true;
    }

    public C1861570yQy(FragmentActivity activity, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = activity;
        this.LIZIZ = callback;
        this.LIZJ = C504990JkU.LIZ(activity);
        this.LIZLLL = new AObjectS173S0100000_36(this, 76);
    }

    public final boolean LIZIZ(String str, String str2) {
        if (!C568800MCl.LJ() || str == null) {
            return false;
        }
        long jLJ = C522410KUa.LJ(str);
        if (jLJ == -1 || str2 == null) {
            return false;
        }
        Long lCl1 = this.LIZJ.cl1(jLJ, str2);
        if (lCl1 == null) {
            lCl1 = 0L;
        }
        return UserActiveStatusManager.LJJIFFI(lCl1.longValue()).getFirst().booleanValue();
    }
}
