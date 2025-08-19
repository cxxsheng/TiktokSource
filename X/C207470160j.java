package X;

/* renamed from: X.160j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207470160j implements InterfaceC1489010ok4 {
    public static boolean LIZIZ(double d, double d2) {
        return d <= 90.0d && d >= -90.0d && d2 <= 180.0d && d2 >= -180.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    @Override // X.InterfaceC1489010ok4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r15, org.json.JSONObject r16, X.InterfaceC1489130okG r17, java.util.Map<java.lang.String, java.lang.Object> r18, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r19) throws java.lang.NumberFormatException {
        /*
            r14 = this;
            java.lang.String r0 = "iBridgeCallback"
            r6 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r7 = r16
            if (r7 != 0) goto Lc
            return
        Lc:
            java.lang.String r0 = "travel_method"
            java.lang.String r2 = r7.optString(r0)
            if (r2 == 0) goto La3
            int r1 = r2.hashCode()
            r0 = -931190859(0xffffffffc87f27b5, float:-261278.83)
            if (r1 == r0) goto L98
            r0 = 97920(0x17e80, float:1.37215E-40)
            if (r1 == r0) goto L8d
            r0 = 1118815609(0x42afc579, float:87.88569)
            if (r1 != r0) goto La3
            java.lang.String r0 = "walking"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto La3
            com.bytedane.aweme.map.api.data.RoutePlan r12 = com.bytedane.aweme.map.api.data.RoutePlan.RouteWalk
        L31:
            java.lang.String r0 = "address"
            java.lang.String r13 = r7.optString(r0)
            java.lang.String r0 = "longitude_gcj"
            r2 = -4582799648942456832(0xc066a00000000000, double:-181.0)
            double r4 = r7.optDouble(r0, r2)
            java.lang.String r0 = "latitude_gcj"
            double r0 = r7.optDouble(r0, r2)
            java.lang.String r8 = "longitude"
            double r10 = r7.optDouble(r8, r2)
            java.lang.String r8 = "latitude"
            double r8 = r7.optDouble(r8, r2)
            boolean r2 = LIZIZ(r0, r4)
            r7 = r15
            if (r2 == 0) goto L83
            com.bytedance.ies.ugc.aha.util.Coordinate r2 = com.bytedance.ies.ugc.aha.util.Coordinate.INSTANCE
            double[] r2 = r2.gcj02ToWGS84(r4, r0)
            r0 = 0
            r0 = r2[r0]
            java.lang.String r0 = java.lang.String.valueOf(r0)
            double r10 = java.lang.Double.parseDouble(r0)
            r0 = 1
            r0 = r2[r0]
            java.lang.String r0 = java.lang.String.valueOf(r0)
            double r8 = java.lang.Double.parseDouble(r0)
            X.C207494161h.LIZJ(r7, r8, r10, r12, r13)
        L7a:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r6.onSuccess(r0)
        L82:
            return
        L83:
            boolean r0 = LIZIZ(r8, r10)
            if (r0 == 0) goto L82
            X.C207494161h.LIZJ(r7, r8, r10, r12, r13)
            goto L7a
        L8d:
            java.lang.String r0 = "bus"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto La3
            com.bytedane.aweme.map.api.data.RoutePlan r12 = com.bytedane.aweme.map.api.data.RoutePlan.RouteBus
            goto L31
        L98:
            java.lang.String r0 = "riding"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto La3
            com.bytedane.aweme.map.api.data.RoutePlan r12 = com.bytedane.aweme.map.api.data.RoutePlan.RouteRide
            goto L31
        La3:
            com.bytedane.aweme.map.api.data.RoutePlan r12 = com.bytedane.aweme.map.api.data.RoutePlan.RouteDrive
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207470160j.LIZ(android.content.Context, org.json.JSONObject, X.0okG, java.util.Map, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):void");
    }
}
