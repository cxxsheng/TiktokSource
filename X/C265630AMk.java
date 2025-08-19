package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventureSettingContent__ProtoDecoder;

/* renamed from: X.0AMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265630AMk {
    public static InterfaceC21248117ym LIZIZ() {
        return AdventureSettingContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.interact.AdventureSettingContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.interact.AdventureSettingContent r2 = new com.bytedance.android.livesdk.chatroom.model.interact.AdventureSettingContent
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AMk r0 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureSettingContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureSettingContent__ProtoDecoder.meta_header_background
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L28
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.headerBackground = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureSettingContent__ProtoDecoder.meta_stage_info_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L49
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L36:
            r2.normalStageInfoList = r0
        L38:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureSettingContent__ProtoDecoder.meta_call_stage
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L48
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.chatroom.model.interact.AdventureStageInfo r0 = (com.bytedance.android.livesdk.chatroom.model.interact.AdventureStageInfo) r0
            r2.callStageInfo = r0
        L48:
            return r2
        L49:
            java.util.List<com.bytedance.android.livesdk.chatroom.model.interact.AdventureStageInfo> r0 = r2.normalStageInfoList
            if (r0 != 0) goto L38
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C265630AMk.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.interact.AdventureSettingContent");
    }
}
