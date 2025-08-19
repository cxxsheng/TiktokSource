package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_Options__ProtoDecoder;

/* renamed from: X.0AHA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHA {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveCoreSDKData_Options__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Options LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Options r2 = new com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Options
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AHA r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_Options__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_Options__ProtoDecoder.meta_qualities
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.qualityList = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_Options__ProtoDecoder.meta_vpass_default
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.vPassDefault = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_Options__ProtoDecoder.meta_default_quality
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r0
            r2.defaultQuality = r0
        L4c:
            return r2
        L4d:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality> r0 = r2.qualityList
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AHA.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Options");
    }
}
