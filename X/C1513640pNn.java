package X;

import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;

/* renamed from: X.0pNn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513640pNn extends XCoreBridgeMethod {
    public final String a = "popGestureControl";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.XReadableMap r11, com.bytedance.ies.xbridge.XBridgeMethod.Callback r12, com.bytedance.ies.xbridge.XBridgePlatformType r13) {
        /*
            r10 = this;
            java.lang.String r1 = "containerID"
            r7 = 0
            r3 = 2
            java.lang.String r0 = ""
            java.lang.String r6 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r11, r1, r0)
            java.lang.String r2 = "allowClosed"
            com.bytedance.ies.xbridge.XReadableType r0 = r11.getType(r2)
            int[] r1 = X.C523800KZj.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r5 = 0
            r0 = 1
            if (r1 == r0) goto L92
            if (r1 == r3) goto L9e
            r0 = 3
            if (r1 != r0) goto La4
            java.lang.String r0 = "1"
            java.lang.String r1 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r11, r2, r0)
            java.lang.String r0 = "0"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L2d:
            java.lang.String r1 = "exitAnimateType"
            java.lang.String r0 = ""
            java.lang.String r1 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r11, r1, r0)
            X.0pNo r4 = new X.0pNo
            r4.<init>()
            r6.getClass()
            r4.LIZ = r2
            int r0 = r1.length()
            if (r0 <= 0) goto L47
            r4.LIZIZ = r1
        L47:
            java.lang.String r2 = r4.LIZIZ
            if (r2 == 0) goto L64
            int r1 = r2.hashCode()
            r0 = -2093661003(0xffffffff833544b5, float:-5.326999E-37)
            if (r1 == r0) goto L86
            r0 = 92909918(0x589b15e, float:1.2948572E-35)
            if (r1 != r0) goto L64
            java.lang.String r0 = "alpha"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L64
            r5 = 2130772000(0x7f010020, float:1.7147106E38)
        L64:
            X.0pPz r0 = com.bytedance.ies.android.rifle.utils.RifleEventCenter.LIZLLL
            r0.getClass()
            com.bytedance.ies.android.rifle.utils.RifleEventCenter r3 = X.C1515000pPz.LIZ()
            com.bytedance.ies.android.rifle.initializer.bridge.EventType r2 = com.bytedance.ies.android.rifle.initializer.bridge.EventType.POP_GESTURE_CONTROL
            X.0pNp r1 = new X.0pNp
            boolean r0 = r4.LIZ
            r1.<init>(r0, r5)
            r3.LIZ(r2, r1)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            r8 = 4
            r5 = r12
            r4 = r10
            r9 = r7
            com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onSuccess$default(r4, r5, r6, r7, r8, r9)
            return
        L86:
            java.lang.String r0 = "left_ease_out"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L64
            r5 = 2130772427(0x7f0101cb, float:1.7147972E38)
            goto L64
        L92:
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = com.bytedance.ies.xbridge.XCollectionsKt.optDouble(r11, r2, r0)
            double r1 = (double) r5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto La6
            goto La4
        L9e:
            int r0 = com.bytedance.ies.xbridge.XCollectionsKt.optInt(r11, r2, r0)
            if (r0 <= 0) goto La6
        La4:
            r2 = 1
            goto L2d
        La6:
            r2 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1513640pNn.handle(com.bytedance.ies.xbridge.XReadableMap, com.bytedance.ies.xbridge.XBridgeMethod$Callback, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
