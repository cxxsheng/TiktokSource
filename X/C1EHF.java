package X;

import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EHF, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EHF {
    public final float LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final TextStickerEditText.FillMode LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1EHF) {
            return CheckNpe.checkEqual(((C1EHF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentOfEachLineGenerateData:%s,%s,%s,%s,%s", LIZ());
    }

    public C1EHF(float f, String fontType, int i, TextStickerEditText.FillMode fontMode, int i2) {
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        this.LIZ = f;
        this.LIZIZ = fontType;
        this.LIZJ = i;
        this.LIZLLL = fontMode;
        this.LJ = i2;
    }
}
