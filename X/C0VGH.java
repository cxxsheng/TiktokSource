package X;

import com.ss.android.ugc.aweme.account.business.ui.KeyboardAction;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VGH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VGH implements C0V3H {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final KeyboardAction LIZLLL;

    public C0VGH() {
        this(null, 15);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VGH) {
            return CheckNpe.checkEqual(((C0VGH) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountEmailInputUIState:%s,%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0VGH(String str, int i) {
        int i2;
        KeyboardAction keyboardAction;
        str = (i & 1) != 0 ? "" : str;
        if ((i & 4) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        if ((i & 8) != 0) {
            keyboardAction = KeyboardAction.NONE;
        } else {
            keyboardAction = null;
        }
        this(str, false, i2, keyboardAction);
    }

    public C0VGH(String email, boolean z, int i, KeyboardAction keyboardAction) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(keyboardAction, "keyboardAction");
        this.LIZ = email;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = keyboardAction;
    }

    public static C0VGH LIZ(C0VGH c0vgh, String email, boolean z, int i, KeyboardAction keyboardAction, int i2) {
        if ((i2 & 1) != 0) {
            email = c0vgh.LIZ;
        }
        if ((i2 & 2) != 0) {
            z = c0vgh.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            i = c0vgh.LIZJ;
        }
        if ((i2 & 8) != 0) {
            keyboardAction = c0vgh.LIZLLL;
        }
        c0vgh.getClass();
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(keyboardAction, "keyboardAction");
        return new C0VGH(email, z, i, keyboardAction);
    }
}
