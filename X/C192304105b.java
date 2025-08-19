package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192304105b {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final C959150axS LJ;
    public final C783620Uhp LJFF;
    public final C192307105e LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C192304105b) {
            return CheckNpe.checkEqual(((C192304105b) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecUserHorizontalListViewConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C192304105b(int i, String enterFrom, boolean z, int i2, C959150axS handleScrollConflictConfig, C783620Uhp c783620Uhp, C192307105e c192307105e, int i3) {
        C192307105e removeConfig = c192307105e;
        C783620Uhp titleConfig = c783620Uhp;
        z = (i3 & 4) != 0 ? false : z;
        if ((i3 & 8) != 0) {
            Context validTopActivity = ActivityStack.getValidTopActivity();
            i2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(validTopActivity == null ? AppContextManager.INSTANCE.getApplicationContext() : validTopActivity, R.color.Transparent);
        }
        handleScrollConflictConfig = (i3 & 16) != 0 ? new C959150axS(true) : handleScrollConflictConfig;
        titleConfig = (i3 & 32) != 0 ? new C783620Uhp(false, null, 0, false, null, 31) : titleConfig;
        removeConfig = (i3 & 64) != 0 ? new C192307105e(false, null, 7) : removeConfig;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(handleScrollConflictConfig, "handleScrollConflictConfig");
        Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
        Intrinsics.checkNotNullParameter(removeConfig, "removeConfig");
        this.LIZ = i;
        this.LIZIZ = enterFrom;
        this.LIZJ = z;
        this.LIZLLL = i2;
        this.LJ = handleScrollConflictConfig;
        this.LJFF = titleConfig;
        this.LJI = removeConfig;
    }
}
