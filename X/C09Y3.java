package X;

import com.bytedance.android.livesdk.message.model.ag.VideoCardPushModule__ProtoDecoder;

/* renamed from: X.09Y3, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09Y3 {
    public static InterfaceC21248117ym LIZIZ() {
        return VideoCardPushModule__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.ag.VideoCardPushModule LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.ag.VideoCardPushModule r2 = new com.bytedance.android.livesdk.message.model.ag.VideoCardPushModule
            r2.<init>()
            X.09Y3 r0 = com.bytedance.android.livesdk.message.model.ag.VideoCardPushModule__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ag.VideoCardPushModule__ProtoDecoder.meta_module_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.module_id = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ag.VideoCardPushModule__ProtoDecoder.meta_module_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.module_version = r0
        L37:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ag.VideoCardPushModule__ProtoDecoder.meta_update_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L62
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L45:
            r2.update_list = r0
        L47:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ag.VideoCardPushModule__ProtoDecoder.meta_delete_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L58
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L55:
            r2.delete_list = r0
        L57:
            return r2
        L58:
            java.util.List<java.lang.String> r0 = r2.delete_list
            if (r0 != 0) goto L57
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L55
        L62:
            java.util.List<com.bytedance.android.livesdk.message.model.ag.VideoBigCard> r0 = r2.update_list
            if (r0 != 0) goto L47
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09Y3.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.ag.VideoCardPushModule");
    }
}
