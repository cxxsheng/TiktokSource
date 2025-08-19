package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734680Sl5 extends C0SZ7 {
    public final List<String> LIZ;
    public final C734390Skc LIZIZ;
    public final C734690Sl6 LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C734680Sl5) {
            return CheckNpe.checkEqual(((C734680Sl5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ADVEditorTextStickerAbilityApi$TextRelatedStickerEditorData$TextStickerEditorData:%s,%s,%s,%s", LIZJ());
    }

    @Override // X.C0SZ7
    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C734680Sl5(List<String> text, C734390Skc textStyle, C734690Sl6 fontStyle, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
        this.LIZ = text;
        this.LIZIZ = textStyle;
        this.LIZJ = fontStyle;
        this.LIZLLL = z;
        this.LJ = (text.isEmpty() ^ true) && !z;
    }
}
