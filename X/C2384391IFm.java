package X;

import com.bytedance.android.live.base.model.user.HostInfo__ProtoDecoder;

/* renamed from: X.1IFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384391IFm {
    public static InterfaceC21248117ym LIZIZ() {
        return HostInfo__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.HostInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.HostInfo r2 = new com.bytedance.android.live.base.model.user.HostInfo
            r2.<init>()
            X.1IFm r0 = com.bytedance.android.live.base.model.user.HostInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.HostInfo__ProtoDecoder.meta_follow_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.FollowInfo r0 = (com.bytedance.android.live.base.model.user.FollowInfo) r0
            r2.followInfo = r0
        L1f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.HostInfo__ProtoDecoder.meta_avatar_thumb
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.avatarThumb = r0
        L2f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.HostInfo__ProtoDecoder.meta_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L94
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L3d:
            r2.extra = r0
        L3f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.HostInfo__ProtoDecoder.meta_avatar_medium
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.avatarMedium = r0
        L4f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.HostInfo__ProtoDecoder.meta_gender
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.gender = r0
        L63:
            X.17zR r1 = com.bytedance.android.live.base.model.user.HostInfo__ProtoDecoder.meta_nickname
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.nickName = r0
        L73:
            X.17zR r1 = com.bytedance.android.live.base.model.user.HostInfo__ProtoDecoder.meta_avatar_large
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L83
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.avatarLarge = r0
        L83:
            X.17zR r1 = com.bytedance.android.live.base.model.user.HostInfo__ProtoDecoder.meta_signature
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L93
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.signature = r0
        L93:
            return r2
        L94:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.extra
            if (r0 != 0) goto L3f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2384391IFm.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.HostInfo");
    }
}
