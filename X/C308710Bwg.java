package X;

import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;

/* renamed from: X.0Bwg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308710Bwg {
    public static LinkRoomFightContext LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(InterfaceC308700Bwf.class);
        if (c1627510sLSLJFF instanceof LinkRoomFightContext) {
            return (LinkRoomFightContext) c1627510sLSLJFF;
        }
        return null;
    }

    public static InterfaceC308280Bvz LIZIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        LinkRoomFightContext linkRoomFightContextLIZ = LIZ();
        if (linkRoomFightContextLIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) linkRoomFightContextLIZ.c.LIZ(linkRoomFightContextLIZ, LinkRoomFightContext.j[0])) != null) {
            return (InterfaceC308280Bvz) interfaceC1702506eq.getValue();
        }
        return null;
    }

    public static boolean LIZLLL() {
        InterfaceC1162204Zt<AbstractC308590BwU> interfaceC1162204ZtAl1;
        AbstractC308590BwU value;
        LinkRoomFightContext linkRoomFightContextLIZ = LIZ();
        if (linkRoomFightContextLIZ != null && linkRoomFightContextLIZ.b) {
            InterfaceC308280Bvz interfaceC308280BvzLIZIZ = LIZIZ();
            if (interfaceC308280BvzLIZIZ != null && interfaceC308280BvzLIZIZ.LLLLIL()) {
                return true;
            }
            return false;
        }
        LinkRoomFightContext linkRoomFightContextLIZ2 = LIZ();
        if (linkRoomFightContextLIZ2 != null && (interfaceC1162204ZtAl1 = linkRoomFightContextLIZ2.al1()) != null && (value = interfaceC1162204ZtAl1.getValue()) != null && value.LIZ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C641740OzZ r4, boolean r5) {
        /*
            java.lang.String r0 = "region"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0C58 r0 = X.C0C58.LJIIL()
            java.util.Map$Entry<java.lang.Long, ? extends com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge> r0 = r0.LJIILL
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge) r0
            if (r0 == 0) goto L64
            java.util.List r0 = r0.getLinkedUsers()
            if (r0 == 0) goto L64
            java.util.Iterator r3 = r0.iterator()
        L1f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge) r0
            java.lang.String r1 = r0.getInteractId()
            java.lang.String r0 = r4.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1f
            if (r2 == 0) goto L64
            X.0C58 r0 = X.C0C58.LJIIL()
            java.util.Map$Entry<java.lang.Long, ? extends com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge> r0 = r0.LJIILL
            if (r0 == 0) goto L65
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge) r0
            if (r0 == 0) goto L65
            int r1 = r0.getRoomLinkSilenceStatus()
            r0 = 1
            if (r1 != r0) goto L65
        L51:
            r4.LJIIJ = r0
            if (r5 == 0) goto L64
            r0 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            r4.LJFF = r0
            r4.LJI = r0
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r4.LIZLLL = r0
            r4.LJ = r0
        L64:
            return
        L65:
            r0 = 0
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C308710Bwg.LIZJ(X.0OzZ, boolean):void");
    }
}
