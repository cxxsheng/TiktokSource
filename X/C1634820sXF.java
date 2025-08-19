package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sXF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634820sXF {
    public final IText LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final IBaseUser LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1634820sXF) {
            return CheckNpe.checkEqual(((C1634820sXF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextPrivilegeInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1634820sXF(IText text, int i, int i2, IBaseUser user, String finishSelfSchema, Map<String, String> trackingMap) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(finishSelfSchema, "finishSelfSchema");
        Intrinsics.checkNotNullParameter(trackingMap, "trackingMap");
        this.LIZ = text;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = user;
        this.LJ = finishSelfSchema;
        this.LJFF = trackingMap;
    }
}
