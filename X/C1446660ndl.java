package X;

import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ndl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446660ndl {
    public final StartLiveScene LIZ;
    public final C1445620nc5 LIZIZ;

    public C1446660ndl(StartLiveScene startLiveScene, C1445620nc5 roomCoreDataCenter) {
        Intrinsics.checkNotNullParameter(startLiveScene, "startLiveScene");
        Intrinsics.checkNotNullParameter(roomCoreDataCenter, "roomCoreDataCenter");
        this.LIZ = startLiveScene;
        this.LIZIZ = roomCoreDataCenter;
    }

    public static void LIZ(InterfaceC1447060neP interfaceC1447060neP, HashMap map, AbstractC783390UhS... abstractC783390UhSArr) {
        ArrayList arrayList = (ArrayList) map.get(interfaceC1447060neP);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (AbstractC783390UhS abstractC783390UhS : abstractC783390UhSArr) {
            arrayList.add(abstractC783390UhS);
        }
        map.put(interfaceC1447060neP, arrayList);
    }
}
