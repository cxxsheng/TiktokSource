package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q93, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q93 {
    public static long LIZ;
    public static List<C666310Py6> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    public static void LIZIZ(List subtitleItemList) {
        Intrinsics.checkNotNullParameter(subtitleItemList, "subtitleItemList");
        LIZ = System.currentTimeMillis();
        LIZIZ = subtitleItemList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
    
        if ((java.lang.System.currentTimeMillis() - X.C0Q93.LIZ) >= X.C0Q6X.LIZIZ().getSameSubtitleContentUpdateFrequencyControlTime()) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008e, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.util.List r10, boolean r11) {
        /*
            java.lang.String r0 = "subtitleItemList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.android.livesdkapi.model.LiveAudioSubtitleSetting r0 = X.C0Q6X.LIZIZ()
            boolean r0 = r0.getSameSubtitleContentUpdateFrequencyOpt()
            r9 = 0
            if (r0 != 0) goto L11
            return r9
        L11:
            if (r11 != 0) goto L1e
            com.bytedance.android.livesdkapi.model.LiveAudioSubtitleSetting r0 = X.C0Q6X.LIZIZ()
            boolean r0 = r0.getSubtitlePatchLynxEnable()
            if (r0 != 0) goto L1e
            return r9
        L1e:
            java.util.List<X.0Py6> r8 = X.C0Q93.LIZIZ
            java.lang.String r0 = "oldSubtitleList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r1 = r8.size()
            r7 = r10
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            int r0 = r7.size()
            r6 = 1
            if (r1 != r0) goto L64
            int r5 = r8.size()
            r4 = 0
        L38:
            if (r4 >= r5) goto L63
            java.lang.Object r3 = r8.get(r4)
            X.0Py6 r3 = (X.C666310Py6) r3
            java.lang.Object r2 = r7.get(r4)
            X.0Py6 r2 = (X.C666310Py6) r2
            java.lang.String r1 = r3.LIZIZ
            java.lang.String r0 = r2.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L64
            java.lang.String r1 = r3.LIZJ
            java.lang.String r0 = r2.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L64
            boolean r1 = r3.LJ
            boolean r0 = r2.LJ
            if (r1 != r0) goto L64
            int r4 = r4 + 1
            goto L38
        L63:
            return r6
        L64:
            java.util.Iterator r2 = r10.iterator()
        L68:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0Py6 r0 = (X.C666310Py6) r0
            boolean r0 = r0.LJ
            if (r0 == 0) goto L68
            if (r1 != 0) goto L8f
        L7b:
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = X.C0Q93.LIZ
            long r3 = r3 - r0
            com.bytedance.android.livesdkapi.model.LiveAudioSubtitleSetting r0 = X.C0Q6X.LIZIZ()
            long r1 = r0.getSameSubtitleContentUpdateFrequencyControlTime()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L8f
            return r6
        L8f:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Q93.LIZ(java.util.List, boolean):boolean");
    }
}
