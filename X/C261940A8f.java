package X;

import com.bytedance.android.live.base.model.FlexImageStruct__ProtoDecoder;

/* renamed from: X.0A8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261940A8f {
    public static InterfaceC21248117ym LIZIZ() {
        return FlexImageStruct__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.FlexImageStruct LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.FlexImageStruct r2 = new com.bytedance.android.live.base.model.FlexImageStruct
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0A8f r0 = com.bytedance.android.live.base.model.FlexImageStruct__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.FlexImageStruct__ProtoDecoder.meta_url_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.urlList = r0
        L28:
            X.17zR r1 = com.bytedance.android.live.base.model.FlexImageStruct__ProtoDecoder.meta_uri
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L38
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.uri = r0
        L38:
            X.17zR r1 = com.bytedance.android.live.base.model.FlexImageStruct__ProtoDecoder.meta_flex_setting
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L49
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L46:
            r2.flexSetting = r0
        L48:
            return r2
        L49:
            java.util.List<java.lang.Long> r0 = r2.flexSetting
            if (r0 != 0) goto L48
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L46
        L53:
            java.util.List<java.lang.String> r0 = r2.urlList
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C261940A8f.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.FlexImageStruct");
    }
}
