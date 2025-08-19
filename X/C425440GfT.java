package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GfT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425440GfT {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final C416920GGh LJ;
    public final UIEvent<Unit> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C425440GfT)) {
            return false;
        }
        C425440GfT c425440GfT = (C425440GfT) obj;
        return Intrinsics.areEqual(this.LIZ, c425440GfT.LIZ) && this.LIZIZ == c425440GfT.LIZIZ && this.LIZJ == c425440GfT.LIZJ && this.LIZLLL == c425440GfT.LIZLLL && Intrinsics.areEqual(this.LJ, c425440GfT.LJ) && Intrinsics.areEqual(this.LJFF, c425440GfT.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        C416920GGh c416920GGh = this.LJ;
        int iHashCode2 = (iHashCode + (c416920GGh == null ? 0 : c416920GGh.hashCode())) * 31;
        UIEvent<Unit> uIEvent = this.LJFF;
        return iHashCode2 + (uIEvent != null ? uIEvent.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAILivePhotoBottomLoadingPanelStates(originalImagePath=");
        sb.append(this.LIZ);
        sb.append(", progress=");
        sb.append(this.LIZIZ);
        sb.append(", estimatedMinutes=");
        sb.append(this.LIZJ);
        sb.append(", taskStatus=");
        sb.append(this.LIZLLL);
        sb.append(", retryData=");
        sb.append(this.LJ);
        sb.append(", doBackAnimationEvent=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C425440GfT(String str, int i, int i2, int i3, C416920GGh c416920GGh, UIEvent<Unit> uIEvent) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = c416920GGh;
        this.LJFF = uIEvent;
    }

    public static C425440GfT LIZ(C425440GfT c425440GfT, String str, int i, int i2, int i3, C416920GGh c416920GGh, UIEvent uIEvent, int i4) {
        UIEvent uIEvent2 = uIEvent;
        C416920GGh c416920GGh2 = c416920GGh;
        int i5 = i3;
        int i6 = i2;
        int i7 = i;
        String str2 = str;
        if ((i4 & 1) != 0) {
            str2 = c425440GfT.LIZ;
        }
        if ((i4 & 2) != 0) {
            i7 = c425440GfT.LIZIZ;
        }
        if ((i4 & 4) != 0) {
            i6 = c425440GfT.LIZJ;
        }
        if ((i4 & 8) != 0) {
            i5 = c425440GfT.LIZLLL;
        }
        if ((i4 & 16) != 0) {
            c416920GGh2 = c425440GfT.LJ;
        }
        if ((i4 & 32) != 0) {
            uIEvent2 = c425440GfT.LJFF;
        }
        c425440GfT.getClass();
        return new C425440GfT(str2, i7, i6, i5, c416920GGh2, uIEvent2);
    }
}
