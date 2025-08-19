package X;

import com.bytedance.android.live.base.model.user.UserAttr__ProtoDecoder;

/* renamed from: X.0AQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266620AQf {
    public static InterfaceC21248117ym LIZIZ() {
        return UserAttr__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.UserAttr LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.UserAttr r2 = new com.bytedance.android.live.base.model.user.UserAttr
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AQf r0 = com.bytedance.android.live.base.model.user.UserAttr__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.UserAttr__ProtoDecoder.meta_admin_privileges
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L51
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.adminPrivileges = r0
        L28:
            X.17zR r1 = com.bytedance.android.live.base.model.user.UserAttr__ProtoDecoder.meta_is_muted
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.isMuted = r0
        L3c:
            X.17zR r1 = com.bytedance.android.live.base.model.user.UserAttr__ProtoDecoder.meta_is_admin
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.isAdmin = r0
        L50:
            return r2
        L51:
            java.util.List<java.lang.Integer> r0 = r2.adminPrivileges
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C266620AQf.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.UserAttr");
    }
}
