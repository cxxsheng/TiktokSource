package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* renamed from: X.0Llr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556800Llr {
    public static void LIZ(LiveData liveData, LifecycleOwner owner, PropertyReference1Impl prop1, final Function1 observer) {
        final AFLambdaS426S0000000_13 equals = AFLambdaS426S0000000_13.get$arr$(305);
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(equals, "equals");
        Intrinsics.checkNotNullParameter(observer, "observer");
        final ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13((KProperty1) prop1, (KProperty1<Object, Object>) 659);
        final boolean z = false;
        liveData.observe(owner, new Observer<Object>() { // from class: X.01WY
            public Object a;

            /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r4) {
                /*
                    r3 = this;
                    if (r4 != 0) goto L3
                    return
                L3:
                    kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Object> r0 = r1
                    java.lang.Object r2 = r0.invoke(r4)
                    java.lang.Object r1 = r3.a
                    if (r1 != 0) goto L10
                    if (r2 != 0) goto L10
                    return
                L10:
                    boolean r0 = r4
                    if (r0 == 0) goto L2f
                    if (r1 == 0) goto L27
                    kotlin.jvm.functions.Function2<java.lang.Object, java.lang.Object, java.lang.Boolean> r0 = r3
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    java.lang.Object r0 = r0.invoke(r1, r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L2c
                L27:
                    kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r0 = r2
                    r0.invoke(r2)
                L2c:
                    r3.a = r2
                    return
                L2f:
                    kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r0 = r2
                    r0.invoke(r2)
                    goto L2c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C01WY.onChanged(java.lang.Object):void");
            }
        });
    }
}
