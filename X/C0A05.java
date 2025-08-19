package X;

import com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder;

/* renamed from: X.0A05, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A05 {
    public static InterfaceC21248117ym LIZIZ() {
        return AssetMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.AssetMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.AssetMessage r2 = new com.bytedance.android.livesdk.message.model.AssetMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0A05 r0 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_asset_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.assetId = r0
        L30:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_panel_display_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.Text r0 = (com.bytedance.android.livesdkapi.message.Text) r0
            r2.panelDisplayText = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_show_message
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.showMessage = r0
        L54:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_show_panel
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L68
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.showPanel = r0
        L68:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_priority
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L78
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.message.model.GiftIMPriority r0 = (com.bytedance.android.livesdk.message.model.GiftIMPriority) r0
            r2.priority = r0
        L78:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_play_priority
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.playPriority = r0
        L8c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_required_assets
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lfd
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L9a:
            r2.requiredAssets = r0
        L9c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_diy_item_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.diyItemInfo = r0
        Lac:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_scene
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.scene = r0
        Lbc:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_log_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mLogId = r0
        Lcc:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_user
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldc
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.User r0 = (com.bytedance.android.live.base.model.user.User) r0
            r2.mFromUser = r0
        Ldc:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_to_user
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lec
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.User r0 = (com.bytedance.android.live.base.model.user.User) r0
            r2.mToUser = r0
        Lec:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AssetMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lfc
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        Lfc:
            return r2
        Lfd:
            java.util.List<java.lang.Integer> r0 = r2.requiredAssets
            if (r0 != 0) goto L9c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L9a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A05.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.AssetMessage");
    }
}
