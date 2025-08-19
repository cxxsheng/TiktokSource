package X;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.069w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16045069w extends AbstractC16046069x<InterfaceC16047069y<MiddlewareBaseLayerContext>, MiddlewareBaseLayerContext> {
    public final Map<MultiTabType, LayerDescriptorList> LIZIZ = new LinkedHashMap();
    public final Map<MultiTabType, C06A0> LIZJ = new LinkedHashMap();

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        r6.add(r7);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC16046069x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<? extends X.InterfaceC16047069y<com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext>> r12) {
        /*
            r11 = this;
            java.lang.String r0 = "descList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.util.Iterator r10 = r12.iterator()
        L9:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r7 = r10.next()
            X.069y r7 = (X.InterfaceC16047069y) r7
            T extends com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r11.LIZ
            java.lang.String r9 = "layerContext"
            r8 = 0
            if (r0 != 0) goto L20
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)
            r0 = r8
        L20:
            com.bytedance.android.livesdk.vscore_api.tab.MultiTabType r1 = r7.LJFF(r0)
            java.util.Map<com.bytedance.android.livesdk.vscore_api.tab.MultiTabType, com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList> r0 = r11.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r6 = r0.get(r1)
            if (r6 != 0) goto L36
            com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList r6 = new com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList
            r6.<init>()
            r0.put(r1, r6)
        L36:
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.String r5 = "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor<com.bytedance.android.live.core.tetris.layer.LayerContext>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r5)
            com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor r7 = (com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor) r7
            T extends com.bytedance.android.live.core.tetris.layer.LayerContext r1 = r11.LIZ
            if (r1 != 0) goto L47
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)
            r1 = r8
        L47:
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.LayerContext"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r4 = r7.LJIILLIIL(r1)
            java.util.Iterator r3 = r6.iterator()
        L54:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor r1 = (com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r5)
            T extends com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r11.LIZ
            if (r0 != 0) goto L6c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)
            r0 = r8
        L6c:
            com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r0 = r1.LJIILLIIL(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L54
            if (r2 == 0) goto L79
            goto L9
        L79:
            r6.add(r7)
            goto L9
        L7d:
            java.util.Map<com.bytedance.android.livesdk.vscore_api.tab.MultiTabType, com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList> r0 = r11.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L89:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Laf
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList r1 = (com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList) r1
            java.util.Map<com.bytedance.android.livesdk.vscore_api.tab.MultiTabType, X.06A0> r0 = r11.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r2)
            X.069z r0 = (X.InterfaceC16048069z) r0
            if (r0 == 0) goto L89
            r0.kg(r1)
            goto L89
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16045069w.LIZ(java.util.List):void");
    }
}
