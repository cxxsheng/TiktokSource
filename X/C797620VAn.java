package X;

import android.text.Spannable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.ui.PrivacyDialogShowScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797620VAn implements C0V3H {
    public final boolean LIZ;
    public final Spannable LIZIZ;
    public final Spannable LIZJ;
    public final PrivacyDialogShowScene LIZLLL;
    public final String LJ;
    public final Boolean LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C797620VAn() {
        this(false, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C797620VAn)) {
            return false;
        }
        C797620VAn c797620VAn = (C797620VAn) obj;
        return this.LIZ == c797620VAn.LIZ && Intrinsics.areEqual(this.LIZIZ, c797620VAn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c797620VAn.LIZJ) && this.LIZLLL == c797620VAn.LIZLLL && Intrinsics.areEqual(this.LJ, c797620VAn.LJ) && Intrinsics.areEqual(this.LJFF, c797620VAn.LJFF);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Spannable spannable = this.LIZIZ;
        int iHashCode = (i + (spannable == null ? 0 : spannable.hashCode())) * 31;
        Spannable spannable2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (spannable2 == null ? 0 : spannable2.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LJFF;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountPrivacyViewUIState(checked=");
        sb.append(this.LIZ);
        sb.append(", privacyViewSpannable=");
        sb.append((Object) this.LIZIZ);
        sb.append(", privacyDialogSpannable=");
        sb.append((Object) this.LIZJ);
        sb.append(", showDialogScene=");
        sb.append(this.LIZLLL);
        sb.append(", platform=");
        sb.append(this.LJ);
        sb.append(", shouldSetPadding=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C797620VAn(boolean z, Spannable spannable, Spannable spannable2, Boolean bool, int i) {
        PrivacyDialogShowScene privacyDialogShowScene;
        Spannable spannable3 = spannable2;
        Spannable spannable4 = spannable;
        boolean z2 = (i & 1) != 0 ? false : z;
        spannable4 = (i & 2) != 0 ? null : spannable4;
        spannable3 = (i & 4) != 0 ? null : spannable3;
        if ((i & 8) != 0) {
            privacyDialogShowScene = PrivacyDialogShowScene.NONE;
        } else {
            privacyDialogShowScene = null;
        }
        this(z2, spannable4, spannable3, privacyDialogShowScene, null, (i & 32) == 0 ? bool : null);
    }

    public static C797620VAn LIZ(C797620VAn c797620VAn, boolean z, PrivacyDialogShowScene privacyDialogShowScene, String str, int i) {
        Spannable spannable;
        Spannable spannable2;
        String str2 = str;
        PrivacyDialogShowScene showDialogScene = privacyDialogShowScene;
        boolean z2 = z;
        if ((i & 1) != 0) {
            z2 = c797620VAn.LIZ;
        }
        Boolean bool = null;
        if ((i & 2) != 0) {
            spannable = c797620VAn.LIZIZ;
        } else {
            spannable = null;
        }
        if ((i & 4) != 0) {
            spannable2 = c797620VAn.LIZJ;
        } else {
            spannable2 = null;
        }
        if ((i & 8) != 0) {
            showDialogScene = c797620VAn.LIZLLL;
        }
        if ((i & 16) != 0) {
            str2 = c797620VAn.LJ;
        }
        if ((i & 32) != 0) {
            bool = c797620VAn.LJFF;
        }
        c797620VAn.getClass();
        Intrinsics.checkNotNullParameter(showDialogScene, "showDialogScene");
        return new C797620VAn(z2, spannable, spannable2, showDialogScene, str2, bool);
    }

    public C797620VAn(boolean z, Spannable spannable, Spannable spannable2, PrivacyDialogShowScene showDialogScene, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(showDialogScene, "showDialogScene");
        this.LIZ = z;
        this.LIZIZ = spannable;
        this.LIZJ = spannable2;
        this.LIZLLL = showDialogScene;
        this.LJ = str;
        this.LJFF = bool;
    }
}
