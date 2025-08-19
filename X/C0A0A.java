package X;

import com.bytedance.android.live.base.model.message.NewHotChatMessage__ProtoDecoder;

/* renamed from: X.0A0A, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0A {
    public static InterfaceC21248117ym LIZIZ() {
        return NewHotChatMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0A0B LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0A0B r2 = new X.0A0B
            r2.<init>()
            X.0A0A r0 = com.bytedance.android.live.base.model.message.NewHotChatMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.message.NewHotChatMessage__ProtoDecoder.meta_hot_word_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.a = r0
        L1f:
            X.17zR r1 = com.bytedance.android.live.base.model.message.NewHotChatMessage__ProtoDecoder.meta_switch_duration
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.b = r0
        L33:
            X.17zR r1 = com.bytedance.android.live.base.model.message.NewHotChatMessage__ProtoDecoder.meta_highlight_area_priority_config
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            X.09Xr r0 = (X.C2430809Xr) r0
            r2.c = r0
        L43:
            X.17zR r1 = com.bytedance.android.live.base.model.message.NewHotChatMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L53:
            return r2
        L54:
            java.util.List<com.bytedance.android.live.base.model.message.HotWord> r0 = r2.a
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A0A.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0A0B");
    }
}
