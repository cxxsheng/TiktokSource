package com.bytedance.android.gamecp.business.download.installstatus;

import X.C19596511ey;
import X.C19596611ez;
import X.InterfaceC19596711f0;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class StatusOppoChecker extends C19596611ez {
    public final InterfaceC19596711f0 LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;
    public final List<String> LJI;
    public final List<String> LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusOppoChecker(InterfaceC19596711f0 listener) {
        super(listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
        this.LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com", ".", "he", "yt", "ap", ".", "mar", "ket"});
        this.LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com", ".", "android", ".", "package", "inst", "aller"});
        this.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com", ".", "android", ".", "package", "inst", "aller", ".", "opl", "us", ".", "Ins", "tall", "App", "Pro", "gress"});
        this.LJI = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com", ".", "opl", "us", ".", "a", "pp", "det", "ail"});
        this.LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com", ".", "opl", "us", ".", "a", "pp", "det", "ail", ".", "model.", "fin", "ish.", "Inst", "all", "Fin", "ish", "Acti", "vity"});
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 58));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 56));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 57));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 54));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 55));
    }

    @Override // X.C19596611ez, X.InterfaceC19719611yp
    public final boolean LIZ(C19596511ey checkInfo, StringBuilder stepStayStack, StringBuilder stepStayTime, int i) {
        Intrinsics.checkNotNullParameter(checkInfo, "checkInfo");
        Intrinsics.checkNotNullParameter(stepStayStack, "stepStayStack");
        Intrinsics.checkNotNullParameter(stepStayTime, "stepStayTime");
        if (super.LIZ(checkInfo, stepStayStack, stepStayTime, i)) {
            return true;
        }
        if (Intrinsics.areEqual(checkInfo.LIZ, this.LJIIIIZZ.getValue())) {
            this.LIZJ.LIZJ(i, stepStayStack.toString(), stepStayTime.toString());
            return true;
        }
        if (Intrinsics.areEqual(checkInfo.LIZ, this.LJIIIZ.getValue()) && Intrinsics.areEqual(checkInfo.LIZIZ, this.LJIIJ.getValue())) {
            this.LIZJ.LIZ(i, stepStayStack.toString(), stepStayTime.toString());
            return true;
        }
        if (Intrinsics.areEqual(checkInfo.LIZ, this.LJIIJJI.getValue()) && Intrinsics.areEqual(checkInfo.LIZIZ, this.LJIIL.getValue())) {
            this.LIZJ.LIZIZ(i, stepStayStack.toString(), stepStayTime.toString());
            return true;
        }
        return false;
    }
}
