package X;

import com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder;

/* renamed from: X.0AOv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266260AOv {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomUserSeqMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage r2 = new com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage
            r2.<init>()
            X.0AOv r0 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_total
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mTotal = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_ranks
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le7
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L31:
            r2.mContributors = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_pop_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.popStr = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_seats
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldc
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L51:
            r2.seats = r0
        L53:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_popularity
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mPopularity = r0
        L67:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_total_user
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.totalUser = r0
        L7b:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_total_user_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.totalUserStr = r0
        L8b:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_total_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.userCountStr = r0
        L9b:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_online_user_for_anchor
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.exactUserCountStr = r0
        Lab:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_total_pv_for_anchor
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.exactTotalUserStr = r0
        Lbb:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_up_right_stats_str_complete
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.topRightStrComplete = r0
        Lcb:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldb
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        Ldb:
            return r2
        Ldc:
            java.util.List<com.bytedance.android.livesdkapi.depend.message.Contributor> r0 = r2.seats
            if (r0 != 0) goto L53
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L51
        Le7:
            java.util.List<com.bytedance.android.livesdkapi.depend.message.Contributor> r0 = r2.mContributors
            if (r0 != 0) goto L33
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C266260AOv.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.message.RoomUserSeqMessage");
    }
}
