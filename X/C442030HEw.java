package X;

import bolts.Continuation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0HEw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442030HEw<TTaskResult, TContinuationResult> implements Continuation {
    public final /* synthetic */ String a;
    public final /* synthetic */ Function1<Boolean, Unit> b;
    public final /* synthetic */ long c;

    public C442030HEw(long j, String str, Function1 function1) {
        this.a = str;
        this.b = function1;
        this.c = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    @Override // bolts.Continuation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object then(bolts.Task r6) {
        /*
            r5 = this;
            java.lang.String r1 = r5.a
            java.lang.String r4 = " delay, "
            java.lang.String r3 = "UgShortCutHelper"
            if (r1 == 0) goto L3a
            X.0HCe r0 = X.C442040HEx.LIZIZ
            r0.getClass()
            boolean r0 = X.C441330HCe.LIZ(r1)
            if (r0 == 0) goto L3a
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r5.b
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.invoke(r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            long r0 = r5.c
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = r5.a
            r2.append(r0)
            java.lang.String r0 = " install status is true"
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.agilelogger.ALog.d(r3, r0)
        L37:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3a:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            long r0 = r5.c
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = r5.a
            r2.append(r0)
            java.lang.String r0 = " install status is false"
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.agilelogger.ALog.d(r3, r0)
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r5.b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.invoke(r0)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C442030HEw.then(bolts.Task):java.lang.Object");
    }
}
