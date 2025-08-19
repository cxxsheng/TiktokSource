package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder;

/* renamed from: X.0AH9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AH9 {
    public static InterfaceC21248117ym LIZIZ() {
        return LiveCoreSDKData_PullData__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.PullData LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData r2 = new com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AH9 r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder.meta_Hls
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld5
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.hls = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder.meta_display
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L38
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Display r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Display) r0
            r2.display = r0
        L38:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.version = r0
        L4c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder.meta_extension
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Extension r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Extension) r0
            r2.extension = r0
        L5c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder.meta_stream_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.streamData = r0
        L6c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder.meta_codec
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.codec = r0
        L7c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder.meta_hls_data_unencrypted
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L8a:
            r2.hlsDataUnencrypted = r0
        L8c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder.meta_Flv
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc1
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L9a:
            r2.flv = r0
        L9c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder.meta_options
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Options r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Options) r0
            r2.options = r0
        Lac:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData_PullData__ProtoDecoder.meta_kind
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc0
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.kind = r0
        Lc0:
            return r2
        Lc1:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PlayInfo> r0 = r2.flv
            if (r0 != 0) goto L9c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L9a
        Lcb:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.hlsDataUnencrypted
            if (r0 != 0) goto L8c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L8a
        Ld5:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PlayInfo> r0 = r2.hls
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AH9.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData");
    }
}
