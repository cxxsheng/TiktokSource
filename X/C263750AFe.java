package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent__ProtoDecoder;

/* renamed from: X.0AFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263750AFe {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerResumeAudienceContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent r2 = new com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AFe r0 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent__ProtoDecoder.meta_linked_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.mLinkUsers = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.version = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent__ProtoDecoder.meta_live_core_ext_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.liveCoreExtInfo = r0
        L4c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent__ProtoDecoder.meta_rtc_ext_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.rtcExtInfo = r0
        L5c:
            return r2
        L5d:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser> r0 = r2.mLinkUsers
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C263750AFe.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerResumeAudienceContent");
    }
}
