package X;

import com.bytedance.android.livesdk.message.model.CeremonyMessage__ProtoDecoder;

/* renamed from: X.09X8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09X8 {
    public static InterfaceC21248117ym LIZIZ() {
        return CeremonyMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C09Z1 LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.09Z1 r2 = new X.09Z1
            r2.<init>()
            X.09X8 r0 = com.bytedance.android.livesdk.message.model.CeremonyMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CeremonyMessage__ProtoDecoder.meta_items
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L44
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.a = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CeremonyMessage__ProtoDecoder.meta_max_push_delay_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.b = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CeremonyMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L43:
            return r2
        L44:
            java.util.List<X.09Z0> r0 = r2.a
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09X8.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.09Z1");
    }
}
