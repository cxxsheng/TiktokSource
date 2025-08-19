package X;

/* renamed from: X.0au7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957080au7 {
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.ProfileCustomSkin.Panel LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.ProfileCustomSkin$Panel r2 = new com.bytedance.android.live.base.model.user.ProfileCustomSkin$Panel
            r2.<init>()
            X.0au7 r0 = com.bytedance.android.live.base.model.user.ProfileCustomSkin_Panel__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileCustomSkin_Panel__ProtoDecoder.meta_open_interval
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.openInterval = r0
        L23:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileCustomSkin_Panel__ProtoDecoder.meta_close_interval
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.closeInterval = r0
        L37:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileCustomSkin_Panel__ProtoDecoder.meta_open_rate_curve
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L62
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L45:
            r2.openRateCurve = r0
        L47:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileCustomSkin_Panel__ProtoDecoder.meta_close_rate_curve
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L58
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L55:
            r2.closeRateCurve = r0
        L57:
            return r2
        L58:
            java.util.List<java.lang.Double> r0 = r2.closeRateCurve
            if (r0 != 0) goto L57
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L55
        L62:
            java.util.List<java.lang.Double> r0 = r2.openRateCurve
            if (r0 != 0) goto L47
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C957080au7.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.ProfileCustomSkin$Panel");
    }
}
