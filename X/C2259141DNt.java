package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259141DNt {
    public final MusicBuzModel LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2259141DNt)) {
            return false;
        }
        C2259141DNt c2259141DNt = (C2259141DNt) obj;
        return Intrinsics.areEqual(this.LIZ, c2259141DNt.LIZ) && this.LIZIZ == c2259141DNt.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2259141DNt.LIZJ) && this.LIZLLL == c2259141DNt.LIZLLL && this.LJ == c2259141DNt.LJ;
    }

    public final int hashCode() {
        MusicBuzModel musicBuzModel = this.LIZ;
        int iHashCode = (((musicBuzModel == null ? 0 : musicBuzModel.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectedState(buzModel=");
        sb.append(this.LIZ);
        sb.append(", canCancel=");
        sb.append(this.LIZIZ);
        sb.append(", cancelToast=");
        sb.append(this.LIZJ);
        sb.append(", usingCut=");
        sb.append(this.LIZLLL);
        sb.append(", canCut=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2259141DNt(MusicBuzModel musicBuzModel, String str, boolean z, boolean z2, boolean z3) {
        this.LIZ = musicBuzModel;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
