package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776160UPz {

    @SerializedName("improved_recover_hint")
    public final String LIZ;

    @SerializedName("improved_continue_hint")
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776160UPz) {
            return CheckNpe.checkEqual(((C776160UPz) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMStreakHintSettings$HintTextConfig:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C776160UPz() {
        this("再连续聊{NEED_DAYS}天，恢复{DAYS}天火花", "火花即将消失，去聊天点亮");
    }

    public C776160UPz(String improvedRecoverHint, String improvedContinueHint) {
        Intrinsics.checkNotNullParameter(improvedRecoverHint, "improvedRecoverHint");
        Intrinsics.checkNotNullParameter(improvedContinueHint, "improvedContinueHint");
        this.LIZ = improvedRecoverHint;
        this.LIZIZ = improvedContinueHint;
    }
}
