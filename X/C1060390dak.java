package X;

import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnStyle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060390dak implements InterfaceC374110Ees {
    public final PublishBtnStyle LIZ;
    public final C1060490dau LIZIZ;
    public final C1060500dav LIZJ;
    public final int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1060390dak) {
            return CheckNpe.checkEqual(((C1060390dak) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishBtnState:%s,%s,%s,%s", LIZIZ());
    }

    public C1060390dak(PublishBtnStyle btnStyle, C1060490dau updateParam, C1060500dav keyboardShowParam, int i) {
        Intrinsics.checkNotNullParameter(btnStyle, "btnStyle");
        Intrinsics.checkNotNullParameter(updateParam, "updateParam");
        Intrinsics.checkNotNullParameter(keyboardShowParam, "keyboardShowParam");
        this.LIZ = btnStyle;
        this.LIZIZ = updateParam;
        this.LIZJ = keyboardShowParam;
        this.LIZLLL = i;
    }

    public static C1060390dak LIZ(C1060390dak c1060390dak, PublishBtnStyle btnStyle, C1060490dau updateParam, C1060500dav keyboardShowParam, int i, int i2) {
        if ((i2 & 1) != 0) {
            btnStyle = c1060390dak.LIZ;
        }
        if ((i2 & 2) != 0) {
            updateParam = c1060390dak.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            keyboardShowParam = c1060390dak.LIZJ;
        }
        if ((i2 & 8) != 0) {
            i = c1060390dak.LIZLLL;
        }
        c1060390dak.getClass();
        Intrinsics.checkNotNullParameter(btnStyle, "btnStyle");
        Intrinsics.checkNotNullParameter(updateParam, "updateParam");
        Intrinsics.checkNotNullParameter(keyboardShowParam, "keyboardShowParam");
        return new C1060390dak(btnStyle, updateParam, keyboardShowParam, i);
    }
}
