package X;

import android.view.Window;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19649911na {
    public final int LIZ;
    public final boolean LIZIZ;
    public final AudienceReverseBtnConfig.BtnUIStyle LIZJ;
    public final C19602811fz LIZLLL;
    public final boolean LJ;
    public final Window LJFF;

    public C19649911na() {
        this(false, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19649911na)) {
            return false;
        }
        C19649911na c19649911na = (C19649911na) obj;
        return this.LIZ == c19649911na.LIZ && this.LIZIZ == c19649911na.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19649911na.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19649911na.LIZLLL) && this.LJ == c19649911na.LJ && Intrinsics.areEqual(this.LJFF, c19649911na.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Window window = this.LJFF;
        return iHashCode + (window == null ? 0 : window.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleBarUIStyle(titleBarTopMargin=");
        sb.append(this.LIZ);
        sb.append(", closeBtnVisible=");
        sb.append(this.LIZIZ);
        sb.append(", reverseBtnUIStyle=");
        sb.append(this.LIZJ);
        sb.append(", downloadBtnUIStyle=");
        sb.append(this.LIZLLL);
        sb.append(", enableStatusBarShow=");
        sb.append(this.LJ);
        sb.append(", window=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19649911na(boolean z, int i) {
        AudienceReverseBtnConfig.BtnUIStyle btnUIStyle;
        boolean z2 = (i & 2) != 0 ? false : z;
        if ((i & 4) != 0) {
            btnUIStyle = new AudienceReverseBtnConfig.BtnUIStyle(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        } else {
            btnUIStyle = null;
        }
        this(0, z2, btnUIStyle, (i & 8) != 0 ? new C19602811fz(0, 0, 0, 0, NitaOptAB.OPEN_ALL) : null, false, null);
    }

    public C19649911na(int i, boolean z, AudienceReverseBtnConfig.BtnUIStyle reverseBtnUIStyle, C19602811fz downloadBtnUIStyle, boolean z2, Window window) {
        Intrinsics.checkNotNullParameter(reverseBtnUIStyle, "reverseBtnUIStyle");
        Intrinsics.checkNotNullParameter(downloadBtnUIStyle, "downloadBtnUIStyle");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = reverseBtnUIStyle;
        this.LIZLLL = downloadBtnUIStyle;
        this.LJ = z2;
        this.LJFF = window;
    }
}
