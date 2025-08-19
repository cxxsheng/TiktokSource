package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309440Bxr {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(ILinkPlayerInfoBridge linkPlayerInfo, Map map) {
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        Map.Entry entryLIZ = LIZ(linkPlayerInfo.getInteractId(), map);
        if (entryLIZ != null) {
            linkPlayerInfo.setLinkRoomUser(true);
            linkPlayerInfo.setLinkRoomId(((Number) entryLIZ.getKey()).longValue());
            linkPlayerInfo.setRoomLinkSilenceStatus(((IRoomLinkerContentBridge) entryLIZ.getValue()).getRoomLinkSilenceStatus());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x000d, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map.Entry LIZ(java.lang.String r6, java.util.Map r7) {
        /*
            r5 = 0
            if (r7 == 0) goto L45
            java.util.Set r0 = r7.entrySet()
            if (r0 == 0) goto L45
            java.util.Iterator r4 = r0.iterator()
        Ld:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L45
            java.lang.Object r3 = r4.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r0 = r3.getValue()
            com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge) r0
            if (r0 == 0) goto Ld
            java.util.List r0 = r0.getLinkedUsers()
            if (r0 == 0) goto Ld
            java.util.Iterator r2 = r0.iterator()
        L2b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ld
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge) r0
            java.lang.String r0 = r0.getInteractId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L2b
            if (r1 == 0) goto Ld
            return r3
        L45:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C309440Bxr.LIZ(java.lang.String, java.util.Map):java.util.Map$Entry");
    }
}
