package X;

import com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder;

/* renamed from: X.0A7I, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A7I {
    public static InterfaceC21248117ym LIZIZ() {
        return CommonGuideMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0A7J LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0A7J r2 = new X.0A7J
            r2.<init>()
            X.0A7I r0 = com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder.meta_message_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.a = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder.meta_main_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.Text r0 = (com.bytedance.android.livesdkapi.message.Text) r0
            r2.b = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder.meta_secondary_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L41:
            r2.c = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder.meta_icon
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.d = r0
        L53:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder.meta_button_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.Text r0 = (com.bytedance.android.livesdkapi.message.Text) r0
            r2.e = r0
        L63:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder.meta_button_action_schema
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.f = r0
        L73:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder.meta_button_icon
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L83
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.g = r0
        L83:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder.meta_duration
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L97
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.h = r0
        L97:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder.meta_is_rounded_icon
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.i = r0
        Lab:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.CommonGuideMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        Lbb:
            return r2
        Lbc:
            java.util.List<X.09fb> r0 = r2.c
            if (r0 != 0) goto L43
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A7I.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0A7J");
    }
}
