package X;

import com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder;

/* renamed from: X.0ANb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265800ANb {
    public static InterfaceC21248117ym LIZIZ() {
        return ProtoMessageFetchResult__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C265810ANc LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0ANc r2 = new X.0ANc
            r2.<init>()
            X.0ANb r0 = com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder.meta_messages
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lce
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.LIZ = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder.meta_cursor
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LIZIZ = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder.meta_fetch_interval
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZJ = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder.meta_now
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZLLL = r0
        L57:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder.meta_internal_ext
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJ = r0
        L67:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder.meta_fetch_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.LJFF = r0
        L7b:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder.meta_route_params
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc4
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L89:
            r2.LJI = r0
        L8b:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder.meta_heartbeat_duration
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LJII = r0
        L9f:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder.meta_need_ack
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb3
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.LJIIIIZZ = r0
        Lb3:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult__ProtoDecoder.meta_push_server
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJIIIZ = r0
        Lc3:
            return r2
        Lc4:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.LJI
            if (r0 != 0) goto L8b
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L89
        Lce:
            java.util.List<X.0ANe> r0 = r2.LIZ
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C265800ANb.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0ANc");
    }
}
