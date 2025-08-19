package X;

import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17A8, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17A8 {
    public final PkPanelType LIZ;
    public final C17A5 LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17A8) {
            return CheckNpe.checkEqual(((C17A8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PkButtonStatus:%s,%s,%s,%s", LIZ());
    }

    public C17A8(PkPanelType type, C17A5 iconRes, String text, String wordType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(iconRes, "iconRes");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(wordType, "wordType");
        this.LIZ = type;
        this.LIZIZ = iconRes;
        this.LIZJ = text;
        this.LIZLLL = wordType;
    }
}
