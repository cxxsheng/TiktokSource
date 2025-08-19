package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SKR, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SKR implements C0SSG {
    public final int LIZ;
    public final Map<NLETrackSlot, TrackPanelSlotType> LIZIZ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SKR) {
            return CheckNpe.checkEqual(((C0SKR) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrackInfo$MixSlotTrackInfo:%s,%s", LIZLLL());
    }

    @Override // X.C0SSG
    public final int LIZIZ() {
        return this.LIZ;
    }

    @Override // X.C0SSG
    public final List<NLETrackSlot> LIZ() {
        return CollectionsKt___CollectionsKt.toList(this.LIZIZ.keySet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0SKR(int i, Map<NLETrackSlot, ? extends TrackPanelSlotType> slotList) {
        Intrinsics.checkNotNullParameter(slotList, "slotList");
        this.LIZ = i;
        this.LIZIZ = slotList;
    }

    public static C0SKR LIZJ(C0SKR c0skr, int i, Map slotList, int i2) {
        if ((i2 & 1) != 0) {
            i = c0skr.LIZ;
        }
        if ((i2 & 2) != 0) {
            slotList = c0skr.LIZIZ;
        }
        c0skr.getClass();
        Intrinsics.checkNotNullParameter(slotList, "slotList");
        return new C0SKR(i, slotList);
    }
}
