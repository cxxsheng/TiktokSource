package X;

import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418320GLr {
    public final EditPageSlideEffectMobModel LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditAIStickerInitData:%s", this.LIZ);
    }

    public C418320GLr(EditPageSlideEffectMobModel editSlideModel) {
        Intrinsics.checkNotNullParameter(editSlideModel, "editSlideModel");
        this.LIZ = editSlideModel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418320GLr)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C418320GLr) obj).LIZ}, new Object[]{this.LIZ});
    }
}
