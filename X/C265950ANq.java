package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect__ProtoDecoder;

/* renamed from: X.0ANq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265950ANq {
    public static InterfaceC21248117ym LIZIZ() {
        return CityEffect__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect r2 = new com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0ANq r0 = com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect__ProtoDecoder.meta_show_effect_open_id_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.showEffectOpenIdList = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect__ProtoDecoder.meta_show_effect_user_id_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L59
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L36:
            r2.showEffectUserIdList = r0
        L38:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect__ProtoDecoder.meta_effect_resource
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L48
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.api.IImageModel r0 = (com.bytedance.android.live.api.IImageModel) r0
            r2.cityEffect = r0
        L48:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect__ProtoDecoder.meta_city
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L58
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.city = r0
        L58:
            return r2
        L59:
            java.util.List<java.lang.Long> r0 = r2.showEffectUserIdList
            if (r0 != 0) goto L38
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L36
        L63:
            java.util.List<java.lang.String> r0 = r2.showEffectOpenIdList
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C265950ANq.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect");
    }
}
