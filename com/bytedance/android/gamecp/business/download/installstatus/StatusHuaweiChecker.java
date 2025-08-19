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
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public final class StatusHuaweiChecker extends C19596611ez {
    public final InterfaceC19596711f0 LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusHuaweiChecker(InterfaceC19596711f0 listener) {
        super(listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
        this.LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com", ".", "hu", "aw", "ei", ".", "ap", "pm", "ark", "et"});
        this.LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com", ".", "hu", "awe", "i", ".", "ap", "pgal", "lery", ".", "sea", "rch"});
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 52));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 53));
    }

    @Override // X.C19596611ez, X.InterfaceC19719611yp
    public final boolean LIZ(C19596511ey checkInfo, StringBuilder stepStayStack, StringBuilder stepStayTime, int i) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(checkInfo, "checkInfo");
        Intrinsics.checkNotNullParameter(stepStayStack, "stepStayStack");
        Intrinsics.checkNotNullParameter(stepStayTime, "stepStayTime");
        if (super.LIZ(checkInfo, stepStayStack, stepStayTime, i)) {
            return true;
        }
        if (!Intrinsics.areEqual(checkInfo.LIZ, this.LJFF.getValue()) || (((str = checkInfo.LIZIZ) == null || !StringsKt__StringsJVMKt.startsWith$default(str, (String) this.LJI.getValue(), false, 2, null)) && ((str2 = checkInfo.LIZIZ) == null || !StringsKt__StringsJVMKt.startsWith$default(str2, (String) this.LJFF.getValue(), false, 2, null)))) {
            return false;
        }
        this.LIZJ.LIZJ(i, stepStayStack.toString(), stepStayTime.toString());
        return true;
    }
}
