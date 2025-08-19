package X;

import com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage__ProtoDecoder;

/* renamed from: X.09ci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2453709ci {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkSettingNotifyMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage r2 = new com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09ci r0 = com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage__ProtoDecoder.meta_settings
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L2a:
            r2.settings = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage__ProtoDecoder.meta_paied_or_time_limit_change_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage$PaidOrTimeLimitChangeContent r0 = (com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage.PaidOrTimeLimitChangeContent) r0
            r2.paidOrTimeLimitChangeContent = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L4c:
            return r2
        L4d:
            java.util.List<com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting> r0 = r2.settings
            if (r0 != 0) goto L2c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2453709ci.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage");
    }
}
