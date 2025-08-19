package X;

import com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra__ProtoDecoder;

/* renamed from: X.09Vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2424009Vb {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomNotifyMessageExtra__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra r2 = new com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra
            r2.<init>()
            X.09Vb r0 = com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra__ProtoDecoder.meta_background
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra$Background r0 = (com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra.Background) r0
            r2.LIZ = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra__ProtoDecoder.meta_content_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r3.get(r1)
            X.09d6 r0 = (X.C2456109d6) r0
            r2.LIZIZ = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra__ProtoDecoder.meta_duration
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZJ = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra__ProtoDecoder.meta_params
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L68
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L51:
            r2.LIZLLL = r0
        L53:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra__ProtoDecoder.meta_need_gift_frequency
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.LJ = r0
        L67:
            return r2
        L68:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.LIZLLL
            if (r0 != 0) goto L53
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2424009Vb.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra");
    }
}
