package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SS9, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SS9 implements C0SSG {
    public final int LIZ;
    public final NLETrackType LIZIZ;
    public final List<NLETrackSlot> LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SS9) {
            return CheckNpe.checkEqual(((C0SS9) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrackInfo$NormalTrackInfo:%s,%s,%s", LIZJ());
    }

    @Override // X.C0SSG
    public final List<NLETrackSlot> LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0SSG
    public final int LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0SS9(int i, NLETrackType trackType, List<? extends NLETrackSlot> slotList) {
        Intrinsics.checkNotNullParameter(trackType, "trackType");
        Intrinsics.checkNotNullParameter(slotList, "slotList");
        this.LIZ = i;
        this.LIZIZ = trackType;
        this.LIZJ = slotList;
    }
}
