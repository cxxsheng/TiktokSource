package X;

import android.os.Bundle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0OUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624520OUt {
    public String LIZ;
    public Bundle LIZIZ;

    public C624520OUt() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C624520OUt) {
            return CheckNpe.checkEqual(((C624520OUt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterRoomInfo:%s,%s", LIZ());
    }

    public C624520OUt(int i) {
        Bundle bundle = new Bundle();
        this.LIZ = "UNKNOW";
        this.LIZIZ = bundle;
    }
}
