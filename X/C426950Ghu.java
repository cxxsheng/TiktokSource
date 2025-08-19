package X;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ghu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426950Ghu implements InterfaceC761370Tn2 {
    public final Set<String> LIZ;
    public final Set<String> LIZIZ;
    public long LIZJ;

    public C426950Ghu(Set<String> prefixWhiteList, Set<String> inclusionWhiteList) {
        Intrinsics.checkNotNullParameter(prefixWhiteList, "prefixWhiteList");
        Intrinsics.checkNotNullParameter(inclusionWhiteList, "inclusionWhiteList");
        this.LIZ = prefixWhiteList;
        this.LIZIZ = inclusionWhiteList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        r3 = r9.LIZIZ.iterator();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r3.hasNext() == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        r1 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r2 >= 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        r0 = r10.getPath();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "getPath(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r0, (java.lang.CharSequence) r1, false, 2, (java.lang.Object) null) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r2 != (-1)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        r9.LIZJ += r10.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return;
     */
    @Override // X.InterfaceC761370Tn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.io.File r10, boolean r11) {
        /*
            r9 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = r10.isFile()
            r8 = 0
            if (r0 == 0) goto L68
            java.util.Set<java.lang.String> r0 = r9.LIZ
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        L13:
            boolean r0 = r3.hasNext()
            r7 = 0
            r6 = 2
            java.lang.String r5 = "getPath(...)"
            r4 = -1
            if (r0 == 0) goto L38
            java.lang.Object r1 = r3.next()
            if (r2 >= 0) goto L27
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L27:
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = r10.getPath()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r0, r1, r8, r6, r7)
            if (r0 == 0) goto L6c
            if (r2 != r4) goto L68
        L38:
            java.util.Set<java.lang.String> r0 = r9.LIZIZ
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        L3f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r1 = r3.next()
            if (r2 >= 0) goto L4e
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L4e:
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = r10.getPath()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r1, r8, r6, r7)
            if (r0 == 0) goto L69
            if (r2 != r4) goto L68
        L5f:
            long r2 = r9.LIZJ
            long r0 = r10.length()
            long r2 = r2 + r0
            r9.LIZJ = r2
        L68:
            return
        L69:
            int r2 = r2 + 1
            goto L3f
        L6c:
            int r2 = r2 + 1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C426950Ghu.LIZ(java.io.File, boolean):void");
    }

    public /* synthetic */ C426950Ghu(Set set, Set set2, int i) {
        this((i & 1) != 0 ? SetsKt__SetsKt.emptySet() : set, (i & 2) != 0 ? SetsKt__SetsKt.emptySet() : set2);
    }
}
