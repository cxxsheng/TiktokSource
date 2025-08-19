package X;

import com.bytedance.android.live.base.model.dynamic.NoticeDetail__ProtoDecoder;

/* renamed from: X.0AMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265660AMn {
    public static InterfaceC21248117ym LIZIZ() {
        return NoticeDetail__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C265670AMo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0AMo r2 = new X.0AMo
            r2.<init>()
            X.0AMn r0 = com.bytedance.android.live.base.model.dynamic.NoticeDetail__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.dynamic.NoticeDetail__ProtoDecoder.meta_release_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZ = r0
        L23:
            X.17zR r1 = com.bytedance.android.live.base.model.dynamic.NoticeDetail__ProtoDecoder.meta_scheduled_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZIZ = r0
        L37:
            X.17zR r1 = com.bytedance.android.live.base.model.dynamic.NoticeDetail__ProtoDecoder.meta_video_title
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LIZJ = r0
        L47:
            X.17zR r1 = com.bytedance.android.live.base.model.dynamic.NoticeDetail__ProtoDecoder.meta_cover_urls
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L80
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L55:
            r2.LIZLLL = r0
        L57:
            X.17zR r1 = com.bytedance.android.live.base.model.dynamic.NoticeDetail__ProtoDecoder.meta_play_number
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LJ = r0
        L6b:
            X.17zR r1 = com.bytedance.android.live.base.model.dynamic.NoticeDetail__ProtoDecoder.meta_item_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LJFF = r0
        L7f:
            return r2
        L80:
            java.util.List<java.lang.String> r0 = r2.LIZLLL
            if (r0 != 0) goto L57
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C265660AMn.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0AMo");
    }
}
