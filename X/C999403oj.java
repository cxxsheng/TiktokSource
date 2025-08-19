package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03oj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C999403oj<T extends View> {
    public final Function1<ViewGroup, T> LIZ;
    public final Map<Integer, T> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C999403oj(Function1<? super ViewGroup, ? extends T> instantiate) {
        Intrinsics.checkNotNullParameter(instantiate, "instantiate");
        this.LIZ = instantiate;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZIZ(T view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZIZ.put(Integer.valueOf(view.hashCode()), view);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final T LIZ(android.view.ViewGroup r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.Map<java.lang.Integer, T extends android.view.View> r0 = r3.LIZIZ
            java.util.Map$Entry r0 = com.im.infra.utils.IMExtKt.LIZJ(r0)
            if (r0 == 0) goto L1f
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r1 = r0.getValue()
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L1f
            android.view.ViewParent r0 = r1.getParent()
            if (r0 == 0) goto L2f
        L1f:
            kotlin.jvm.functions.Function1<android.view.ViewGroup, T extends android.view.View> r0 = r3.LIZ
            java.lang.Object r1 = r0.invoke(r4)
            android.view.View r1 = (android.view.View) r1
            int r0 = r1.hashCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L2f:
            java.util.Map<java.lang.Integer, T extends android.view.View> r0 = r3.LIZIZ
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)
            r0.remove(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C999403oj.LIZ(android.view.ViewGroup):android.view.View");
    }
}
