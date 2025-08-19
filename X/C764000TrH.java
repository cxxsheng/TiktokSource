package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TrH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764000TrH {
    public final UIEvent<String> LIZ;
    public final UIEvent<UrlModel> LIZIZ;
    public final UIEvent<Boolean> LIZJ;
    public final UIEvent<String> LIZLLL;
    public final UIEvent<C760110Tl0> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C764000TrH)) {
            return false;
        }
        C764000TrH c764000TrH = (C764000TrH) obj;
        return Intrinsics.areEqual(this.LIZ, c764000TrH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c764000TrH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c764000TrH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c764000TrH.LIZLLL) && Intrinsics.areEqual(this.LJ, c764000TrH.LJ);
    }

    public final int hashCode() {
        UIEvent<String> uIEvent = this.LIZ;
        int iHashCode = (uIEvent == null ? 0 : uIEvent.hashCode()) * 31;
        UIEvent<UrlModel> uIEvent2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Boolean> uIEvent3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        UIEvent<String> uIEvent4 = this.LIZLLL;
        return ((iHashCode3 + (uIEvent4 != null ? uIEvent4.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JingXuanVideoCoverStates(coverPath=");
        sb.append(this.LIZ);
        sb.append(", coverUrlModel=");
        sb.append(this.LIZIZ);
        sb.append(", edited=");
        sb.append(this.LIZJ);
        sb.append(", recommendCoverPath=");
        sb.append(this.LIZLLL);
        sb.append(", coverInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C764000TrH(UIEvent<String> uIEvent, UIEvent<UrlModel> uIEvent2, UIEvent<Boolean> uIEvent3, UIEvent<String> uIEvent4, UIEvent<C760110Tl0> coverInfo) {
        Intrinsics.checkNotNullParameter(coverInfo, "coverInfo");
        this.LIZ = uIEvent;
        this.LIZIZ = uIEvent2;
        this.LIZJ = uIEvent3;
        this.LIZLLL = uIEvent4;
        this.LJ = coverInfo;
    }

    public static C764000TrH LIZ(C764000TrH c764000TrH, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, int i) {
        UIEvent<String> uIEvent5;
        UIEvent coverInfo = uIEvent4;
        UIEvent uIEvent6 = uIEvent3;
        UIEvent uIEvent7 = uIEvent2;
        UIEvent uIEvent8 = uIEvent;
        if ((i & 1) != 0) {
            uIEvent8 = c764000TrH.LIZ;
        }
        if ((i & 2) != 0) {
            uIEvent7 = c764000TrH.LIZIZ;
        }
        if ((i & 4) != 0) {
            uIEvent6 = c764000TrH.LIZJ;
        }
        if ((i & 8) != 0) {
            uIEvent5 = c764000TrH.LIZLLL;
        } else {
            uIEvent5 = null;
        }
        if ((i & 16) != 0) {
            coverInfo = c764000TrH.LJ;
        }
        c764000TrH.getClass();
        Intrinsics.checkNotNullParameter(coverInfo, "coverInfo");
        return new C764000TrH(uIEvent8, uIEvent7, uIEvent6, uIEvent5, coverInfo);
    }
}
