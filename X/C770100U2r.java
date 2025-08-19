package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770100U2r {
    public final PublishData LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final List<C0U4F> LJFF;
    public final UIEvent<C01J0> LJI;
    public final JediPairEvent<C0U4F, Boolean> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C770100U2r)) {
            return false;
        }
        C770100U2r c770100U2r = (C770100U2r) obj;
        return Intrinsics.areEqual(this.LIZ, c770100U2r.LIZ) && this.LIZIZ == c770100U2r.LIZIZ && this.LIZJ == c770100U2r.LIZJ && this.LIZLLL == c770100U2r.LIZLLL && this.LJ == c770100U2r.LJ && Intrinsics.areEqual(this.LJFF, c770100U2r.LJFF) && Intrinsics.areEqual(this.LJI, c770100U2r.LJI) && Intrinsics.areEqual(this.LJII, c770100U2r.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31;
        UIEvent<C01J0> uIEvent = this.LJI;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        JediPairEvent<C0U4F, Boolean> jediPairEvent = this.LJII;
        return iHashCode2 + (jediPairEvent != null ? jediPairEvent.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HorizontalHashTagStates(publishData=");
        sb.append(this.LIZ);
        sb.append(", isLoading=");
        sb.append(this.LIZIZ);
        sb.append(", hashTagListVisibility=");
        sb.append(this.LIZJ);
        sb.append(", tryShowGuide=");
        sb.append(this.LIZLLL);
        sb.append(", isEditorExpand=");
        sb.append(this.LJ);
        sb.append(", data=");
        sb.append(this.LJFF);
        sb.append(", refreshExpandButtonVisibilityEvent=");
        sb.append(this.LJI);
        sb.append(", interestGroupEntryData=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C770100U2r(PublishData publishData, boolean z, boolean z2, boolean z3, boolean z4, List<? extends C0U4F> data, UIEvent<C01J0> uIEvent, JediPairEvent<C0U4F, Boolean> jediPairEvent) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = publishData;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = data;
        this.LJI = uIEvent;
        this.LJII = jediPairEvent;
    }

    public static C770100U2r LIZ(C770100U2r c770100U2r, boolean z, boolean z2, boolean z3, boolean z4, List list, UIEvent uIEvent, JediPairEvent jediPairEvent, int i) {
        PublishData publishData;
        JediPairEvent jediPairEvent2 = jediPairEvent;
        UIEvent uIEvent2 = uIEvent;
        List data = list;
        boolean z5 = z4;
        boolean z6 = z3;
        boolean z7 = z2;
        boolean z8 = z;
        if ((i & 1) != 0) {
            publishData = c770100U2r.LIZ;
        } else {
            publishData = null;
        }
        if ((i & 2) != 0) {
            z8 = c770100U2r.LIZIZ;
        }
        if ((i & 4) != 0) {
            z7 = c770100U2r.LIZJ;
        }
        if ((i & 8) != 0) {
            z6 = c770100U2r.LIZLLL;
        }
        if ((i & 16) != 0) {
            z5 = c770100U2r.LJ;
        }
        if ((i & 32) != 0) {
            data = c770100U2r.LJFF;
        }
        if ((i & 64) != 0) {
            uIEvent2 = c770100U2r.LJI;
        }
        if ((i & 128) != 0) {
            jediPairEvent2 = c770100U2r.LJII;
        }
        c770100U2r.getClass();
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(data, "data");
        return new C770100U2r(publishData, z8, z7, z6, z5, data, uIEvent2, jediPairEvent2);
    }
}
