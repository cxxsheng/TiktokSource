package X;

import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ShE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732290ShE {
    public final C733290Siq LIZ;
    public final TextTemplateStickerModel LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C732290ShE) {
            return CheckNpe.checkEqual(((C732290ShE) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextTemplateStickerModelV2:%s,%s", LIZIZ());
    }

    public final TextTemplateStickerModel LIZ() {
        return this.LIZIZ;
    }

    public C732290ShE(C733290Siq uiConfig, TextTemplateStickerModel bizModel) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        this.LIZ = uiConfig;
        this.LIZIZ = bizModel;
    }
}
