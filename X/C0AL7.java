package X;

import com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig__ProtoDecoder;

/* renamed from: X.0AL7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AL7 {
    public static InterfaceC21248117ym LIZIZ() {
        return TeamFightConfig__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig r2 = new com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig
            r2.<init>()
            X.0AL7 r0 = com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig__ProtoDecoder.meta_score_type_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L78
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.LIZ = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig__ProtoDecoder.meta_finish_fallback_delay_sec
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.fallbackDelay = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig__ProtoDecoder.meta_score_type_info_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L41:
            r2.LIZIZ = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig__ProtoDecoder.meta_custom_team_config
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightCustomTeamConfig r0 = (com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightCustomTeamConfig) r0
            r2.LIZJ = r0
        L53:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig__ProtoDecoder.meta_duration_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L64
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L61:
            r2.durationList = r0
        L63:
            return r2
        L64:
            java.util.List<java.lang.Long> r0 = r2.durationList
            if (r0 != 0) goto L63
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L61
        L6e:
            java.util.List<X.0AL6> r0 = r2.LIZIZ
            if (r0 != 0) goto L43
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L41
        L78:
            java.util.List<java.lang.Integer> r0 = r2.LIZ
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AL7.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig");
    }
}
