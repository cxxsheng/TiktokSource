package X;

import com.ss.android.ugc.aweme.account.business.ui.KeyboardAction;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VGI, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VGI implements C0V3H {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final KeyboardAction LJ;

    public C0VGI() {
        this(null, 31);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VGI) {
            return CheckNpe.checkEqual(((C0VGI) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountPasswordInputUIState:%s,%s,%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0VGI(String str, int i) {
        String str2;
        String str3 = str;
        if ((i & 2) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        this(false, str2, false, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? KeyboardAction.NONE : null);
    }

    public C0VGI(boolean z, String passwordValue, boolean z2, String hintText, KeyboardAction keyboardAction) {
        Intrinsics.checkNotNullParameter(passwordValue, "passwordValue");
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        Intrinsics.checkNotNullParameter(keyboardAction, "keyboardAction");
        this.LIZ = z;
        this.LIZIZ = passwordValue;
        this.LIZJ = z2;
        this.LIZLLL = hintText;
        this.LJ = keyboardAction;
    }

    public static C0VGI LIZ(C0VGI c0vgi, boolean z, String str, boolean z2, KeyboardAction keyboardAction, int i) {
        String hintText;
        KeyboardAction keyboardAction2 = keyboardAction;
        boolean z3 = z2;
        String passwordValue = str;
        boolean z4 = z;
        if ((i & 1) != 0) {
            z4 = c0vgi.LIZ;
        }
        if ((i & 2) != 0) {
            passwordValue = c0vgi.LIZIZ;
        }
        if ((i & 4) != 0) {
            z3 = c0vgi.LIZJ;
        }
        if ((i & 8) != 0) {
            hintText = c0vgi.LIZLLL;
        } else {
            hintText = null;
        }
        if ((i & 16) != 0) {
            keyboardAction2 = c0vgi.LJ;
        }
        c0vgi.getClass();
        Intrinsics.checkNotNullParameter(passwordValue, "passwordValue");
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        Intrinsics.checkNotNullParameter(keyboardAction2, "keyboardAction");
        return new C0VGI(z4, passwordValue, z3, hintText, keyboardAction2);
    }
}
