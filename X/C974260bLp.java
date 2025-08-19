package X;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0bLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974260bLp {
    public static Set<String> LIZ = SetsKt__SetsKt.emptySet();
    public static Set<String> LIZIZ = SetsKt__SetsKt.emptySet();
    public static boolean LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.google.gson.JsonObject r5) {
        /*
            java.lang.String r3 = "it"
            r4 = 10
            if (r5 == 0) goto L86
            java.lang.String r0 = "webview_whitelist"
            com.google.gson.JsonElement r0 = r5.get(r0)
            if (r0 == 0) goto L3e
            com.google.gson.JsonArray r1 = r0.getAsJsonArray()
            if (r1 == 0) goto L3e
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L21:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r1.next()
            com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r3)
            java.lang.String r0 = r0.getAsString()
            r2.add(r0)
            goto L21
        L38:
            java.util.Set r0 = kotlin.collections.CollectionsKt.toSet(r2)
            X.C974260bLp.LIZ = r0
        L3e:
            java.lang.String r0 = "webview_whitelist_v2"
            com.google.gson.JsonElement r0 = r5.get(r0)
            if (r0 == 0) goto L76
            com.google.gson.JsonArray r1 = r0.getAsJsonArray()
            if (r1 == 0) goto L76
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L59:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r0 = r1.next()
            com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r3)
            java.lang.String r0 = r0.getAsString()
            r2.add(r0)
            goto L59
        L70:
            java.util.Set r0 = kotlin.collections.CollectionsKt.toSet(r2)
            X.C974260bLp.LIZIZ = r0
        L76:
            java.lang.String r0 = "enable"
            com.google.gson.JsonElement r0 = r5.get(r0)
            if (r0 == 0) goto L86
            boolean r0 = r0.getAsBoolean()
            r1 = 1
            if (r0 != r1) goto L86
            goto L87
        L86:
            r1 = 0
        L87:
            X.C974260bLp.LIZJ = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C974260bLp.LIZ(com.google.gson.JsonObject):void");
    }

    public static boolean LIZIZ(C1242280iK7 c1242280iK7, String str) {
        String str2 = c1242280iK7.LIZ;
        if (str2 == null || !StringsKt__StringsJVMKt.startsWith$default(str2, "webview", false, 2, null) || LIZ.contains(str)) {
            return false;
        }
        return true;
    }
}
