package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0CtH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332080CtH {
    public final Function0<Unit> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Lazy LIZJ;
    public final List<View> LIZLLL;
    public final float LJ;
    public final Lazy LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fd A[EDGE_INSN: B:95:0x00fd->B:57:0x00fd BREAK  A[LOOP:3: B:46:0x00d1->B:56:0x00fa]] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(androidx.recyclerview.widget.StaggeredGridLayoutManager r10) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C332080CtH.LIZ(androidx.recyclerview.widget.StaggeredGridLayoutManager):void");
    }

    public C332080CtH(Context context, Function0 prefetchTrigger, MutablePropertyReference0Impl prefetchChecker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prefetchTrigger, "prefetchTrigger");
        Intrinsics.checkNotNullParameter(prefetchChecker, "prefetchChecker");
        this.LIZ = prefetchTrigger;
        this.LIZIZ = prefetchChecker;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(context, 384));
        this.LIZLLL = new ArrayList();
        this.LJ = RangesKt___RangesKt.coerceIn(ECSettingKeys.getPRODUCT_DETAIL_PRELOAD_THRESHOLD(), -2.0f, 2.0f);
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(310));
    }
}
