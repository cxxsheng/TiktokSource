package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Wg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2172308Wg {
    /* JADX WARN: Type inference failed for: r3v0, types: [X.08Wf] */
    public static C2172108We LIZ(Integer num, String str, List list, Boolean bool, int i) {
        String str2 = str;
        Integer num2 = num;
        Boolean bool2 = null;
        if ((i & 1) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 32) == 0) {
            bool2 = bool;
        }
        Integer num3 = num2;
        return new C2172108We((String) list.get(0), (String) list.get(1), (String) list.get(2), new Object(new C0D6F(num3, null, str2, null, bool2, null), new C0D6F(num3, null, str2, null, bool2, null), new C0D6F(num3, null, str2, null, bool2, null)) { // from class: X.08Wf

            @SerializedName("font_normal")
            public final C0D6F LIZ;

            @SerializedName("font_middle")
            public final C0D6F LIZIZ;

            @SerializedName("font_large")
            public final C0D6F LIZJ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C2172208Wf) {
                    return CheckNpe.checkEqual(((C2172208Wf) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("ExtraData:%s,%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(fontNormal, "fontNormal");
                Intrinsics.checkNotNullParameter(fontMiddle, "fontMiddle");
                Intrinsics.checkNotNullParameter(fontLarge, "fontLarge");
                this.LIZ = fontNormal;
                this.LIZIZ = fontMiddle;
                this.LIZJ = fontLarge;
            }
        });
    }
}
