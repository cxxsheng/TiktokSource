package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.model.HashTagStickerBizModel;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SsB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739080SsB {
    public final C733290Siq LIZ;
    public final HashTagStickerBizModel LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C739080SsB) {
            return CheckNpe.checkEqual(((C739080SsB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HashTagStickerModel:%s,%s", LIZ());
    }

    public C739080SsB(C733290Siq uiConfig, HashTagStickerBizModel bizModel) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        this.LIZ = uiConfig;
        this.LIZIZ = bizModel;
    }
}
