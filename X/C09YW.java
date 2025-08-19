package X;

import com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra_Background__ProtoDecoder;

/* renamed from: X.09YW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09YW {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomNotifyMessageExtra_Background__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra.Background LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra$Background r2 = new com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra$Background
            r2.<init>()
            X.09YW r0 = com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra_Background__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra_Background__ProtoDecoder.meta_uri
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mUri = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra_Background__ProtoDecoder.meta_url_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L58
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L2d:
            r2.mUrls = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra_Background__ProtoDecoder.meta_width
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.width = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra_Background__ProtoDecoder.meta_height
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.height = r0
        L57:
            return r2
        L58:
            java.util.List<java.lang.String> r0 = r2.mUrls
            if (r0 != 0) goto L2f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09YW.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra$Background");
    }
}
