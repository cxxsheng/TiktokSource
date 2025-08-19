package X;

import com.bytedance.android.livesdkapi.message.Text__ProtoDecoder;

/* renamed from: X.0ANx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266020ANx {
    public static InterfaceC21248117ym LIZIZ() {
        return Text__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.message.Text LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.message.Text r2 = new com.bytedance.android.livesdkapi.message.Text
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0ANx r0 = com.bytedance.android.livesdkapi.message.Text__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.message.Text__ProtoDecoder.meta_default_pattern
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L28
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.defaultPattern = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.Text__ProtoDecoder.meta_key
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L38
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.key = r0
        L38:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.Text__ProtoDecoder.meta_default_format
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L48
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.message.ITextFormat r0 = (com.bytedance.android.live.base.model.message.ITextFormat) r0
            r2.defaultFormat = r0
        L48:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.Text__ProtoDecoder.meta_schema_infos
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L56:
            r2.schemaInfos = r0
        L58:
            X.17zR r1 = com.bytedance.android.livesdkapi.message.Text__ProtoDecoder.meta_pieces
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L69
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L66:
            r2.pieces = r0
        L68:
            return r2
        L69:
            java.util.List<com.bytedance.android.livesdkapi.message.TextPiece> r0 = r2.pieces
            if (r0 != 0) goto L68
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L66
        L73:
            java.util.Map<java.lang.String, com.bytedance.android.live.base.model.message.SchemaInfo> r0 = r2.schemaInfos
            if (r0 != 0) goto L58
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C266020ANx.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.message.Text");
    }
}
