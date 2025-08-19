package com.bytedance.android.gamecp.business.download.installstatus;

import X.C19596511ey;
import X.C19596611ez;
import X.InterfaceC19596711f0;
import com.amap.api.col.s.cj;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public final class StatusVivoChecker extends C19596611ez {
    public final InterfaceC19596711f0 LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusVivoChecker(InterfaceC19596711f0 listener) {
        super(listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
        this.LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com", ".", "b", "b", cj.k, ".", "ap", "pst", "ore"});
        this.LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com", ".", "android", ".", "package", "inst", "aller"});
        this.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com", ".", "android", ".", "package", "ins", "tal", "ler", ".", "N", "ew", "Ins", "tall", "Inst", "alling"});
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 61));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 59));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 60));
    }

    @Override // X.C19596611ez, X.InterfaceC19719611yp
    public final boolean LIZ(C19596511ey checkInfo, StringBuilder stepStayStack, StringBuilder stepStayTime, int i) {
        String str;
        Intrinsics.checkNotNullParameter(checkInfo, "checkInfo");
        Intrinsics.checkNotNullParameter(stepStayStack, "stepStayStack");
        Intrinsics.checkNotNullParameter(stepStayTime, "stepStayTime");
        if (super.LIZ(checkInfo, stepStayStack, stepStayTime, i)) {
            return true;
        }
        if (Intrinsics.areEqual(checkInfo.LIZ, this.LJI.getValue()) && (str = checkInfo.LIZIZ) != null && StringsKt__StringsJVMKt.startsWith$default(str, (String) this.LJI.getValue(), false, 2, null)) {
            this.LIZJ.LIZJ(i, stepStayStack.toString(), stepStayTime.toString());
            return true;
        }
        if (!Intrinsics.areEqual(checkInfo.LIZ, this.LJII.getValue()) || !Intrinsics.areEqual(checkInfo.LIZIZ, this.LJIIIIZZ.getValue())) {
            return false;
        }
        this.LIZJ.LIZ(i, stepStayStack.toString(), stepStayTime.toString());
        return true;
    }
}
