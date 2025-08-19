package X;

import com.google.gson.annotations.SerializedName;
import com.minigame.merge.miniapp.business.goldcoin.PopBoxType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1412905Ye {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1412905Ye) {
            return CheckNpe.checkEqual(((C1412905Ye) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopBox:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1412905Ye() {
        this(PopBoxType.NONE.getType(), "");
    }

    public C1412905Ye(int i, String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.LIZ = i;
        this.LIZIZ = description;
    }
}
