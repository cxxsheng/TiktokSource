package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ui3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718400ui3 {

    @SerializedName(ProfileManager.VERSION)
    public final String LIZ;

    @SerializedName("2")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1718400ui3) {
            return CheckNpe.checkEqual(((C1718400ui3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InputHintTextConfig:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1718400ui3() {
        this("输入你的问题..", "点上方按钮马上问");
    }

    public C1718400ui3(String textConsult, String textQuestion) {
        Intrinsics.checkNotNullParameter(textConsult, "textConsult");
        Intrinsics.checkNotNullParameter(textQuestion, "textQuestion");
        this.LIZ = textConsult;
        this.LIZIZ = textQuestion;
    }
}
