package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS317S0300000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21118817dv {
    public final LinkedList<Function0<Unit>> LIZ = new LinkedList<>();
    public Function0<Unit> LIZIZ;
    public final /* synthetic */ C21118917dw LIZJ;

    public final void LIZ() {
        Function0<Unit> function0 = this.LIZIZ;
        if (function0 != null) {
            LinkedList<Function0<Unit>> linkedList = this.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedList, 10));
            Iterator<Function0<Unit>> it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(new C21119217dz(0, false, it.next()));
            }
            C21118917dw c21118917dw = this.LIZJ;
            synchronized (c21118917dw.e) {
                if (c21118917dw.i) {
                    c21118917dw.e.addAll(arrayList);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("commit ");
                    sb.append(arrayList.size());
                    sb.append(" actions within init barrier");
                    c21118917dw.LJIIIZ(StringBuilderCache.release(sb));
                } else {
                    ALambdaS317S0300000_43 aLambdaS317S0300000_43 = new ALambdaS317S0300000_43(c21118917dw, arrayList, function0, 0);
                    if (!c21118917dw.g && !(!c21118917dw.e.isEmpty()) && !Intrinsics.areEqual(c21118917dw.h, Boolean.TRUE)) {
                        c21118917dw.e.addAll(arrayList);
                        c21118917dw.e.add(new C21119217dz(2, false, AFLambdaS341S0000000_43.get$arr$(1)));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("commit consume ");
                        sb2.append(arrayList.size());
                        sb2.append(" actions immediately, ");
                        sb2.append(c21118917dw.LJII());
                        c21118917dw.LJIIIIZZ(null, StringBuilderCache.release(sb2));
                        c21118917dw.LIZLLL(aLambdaS317S0300000_43, false);
                    } else {
                        c21118917dw.e.add(new C21119217dz(1, false, aLambdaS317S0300000_43));
                        c21118917dw.e.addAll(arrayList);
                        c21118917dw.e.add(new C21119217dz(2, false, AFLambdaS341S0000000_43.get$arr$(0)));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("commit ");
                        sb3.append(arrayList.size());
                        sb3.append(" actions to queue, ");
                        sb3.append(c21118917dw.LJII());
                        c21118917dw.LJIIIIZZ(null, StringBuilderCache.release(sb3));
                    }
                }
            }
            return;
        }
        this.LIZJ.LJIIIIZZ(null, "diff callback is null");
    }

    public C21118817dv(C21118917dw c21118917dw) {
        this.LIZJ = c21118917dw;
    }
}
