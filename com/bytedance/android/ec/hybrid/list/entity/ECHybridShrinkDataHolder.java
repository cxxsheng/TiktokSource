package com.bytedance.android.ec.hybrid.list.entity;

import X.C5643021u;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper;
import com.google.gson.reflect.TypeToken;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridShrinkDataHolder {
    public static final Lazy<TypeToken<String>> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(85));
    public final Function0<String> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<Object, Unit> LIZJ;
    public Object LIZLLL;
    public TypeToken<?> LJ;
    public ECHybridItemDataShrinkHelper LJFF;
    public String LJI;
    public boolean LJII;

    public final boolean LIZIZ() {
        if (this.LIZLLL == null && this.LJFF != null && this.LJI != null && this.LJ != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ() {
        /*
            r10 = this;
            java.lang.Object r0 = r10.LIZLLL
            if (r0 == 0) goto L5
            return r0
        L5:
            com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper r8 = r10.LJFF
            r9 = 0
            if (r8 == 0) goto La2
            java.lang.String r0 = r10.LJI
            if (r0 == 0) goto La2
            com.google.gson.reflect.TypeToken<?> r0 = r10.LJ
            if (r0 == 0) goto La2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            java.lang.String r2 = r10.LJI
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.google.gson.reflect.TypeToken<?> r7 = r10.LJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.lang.String r6 = "rea"
            java.lang.String r5 = "c.b.a.e.hy.lis.ent1.ECHybridItemDataShrinkHelper"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "typeToken"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r1 = "NULL"
            com.bytedance.keva.Keva r0 = r8.LIZJ     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L3f
            java.lang.String r2 = r0.getString(r2, r1)     // Catch: java.lang.Throwable -> L41
        L3b:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L41
            goto L4c
        L3f:
            r2 = r9
            goto L3b
        L41:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r3, r4)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r2)
        L4c:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L53
            r2 = r9
        L53:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L6e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto L6e
        L5f:
            if (r2 == 0) goto L95
            java.lang.Class r1 = r7.getRawType()
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L96
            goto L70
        L6e:
            r2 = r9
            goto L5f
        L70:
            kotlin.Lazy r0 = r8.LIZIZ     // Catch: java.lang.Throwable -> L84
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L84
            com.google.gson.Gson r1 = (com.google.gson.Gson) r1     // Catch: java.lang.Throwable -> L84
            java.lang.Class r0 = r7.getRawType()     // Catch: java.lang.Throwable -> L84
            java.lang.Object r2 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L84
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L84
            goto L8f
        L84:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r3, r4)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r2)
        L8f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L96
        L95:
            r2 = r9
        L96:
            if (r2 == 0) goto La2
            r10.LIZLLL = r2
            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r0 = r10.LIZJ
            if (r0 == 0) goto La1
            r0.invoke(r2)
        La1:
            return r2
        La2:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.entity.ECHybridShrinkDataHolder.LIZ():java.lang.Object");
    }

    public final void LIZJ(Object obj) {
        TypeToken<String> value;
        this.LIZLLL = obj;
        if (obj != null) {
            if (Intrinsics.areEqual(obj.getClass(), String.class)) {
                value = LJIIIIZZ.getValue();
            } else {
                value = TypeToken.get((Class) obj.getClass());
            }
            this.LJ = value;
        }
    }

    public final void LIZLLL(ECHybridItemDataShrinkHelper helper) {
        boolean z;
        boolean onlyString;
        Intrinsics.checkNotNullParameter(helper, "helper");
        if (!this.LJII && this.LIZLLL != null && this.LJ != null) {
            this.LJFF = helper;
            String strInvoke = this.LIZ.invoke();
            if (strInvoke.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                strInvoke = null;
            }
            String str = strInvoke;
            if (str == null) {
                return;
            }
            this.LJI = str;
            Intrinsics.checkNotNull(str);
            Object obj = this.LIZLLL;
            helper.getClass();
            if (helper.LIZJ != null) {
                Boolean boolLJFF = helper.LIZ.LJFF();
                if (boolLJFF != null) {
                    onlyString = boolLJFF.booleanValue();
                } else {
                    ECHybridItemDataShrinkHelper.LIZLLL.getClass();
                    onlyString = ECHybridItemDataShrinkHelper.Companion.LIZJ().getOnlyString();
                }
                if ((!onlyString || obj == null || Intrinsics.areEqual(obj.getClass(), String.class)) && ((Boolean) C5643021u.LIZ(Boolean.FALSE, new ALambdaS143S1200000_14(obj, helper, str, 5))).booleanValue()) {
                    this.LIZLLL = null;
                    Function0<Unit> function0 = this.LIZIZ;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
            }
            this.LJII = true;
        }
    }

    public ECHybridShrinkDataHolder(Object obj, Function0<String> keyProvider, Function0<Unit> function0, Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(keyProvider, "keyProvider");
        this.LIZ = keyProvider;
        this.LIZIZ = function0;
        this.LIZJ = function1;
        LIZJ(obj);
    }
}
