package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData__ProtoDecoder;

/* renamed from: X.09aA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2437909aA {
    public static InterfaceC21248117ym LIZIZ() {
        return HighlightContainerSyncData__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData r2 = new com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData
            r2.<init>()
            X.09aA r0 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData__ProtoDecoder.meta_highlight_items
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L44
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.highlightItems = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData__ProtoDecoder.meta_sync_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.syncVersion = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData__ProtoDecoder.meta_carousel_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.wrds.syncdata.highlight.CarouselInfo r0 = (com.bytedance.android.livesdk.wrds.syncdata.highlight.CarouselInfo) r0
            r2.carouselInfo = r0
        L43:
            return r2
        L44:
            java.util.List<com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem> r0 = r2.highlightItems
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2437909aA.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData");
    }
}
