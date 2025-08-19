package X;

/* renamed from: X.0yeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869850yeK {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Boolean LIZJ(com.bytedance.locallife.tempo2.node.BaseProtoNode r4, java.lang.Object r5, java.lang.String r6, java.lang.String[] r7) {
        /*
            java.lang.String r0 = "protoNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r2 = "style"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            r3 = 0
            if (r0 == 0) goto L2b
            com.bytedance.locallife.tempo2.node.DynamicInfo r0 = r4.getDynamicInfo()
            java.lang.String r0 = r0.getDynamicStyleExpr()
            if (r0 == 0) goto L2b
            int r0 = r0.length()
            if (r0 == 0) goto L2b
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L2b:
            boolean r1 = r5 instanceof java.lang.String
            r0 = 0
            if (r1 == 0) goto L97
            int r1 = r6.hashCode()
            r0 = 13085340(0xc7aa9c, float:1.8336467E-38)
            if (r1 == r0) goto L77
            r0 = 96891546(0x5c6729a, float:1.8661928E-35)
            if (r1 == r0) goto L66
            r0 = 109780401(0x68b1db1, float:5.2329616E-35)
            if (r1 != r0) goto L94
            boolean r0 = r6.equals(r2)
            if (r0 == 0) goto L94
            com.bytedance.locallife.tempo2.node.DynamicInfo r0 = r4.getDynamicInfo()
            java.util.Map r2 = r0.getStyleMap()
        L51:
            if (r2 == 0) goto L94
            if (r7 == 0) goto L8b
            int r1 = r7.length
        L56:
            if (r3 >= r1) goto L88
            r0 = r7[r3]
            boolean r0 = r2.containsKey(r0)
            if (r0 == 0) goto L63
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L63:
            int r3 = r3 + 1
            goto L56
        L66:
            java.lang.String r0 = "event"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L94
            com.bytedance.locallife.tempo2.node.DynamicInfo r0 = r4.getDynamicInfo()
            java.util.Map r2 = r0.getInteractionMap()
            goto L51
        L77:
            java.lang.String r0 = "attribute"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L94
            com.bytedance.locallife.tempo2.node.DynamicInfo r0 = r4.getDynamicInfo()
            java.util.Map r2 = r0.getAttributeMap()
            goto L51
        L88:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L8b:
            boolean r0 = r2.containsKey(r5)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L94:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L97:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1869850yeK.LIZJ(com.bytedance.locallife.tempo2.node.BaseProtoNode, java.lang.Object, java.lang.String, java.lang.String[]):java.lang.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(android.content.Context r12, com.bytedance.locallife.tempo2.tree.ProtoTree r13, X.C1869320ydT r14, java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.locallife.tempo2.view.holder.NodeHolder> r15, com.bytedance.locallife.tempo2.TempoView r16) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "protoTree"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "loadConfig"
            r10 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            com.bytedance.locallife.tempo2.engine.TempoEngine r2 = r10.LIZ
            com.bytedance.locallife.tempo2.tree.TreeStruct r0 = r13.getMainTree()
            java.util.Map r0 = r0.getNodeMap()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r5 = r0.iterator()
        L27:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r3 = r0.getValue()
            com.bytedance.locallife.tempo2.node.ProtoNode r3 = (com.bytedance.locallife.tempo2.node.ProtoNode) r3
            boolean r0 = r3 instanceof com.bytedance.locallife.tempo2.node.BaseProtoNode
            if (r0 == 0) goto L27
            r6 = r3
            com.bytedance.locallife.tempo2.node.BaseProtoNode r6 = (com.bytedance.locallife.tempo2.node.BaseProtoNode) r6
            java.lang.String r0 = r6.getTagName()
            X.0yf4 r4 = r2.LIZLLL(r0)
            if (r4 == 0) goto L27
            com.bytedance.locallife.tempo2.view.holder.NodeHolder r9 = r4.LIZ(r12)
            com.bytedance.locallife.tempo2.engine.TempoEngine r0 = r10.LIZ
            X.0yeO r0 = r0.LJ
            boolean r0 = r0.LJFF
            if (r0 == 0) goto L8a
            if (r9 == 0) goto L27
            r9.LJIILIIL()
        L5b:
            r0 = r16
            r9.LIZJ(r10, r0)
            r9.LJIIIIZZ = r6
            boolean r0 = r9 instanceof com.bytedance.locallife.tempo2.view.holder.TempoYogaNodeHolder
            if (r0 == 0) goto L6c
            r1 = r9
            com.bytedance.locallife.tempo2.view.holder.TempoYogaNodeHolder r1 = (com.bytedance.locallife.tempo2.view.holder.TempoYogaNodeHolder) r1
            r0 = 1
            r1.LJIILL = r0
        L6c:
            java.util.Map r7 = r6.getStyleMap()
            X.0yeX r8 = r4.LIZIZ
            java.lang.String r11 = "style"
            LIZ(r6, r7, r8, r9, r10, r11)
            java.util.Map r7 = r6.getAttributeMap()
            X.0yeX r8 = r4.LIZJ
            java.lang.String r11 = "attribute"
            LIZ(r6, r7, r8, r9, r10, r11)
            java.lang.String r0 = r3.getId()
            r15.put(r0, r9)
            goto L27
        L8a:
            if (r9 != 0) goto L5b
            goto L27
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1869850yeK.LIZIZ(android.content.Context, com.bytedance.locallife.tempo2.tree.ProtoTree, X.0ydT, java.util.concurrent.ConcurrentHashMap, com.bytedance.locallife.tempo2.TempoView):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.bytedance.locallife.tempo2.node.BaseProtoNode r17, java.util.Map<java.lang.String, ? extends java.lang.Object> r18, X.C1869980yeX r19, com.bytedance.locallife.tempo2.view.holder.NodeHolder r20, X.C1869320ydT r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1869850yeK.LIZ(com.bytedance.locallife.tempo2.node.BaseProtoNode, java.util.Map, X.0yeX, com.bytedance.locallife.tempo2.view.holder.NodeHolder, X.0ydT, java.lang.String):void");
    }
}
