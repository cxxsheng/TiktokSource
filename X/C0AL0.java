package X;

import com.bytedance.android.livesdk.rank.model.PopularStatus__ProtoDecoder;

/* renamed from: X.0AL0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AL0 {
    public static InterfaceC21248117ym LIZIZ() {
        return PopularStatus__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0AL1 LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0AL1 r2 = new X.0AL1
            r2.<init>()
            X.0AL0 r0 = com.bytedance.android.livesdk.rank.model.PopularStatus__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.PopularStatus__ProtoDecoder.meta_local_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.LIZJ = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.PopularStatus__ProtoDecoder.meta_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.LIZ = r0
        L37:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.PopularStatus__ProtoDecoder.meta_options
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L58
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L45:
            r2.LIZLLL = r0
        L47:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.PopularStatus__ProtoDecoder.meta_prompt
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LIZIZ = r0
        L57:
            return r2
        L58:
            java.util.List<java.lang.Long> r0 = r2.LIZLLL
            if (r0 != 0) goto L47
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AL0.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0AL1");
    }
}
