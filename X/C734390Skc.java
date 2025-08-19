package X;

import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Skc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734390Skc {
    public final TextStickerEditText.FillMode LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C734390Skc) {
            return CheckNpe.checkEqual(((C734390Skc) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ADVEditorTextStickerAbilityApi$TextStyle:%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C734390Skc(TextStickerEditText.FillMode fillMode, int i, int i2) {
        this(fillMode, i, i2, 1.0f);
    }

    public C734390Skc(TextStickerEditText.FillMode mode, int i, int i2, float f) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.LIZ = mode;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
    }

    public static C734390Skc LIZ(C734390Skc c734390Skc, TextStickerEditText.FillMode mode, int i, int i2, int i3) {
        float f;
        if ((i3 & 1) != 0) {
            mode = c734390Skc.LIZ;
        }
        if ((i3 & 2) != 0) {
            i = c734390Skc.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i2 = c734390Skc.LIZJ;
        }
        if ((i3 & 8) != 0) {
            f = c734390Skc.LIZLLL;
        } else {
            f = 0.0f;
        }
        c734390Skc.getClass();
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new C734390Skc(mode, i, i2, f);
    }
}
