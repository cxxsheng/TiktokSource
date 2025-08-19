package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948440agB {
    public final Function0<Boolean> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function0<C948750agg> LIZJ;
    public final Function0<Integer> LIZLLL;
    public final Function0<String> LJ;
    public final Function0<Boolean> LJFF;
    public final Function0<Boolean> LJI;
    public final Function0<String> LJII;
    public final Function0<String> LJIIIIZZ;
    public final Function0<Long> LJIIIZ;
    public final Boolean LJIIJ;
    public final Function0<Boolean> LJIIJJI;

    public C948440agB() {
        throw null;
    }

    public C948440agB(Function0 isFirstOne, Function0 publish, Function0 data, Function0 count, Function0 function0, Function0 hideAllHistory, Function0 function02, Function0 roomIdStr, Function0 function03, Function0 function04, Boolean bool, Function0 isHide, int i) {
        function0 = (i & 16) != 0 ? null : function0;
        function02 = (i & 64) != 0 ? null : function02;
        function03 = (i & 256) != 0 ? null : function03;
        function04 = (i & 512) != 0 ? null : function04;
        bool = (i & 1024) != 0 ? null : bool;
        Intrinsics.checkNotNullParameter(isFirstOne, "isFirstOne");
        Intrinsics.checkNotNullParameter(publish, "publish");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(count, "count");
        Intrinsics.checkNotNullParameter(hideAllHistory, "hideAllHistory");
        Intrinsics.checkNotNullParameter(roomIdStr, "roomIdStr");
        Intrinsics.checkNotNullParameter(isHide, "isHide");
        this.LIZ = isFirstOne;
        this.LIZIZ = publish;
        this.LIZJ = data;
        this.LIZLLL = count;
        this.LJ = function0;
        this.LJFF = hideAllHistory;
        this.LJI = function02;
        this.LJII = roomIdStr;
        this.LJIIIIZZ = function03;
        this.LJIIIZ = function04;
        this.LJIIJ = bool;
        this.LJIIJJI = isHide;
    }
}
