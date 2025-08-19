package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061330dcG {
    public final InterfaceC1061360dcJ LIZ;
    public final InputFunctionConfig LIZIZ;
    public final String LIZJ;
    public final InterfaceC1055600dT1 LIZLLL;
    public final CommentColorMode LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1061330dcG)) {
            return false;
        }
        C1061330dcG c1061330dcG = (C1061330dcG) obj;
        return Intrinsics.areEqual(this.LIZ, c1061330dcG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1061330dcG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1061330dcG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1061330dcG.LIZLLL) && this.LJ == c1061330dcG.LJ && this.LJFF == c1061330dcG.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InputFunctionConfig inputFunctionConfig = this.LIZIZ;
        int iHashCode2 = (iHashCode + (inputFunctionConfig == null ? 0 : inputFunctionConfig.hashCode())) * 31;
        String str = this.LIZJ;
        return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentOpenAlbumParam(cmtContext=");
        sb.append(this.LIZ);
        sb.append(", inputConfig=");
        sb.append(this.LIZIZ);
        sb.append(", cmtTipsName=");
        sb.append(this.LIZJ);
        sb.append(", callback=");
        sb.append(this.LIZLLL);
        sb.append(", colorMode=");
        sb.append(this.LJ);
        sb.append(", LivePhotoEnable=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1061330dcG(AbstractC1053660dPt cmtContext, InputFunctionConfig inputFunctionConfig, String str, InterfaceC1055600dT1 callback, CommentColorMode colorMode, boolean z) {
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        this.LIZ = cmtContext;
        this.LIZIZ = inputFunctionConfig;
        this.LIZJ = str;
        this.LIZLLL = callback;
        this.LJ = colorMode;
        this.LJFF = z;
    }
}
