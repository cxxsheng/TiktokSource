package X;

import com.bytedance.android.livesdk.message.model.UnionLiveNoticeMessage__ProtoDecoder;

/* renamed from: X.09XR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XR {
    public static InterfaceC21248117ym LIZIZ() {
        return UnionLiveNoticeMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1870407Ed LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.07Ed r2 = new X.07Ed
            r2.<init>()
            X.09XR r0 = com.bytedance.android.livesdk.message.model.UnionLiveNoticeMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.UnionLiveNoticeMessage__ProtoDecoder.meta_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.a = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.UnionLiveNoticeMessage__ProtoDecoder.meta_schema
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L2d:
            r2.b = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.UnionLiveNoticeMessage__ProtoDecoder.meta_duration
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.c = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.UnionLiveNoticeMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L53:
            return r2
        L54:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.b
            if (r0 != 0) goto L2f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09XR.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.07Ed");
    }
}
