package X;

import com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage__ProtoDecoder;

/* renamed from: X.0A0L, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0L {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAudienceKtvMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage r2 = new com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0A0L r0 = com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage__ProtoDecoder.meta_message_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.messageType = r0
        L30:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage__ProtoDecoder.meta_list_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L3e:
            r2.mMusicInfoList = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage__ProtoDecoder.meta_want_sing_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.wantSingCount = r0
        L54:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage__ProtoDecoder.meta_want_sing_song_threshold
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L68
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.wantSingSongThreshold = r0
        L68:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage__ProtoDecoder.meta_sung_song_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.sungSongCount = r0
        L7c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage__ProtoDecoder.meta_is_downgrade
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.isDowngrade = r0
        L90:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage__ProtoDecoder.meta_all_song_unique_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb1
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L9e:
            r2.allSongUniqueList = r0
        La0:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        Lb0:
            return r2
        Lb1:
            java.util.List<com.bytedance.android.live.multilink.ktv.SongUniqueInfo> r0 = r2.allSongUniqueList
            if (r0 != 0) goto La0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L9e
        Lbb:
            java.util.List<com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage$ListInfo> r0 = r2.mMusicInfoList
            if (r0 != 0) goto L40
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A0L.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage");
    }
}
