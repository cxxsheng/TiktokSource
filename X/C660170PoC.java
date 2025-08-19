package X;

import android.app.Activity;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.soloktv.view.FakeViewRoot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660170PoC extends AbstractC660220PoH {
    public final Activity LIZ;
    public final C653900Pe5 LIZIZ;
    public final FakeViewRoot LIZJ;
    public final int LIZLLL;
    public final C660770PpA LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C660170PoC)) {
            return false;
        }
        C660170PoC c660170PoC = (C660170PoC) obj;
        return Intrinsics.areEqual(this.LIZ, c660170PoC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c660170PoC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c660170PoC.LIZJ) && this.LIZLLL == c660170PoC.LIZLLL && Intrinsics.areEqual(this.LJ, c660170PoC.LJ);
    }

    public final int hashCode() {
        Activity activity = this.LIZ;
        int iHashCode = (activity == null ? 0 : activity.hashCode()) * 31;
        C653900Pe5 c653900Pe5 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c653900Pe5 == null ? 0 : c653900Pe5.hashCode())) * 31;
        FakeViewRoot fakeViewRoot = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (fakeViewRoot == null ? 0 : fakeViewRoot.hashCode())) * 31) + this.LIZLLL) * 31;
        C660770PpA c660770PpA = this.LJ;
        return iHashCode3 + (c660770PpA != null ? c660770PpA.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Init(activity=");
        sb.append(this.LIZ);
        sb.append(", compositionModel=");
        sb.append(this.LIZIZ);
        sb.append(", rootContainer=");
        sb.append(this.LIZJ);
        sb.append(", timelineType=");
        sb.append(this.LIZLLL);
        sb.append(", templateModel=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C660170PoC(Activity activity, C653900Pe5 c653900Pe5, FakeViewRoot fakeViewRoot, int i, C660770PpA c660770PpA, int i2) {
        fakeViewRoot = (i2 & 4) != 0 ? null : fakeViewRoot;
        i = (i2 & 8) != 0 ? SoloKtvTimelineManager.LJJIJIL : i;
        c660770PpA = (i2 & 16) != 0 ? null : c660770PpA;
        this.LIZ = activity;
        this.LIZIZ = c653900Pe5;
        this.LIZJ = fakeViewRoot;
        this.LIZLLL = i;
        this.LJ = c660770PpA;
    }
}
