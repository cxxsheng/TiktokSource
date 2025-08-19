package X;

import com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder;

/* renamed from: X.09iD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2487809iD {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerContributeMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.LinkerContributeMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.LinkerContributeMessage r2 = new com.bytedance.android.livesdk.message.model.LinkerContributeMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09iD r0 = com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder.meta_open_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.openId = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder.meta_scene
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.scene = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder.meta_user_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.userId = r0
        L54:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder.meta_total_score
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L68
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mTotalScore = r0
        L68:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder.meta_micro_time_stamp
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.microTimeStamp = r0
        L7c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder.meta_user_contribute_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcd
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L8a:
            r2.mUserContributeList = r0
        L8c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder.meta_total_score_real_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mTotalScoreRealStr = r0
        L9c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder.meta_total_score_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mTotalScoreStr = r0
        Lac:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder.meta_quick_interact
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.liveinteract.plantform.model.LinkMicQuickInteract r0 = (com.bytedance.android.live.liveinteract.plantform.model.LinkMicQuickInteract) r0
            r2.mQuickInteract = r0
        Lbc:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkerContributeMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        Lcc:
            return r2
        Lcd:
            java.util.List<com.bytedance.android.livesdk.message.model.LinkerContributeMessage$UserContribute> r0 = r2.mUserContributeList
            if (r0 != 0) goto L8c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2487809iD.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.LinkerContributeMessage");
    }
}
