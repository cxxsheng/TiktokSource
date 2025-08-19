package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uhp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783620Uhp {
    public final boolean LIZ;
    public final Pair<Integer, Float> LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public C783620Uhp() {
        this(false, null, 0, false, null, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C783620Uhp) {
            return CheckNpe.checkEqual(((C783620Uhp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecUserHorizontalListTitleConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C783620Uhp(boolean z, Pair textSize, int i, boolean z2, String titleText, int i2) {
        z = (i2 & 1) != 0 ? false : z;
        textSize = (i2 & 2) != 0 ? new Pair(2, Float.valueOf(12.0f)) : textSize;
        if ((i2 & 4) != 0) {
            Context validTopActivity = ActivityStack.getValidTopActivity();
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(validTopActivity == null ? AppContextManager.INSTANCE.getApplicationContext() : validTopActivity, R.color.__res_0x7f06028d);
        }
        z2 = (i2 & 8) != 0 ? false : z2;
        titleText = (i2 & 16) != 0 ? AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115666) : titleText;
        Intrinsics.checkNotNullParameter(textSize, "textSize");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.LIZ = z;
        this.LIZIZ = textSize;
        this.LIZJ = i;
        this.LIZLLL = z2;
        this.LJ = titleText;
    }
}
