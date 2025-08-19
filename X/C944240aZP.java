package X;

import com.google.gson.annotations.SerializedName;
import com.huawei.searchabilitymanager.client.model.AttributeSet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aZP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944240aZP {

    @SerializedName("index")
    public final int LIZ;

    @SerializedName("room_id")
    public final String LIZIZ;

    @SerializedName("score")
    public final String LIZJ;

    @SerializedName(AttributeSet.CREATOR)
    public final boolean LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C944240aZP) {
            return CheckNpe.checkEqual(((C944240aZP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Point:%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C944240aZP() {
        this(0, "", "0", false);
    }

    public C944240aZP(int i, String roomId, String score, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(score, "score");
        this.LIZ = i;
        this.LIZIZ = roomId;
        this.LIZJ = score;
        this.LIZLLL = z;
    }
}
