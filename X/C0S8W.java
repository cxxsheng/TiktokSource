package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S8W, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S8W extends AbstractC727990SaI {
    public final StickerItemModel LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0S8W) {
            return CheckNpe.checkEqual(((C0S8W) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobClickEvent$RestoreFailed:%s,%s", LIZ());
    }

    public C0S8W(StickerItemModel model, String path) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = model;
        this.LIZIZ = path;
    }
}
