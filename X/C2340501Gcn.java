package X;

/* renamed from: X.1Gcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340501Gcn {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment LIZ(android.os.Bundle r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "uniqueKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = X.C5827028w.LIZ()
            r5 = 1
            r4 = 0
            if (r0 == 0) goto Lb5
            com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r0 = X.C1511300pK1.LIZ(r7)
            if (r0 == 0) goto L39
            com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment r3 = r0.H
            if (r3 == 0) goto L39
            int r0 = r3.getListTab()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            boolean r0 = r3.isAdded()
            if (r0 != 0) goto L39
            if (r2 == 0) goto L2d
            int r0 = r2.intValue()
            if (r0 == r5) goto La7
        L2d:
            int r1 = com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager.LIZIZ()
            if (r2 == 0) goto L39
            int r0 = r2.intValue()
            if (r0 == r1) goto La7
        L39:
            com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment r3 = new com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment
            r3.<init>(r7)
        L3e:
            com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r0 = X.C1511300pK1.LIZ(r7)
            if (r0 == 0) goto La5
            com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo r0 = r0.il1()
            java.lang.String r2 = r0.getLogExtra()
        L4c:
            java.lang.String r1 = "log_extra"
            if (r6 == 0) goto L5b
            java.lang.Object r0 = r6.get(r1)
            if (r0 != 0) goto L5b
            if (r6 == 0) goto L5b
            r6.putString(r1, r2)
        L5b:
            java.lang.String r2 = "anchor_product_id"
            if (r6 == 0) goto L81
            java.lang.String r0 = r6.getString(r2)
            if (r0 == 0) goto L81
            r4 = r0
        L66:
            r3.anchorProductId = r4
            if (r6 == 0) goto L6d
            r6.remove(r2)
        L6d:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r0.putAll(r6)
            r3.setArguments(r0)
            com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r0 = X.C1511300pK1.LIZ(r7)
            if (r0 == 0) goto L80
            r0.G = r3
        L80:
            return r3
        L81:
            com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r1 = X.C1511300pK1.LIZ(r7)
            if (r1 == 0) goto L66
            boolean r0 = r1.q
            if (r0 != 0) goto L66
            r1.il1()
            r1.q = r5
            com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo r0 = r1.il1()
            java.util.Map r0 = r0.getAutoAnchorInfoV2()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r0.get(r2)
            if (r0 == 0) goto L66
            java.lang.String r4 = r0.toString()
            goto L66
        La5:
            r2 = r4
            goto L4c
        La7:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r1 = "live_life_shelf_reuse"
            r0 = 0
            X.C2340411Gce.LIZ(r1, r2, r0)
            r3.isDestroyed = r0
            goto L3e
        Lb5:
            com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment r3 = new com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment
            r3.<init>(r7)
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2340501Gcn.LIZ(android.os.Bundle, java.lang.String):com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment");
    }
}
