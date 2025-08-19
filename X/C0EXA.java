package X;

import io.github.alexzhirkevich.compottie.internal.animation.expressions.VariableType;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXA, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EXA implements C0EWV {
    public final String LIZ;
    public final VariableType LIZIZ;
    public final C0EWV LIZJ;
    public final C0EWV LIZLLL;
    public final Function2<Object, Object, Object> LJ;

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cd, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("Unexpected index: ");
        r1.append(r2);
        r1 = com.bytedance.memoryx.StringBuilderCache.release(r1);
        r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e5, code lost:
    
        throw new java.lang.IllegalStateException(r1);
     */
    @Override // X.C0EWV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C0ET8 r7, X.C0EX9 r8, X.C0EV2 r9) {
        /*
            r6 = this;
            java.lang.String r0 = "property"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
        Lf:
            X.0EWV r0 = r6.LIZLLL
            java.lang.Object r5 = r0.LIZ(r7, r8, r9)
            java.lang.String r0 = r6.LIZ
            java.lang.Object r4 = r8.LIZLLL(r0)
            kotlin.jvm.functions.Function2<java.lang.Object, java.lang.Object, java.lang.Object> r0 = r6.LJ
            if (r0 == 0) goto L41
            if (r4 != 0) goto L50
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Cant modify "
            r1.append(r0)
            java.lang.String r0 = r6.LIZ
            r1.append(r0)
            java.lang.String r0 = " as it is undefined"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1.toString()
            r0.<init>(r1)
            throw r0
        L41:
            if (r4 != 0) goto L50
            java.lang.String r2 = r6.LIZ
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            io.github.alexzhirkevich.compottie.internal.animation.expressions.VariableType r0 = r6.LIZIZ
            r8.LIZJ(r2, r1, r0)
            goto Lf
        L50:
            X.0EWV r0 = r6.LIZJ
            java.lang.Object r2 = r0.LIZ(r7, r8, r9)
            boolean r0 = r2 instanceof java.lang.Number
            if (r0 == 0) goto Lcd
            r0 = r2
            java.lang.Number r0 = (java.lang.Number) r0
            if (r0 == 0) goto Lcd
            int r3 = r0.intValue()
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableList(r4)
            if (r0 == 0) goto L7b
            kotlin.jvm.internal.TypeIntrinsics.asMutableList(r4)
        L6c:
            r2 = r4
            java.util.List r2 = (java.util.List) r2
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r2)
            if (r0 >= r3) goto L8d
            X.0EXi r0 = X.C370390EXi.LIZ
            r2.add(r0)
            goto L6c
        L7b:
            boolean r0 = r4 instanceof java.util.List
            if (r0 == 0) goto La7
            java.lang.String r2 = r6.LIZ
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r4)
            io.github.alexzhirkevich.compottie.internal.animation.expressions.VariableType r0 = r6.LIZIZ
            r8.LIZJ(r2, r1, r0)
            goto Lf
        L8d:
            java.lang.Object r1 = r2.get(r3)
            java.lang.Object r0 = r2.get(r3)
            boolean r0 = r0 instanceof X.C370390EXi
            if (r0 != 0) goto La1
            kotlin.jvm.functions.Function2<java.lang.Object, java.lang.Object, java.lang.Object> r0 = r6.LJ
            if (r0 == 0) goto La1
            java.lang.Object r5 = r0.invoke(r1, r5)
        La1:
            r2.set(r3, r5)
            X.0EXi r0 = X.C370390EXi.LIZ
            return r0
        La7:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Can't assign '"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = "' by index ("
            r1.append(r0)
            r1.append(r3)
            r0 = 41
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0.toString()
            r2.<init>(r0)
            throw r2
        Lcd:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Unexpected index: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0EXA.LIZ(X.0ET8, X.0EX9, X.0EV2):java.lang.Object");
    }

    public C0EXA(String variableName, VariableType variableType, C0EWV index, C0EWV assignableValue, Function2<Object, Object, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(variableName, "variableName");
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(assignableValue, "assignableValue");
        this.LIZ = variableName;
        this.LIZIZ = variableType;
        this.LIZJ = index;
        this.LIZLLL = assignableValue;
        this.LJ = function2;
    }
}
