package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFO, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SFO {
    public final C733290Siq LIZ;
    public final InfoStickerBizModel LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SFO) {
            return CheckNpe.checkEqual(((C0SFO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfoStickerModel:%s,%s", LIZIZ());
    }

    public C0SFO(C733290Siq uiConfig, InfoStickerBizModel bizModel) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        this.LIZ = uiConfig;
        this.LIZIZ = bizModel;
    }

    public static C0SFO LIZ(C0SFO c0sfo, C733290Siq uiConfig) {
        InfoStickerBizModel bizModel = c0sfo.LIZIZ;
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        return new C0SFO(uiConfig, bizModel);
    }
}
