package X;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0drx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071060drx {
    public final Context LIZ;
    public final Emoji LIZIZ;
    public final List<CommentImageStruct> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final CommentColorMode LJIIIIZZ;
    public final C1071070dry LJIIIZ;
    public final boolean LJIIJ;
    public final Function0<Unit> LJIIJJI;
    public final Function0<Boolean> LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1071060drx)) {
            return false;
        }
        C1071060drx c1071060drx = (C1071060drx) obj;
        return Intrinsics.areEqual(this.LIZ, c1071060drx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1071060drx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1071060drx.LIZJ) && this.LIZLLL == c1071060drx.LIZLLL && this.LJ == c1071060drx.LJ && this.LJFF == c1071060drx.LJFF && this.LJI == c1071060drx.LJI && Intrinsics.areEqual(this.LJII, c1071060drx.LJII) && this.LJIIIIZZ == c1071060drx.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1071060drx.LJIIIZ) && this.LJIIJ == c1071060drx.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1071060drx.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1071060drx.LJIIL);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        Emoji emoji = this.LIZIZ;
        int iHashCode2 = (iHashCode + (emoji == null ? 0 : emoji.hashCode())) * 31;
        List<CommentImageStruct> list = this.LIZJ;
        int iHashCode3 = (((((((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str = this.LJII;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        C1071070dry c1071070dry = this.LJIIIZ;
        int iHashCode5 = (((iHashCode4 + (c1071070dry == null ? 0 : c1071070dry.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        Function0<Unit> function0 = this.LJIIJJI;
        return ((iHashCode5 + (function0 != null ? function0.hashCode() : 0)) * 31) + this.LJIIL.hashCode();
    }

    public final String toString() {
        return "DetailTailSpanParams(context=" + this.LIZ + ", emoji=" + this.LIZIZ + ", imageList=" + this.LIZJ + ", hasVideo=" + this.LIZLLL + ", hasAudio=" + this.LJ + ", startIndex=" + this.LJFF + ", endIndex=" + this.LJI + ", enterFrom=" + this.LJII + ", colorMode=" + this.LJIIIIZZ + ", params=" + this.LJIIIZ + ", isMergeNegativeScene=" + this.LJIIJ + ", onDetailTailSpanClick=" + this.LJIIJJI + ", onInterceptDetailSpanClick=" + this.LJIIL + ')';
    }

    public C1071060drx(Context context, Emoji emoji, List<CommentImageStruct> list, boolean z, boolean z2, int i, int i2, String str, CommentColorMode colorMode, C1071070dry c1071070dry, boolean z3, Function0<Unit> function0, Function0<Boolean> onInterceptDetailSpanClick) {
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        Intrinsics.checkNotNullParameter(onInterceptDetailSpanClick, "onInterceptDetailSpanClick");
        this.LIZ = context;
        this.LIZIZ = emoji;
        this.LIZJ = list;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = str;
        this.LJIIIIZZ = colorMode;
        this.LJIIIZ = c1071070dry;
        this.LJIIJ = z3;
        this.LJIIJJI = function0;
        this.LJIIL = onInterceptDetailSpanClick;
    }

    public /* synthetic */ C1071060drx(Context context, Emoji emoji, List list, boolean z, boolean z2, int i, int i2, String str, CommentColorMode commentColorMode, C1071070dry c1071070dry, boolean z3, Function0 function0, int i3) {
        this(context, emoji, (List<CommentImageStruct>) list, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2, i, i2, str, commentColorMode, (i3 & 512) != 0 ? null : c1071070dry, (i3 & 1024) != 0 ? false : z3, (Function0<Unit>) ((i3 & 2048) != 0 ? null : function0), (i3 & 4096) != 0 ? AFLambdaS322S0000000_24.get$arr$(62) : null);
    }
}
