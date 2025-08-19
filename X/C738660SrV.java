package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.mention.model.MentionStickerBizModel;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738660SrV {
    public final C733290Siq LIZ;
    public final MentionStickerBizModel LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C738660SrV) {
            return CheckNpe.checkEqual(((C738660SrV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MentionStickerModel:%s,%s", LIZ());
    }

    public C738660SrV(C733290Siq uiConfig, MentionStickerBizModel bizModel) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        this.LIZ = uiConfig;
        this.LIZIZ = bizModel;
    }
}
