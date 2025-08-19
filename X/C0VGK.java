package X;

import com.ss.android.ugc.aweme.account.business.ui.OverseasKeyboardAction;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VGK, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VGK implements C0V3H {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final OverseasKeyboardAction LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0VGK() {
        String str = null;
        int i = 0;
        this(str, str, i, i, 63);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VGK) {
            return CheckNpe.checkEqual(((C0VGK) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountOverseasInputComponentUIState:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0VGK(String str, String str2, int i, int i2, int i3) {
        OverseasKeyboardAction overseasKeyboardAction;
        int i4 = i2;
        int i5 = i;
        String str3 = (i3 & 1) != 0 ? "" : str;
        String str4 = (i3 & 2) == 0 ? str2 : "";
        i5 = (i3 & 4) != 0 ? 1 : i5;
        i4 = (i3 & 16) != 0 ? 6 : i4;
        if ((i3 & 32) != 0) {
            overseasKeyboardAction = OverseasKeyboardAction.NONE;
        } else {
            overseasKeyboardAction = null;
        }
        this(str3, str4, i5, false, i4, overseasKeyboardAction);
    }

    public static C0VGK LIZ(C0VGK c0vgk, String str, boolean z, OverseasKeyboardAction overseasKeyboardAction, int i) {
        String hint;
        int i2;
        int i3;
        OverseasKeyboardAction keyboardAction = overseasKeyboardAction;
        boolean z2 = z;
        String text = str;
        if ((i & 1) != 0) {
            text = c0vgk.LIZ;
        }
        if ((i & 2) != 0) {
            hint = c0vgk.LIZIZ;
        } else {
            hint = null;
        }
        if ((i & 4) != 0) {
            i2 = c0vgk.LIZJ;
        } else {
            i2 = 0;
        }
        if ((i & 8) != 0) {
            z2 = c0vgk.LIZLLL;
        }
        if ((i & 16) != 0) {
            i3 = c0vgk.LJ;
        } else {
            i3 = 0;
        }
        if ((i & 32) != 0) {
            keyboardAction = c0vgk.LJFF;
        }
        c0vgk.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(keyboardAction, "keyboardAction");
        return new C0VGK(text, hint, i2, z2, i3, keyboardAction);
    }

    public C0VGK(String text, String hint, int i, boolean z, int i2, OverseasKeyboardAction keyboardAction) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(keyboardAction, "keyboardAction");
        this.LIZ = text;
        this.LIZIZ = hint;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = i2;
        this.LJFF = keyboardAction;
    }
}
