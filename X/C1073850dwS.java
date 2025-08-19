package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073850dwS {
    public final String LIZ;

    public C1073850dwS() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentBottomInputPresenter$MobBean:%s", this.LIZ);
    }

    public C1073850dwS(int i) {
        this.LIZ = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1073850dwS)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1073850dwS) obj).LIZ}, new Object[]{this.LIZ});
    }
}
