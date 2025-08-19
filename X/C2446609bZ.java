package X;

import com.bytedance.android.livesdk.message.model.ShowLinkedLiveRoomsMessage__ProtoDecoder;

/* renamed from: X.09bZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2446609bZ {
    public static InterfaceC21248117ym LIZIZ() {
        return ShowLinkedLiveRoomsMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2446709ba LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.09ba r2 = new X.09ba
            r2.<init>()
            X.09bZ r0 = com.bytedance.android.livesdk.message.model.ShowLinkedLiveRoomsMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ShowLinkedLiveRoomsMessage__ProtoDecoder.meta_episode_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.a = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ShowLinkedLiveRoomsMessage__ProtoDecoder.meta_entry_title
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.b = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ShowLinkedLiveRoomsMessage__ProtoDecoder.meta_linked_live_rooms
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L41:
            r2.c = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ShowLinkedLiveRoomsMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L53:
            return r2
        L54:
            java.util.List<X.09fv> r0 = r2.c
            if (r0 != 0) goto L43
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2446609bZ.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.09ba");
    }
}
