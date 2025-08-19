package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFP, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SFP {
    public final C733290Siq LIZ;
    public final TextStickerModel LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SFP) {
            return CheckNpe.checkEqual(((C0SFP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextStickerModelV2:%s,%s", LIZIZ());
    }

    public final TextStickerModel LIZ() {
        return this.LIZIZ;
    }

    public /* synthetic */ C0SFP(TextStickerModel textStickerModel) {
        this(new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -1, 2047), textStickerModel);
    }

    public C0SFP(C733290Siq uiConfig, TextStickerModel bizModel) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        this.LIZ = uiConfig;
        this.LIZIZ = bizModel;
    }
}
