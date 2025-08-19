package Y;

import X.C1442730nXQ;
import X.C20939316q4;
import X.C20975416vt;
import X.C20976016vz;
import X.InterfaceC20901816k1;
import X.InterfaceC20902316k6;
import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS1S1200100_43 implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS1S1200100_43 aObjectS1S1200100_43, Object obj) {
        InterfaceC20902316k6 interfaceC20902316k6LLZZ;
        UILayout uILayoutLJI;
        C20975416vt c20975416vt = (C20975416vt) aObjectS1S1200100_43.l1;
        String str = aObjectS1S1200100_43.s0;
        IAnchorUpdateLayoutContent.UpdateAnchorLayoutType updateType = (IAnchorUpdateLayoutContent.UpdateAnchorLayoutType) aObjectS1S1200100_43.l2;
        long j = aObjectS1S1200100_43.j3;
        int iOrdinal = 0;
        c20975416vt.e = false;
        C20939316q4 c20939316q4X1 = c20975416vt.c.x1();
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Comparable comparableLIZIZ = C20976016vz.LIZIZ(c20975416vt.a.i);
        int iOrdinal2 = c20975416vt.a.i.LIZJ.ordinal();
        c20939316q4X1.getClass();
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (comparableLIZIZ == null) {
            comparableLIZIZ = 0L;
        }
        linkedHashMap.put("current_update_user_id", comparableLIZIZ);
        InterfaceC20901816k1 interfaceC20901816k1 = c20939316q4X1.d;
        if (interfaceC20901816k1 != null && (interfaceC20902316k6LLZZ = interfaceC20901816k1.LLZZ()) != null && (uILayoutLJI = interfaceC20902316k6LLZZ.LJI()) != null) {
            iOrdinal = uILayoutLJI.ordinal();
        }
        linkedHashMap.put("current_ui_layout", Integer.valueOf(iOrdinal));
        linkedHashMap.put("current_range", Integer.valueOf(iOrdinal2));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("update_user_id", str);
        linkedHashMap.put("update_type", Integer.valueOf(updateType.ordinal()));
        linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
        c20939316q4X1.LJJJJIZL("anchor_update_layout_success", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS1S1200100_43 aObjectS1S1200100_43, Object obj) {
        InterfaceC20902316k6 interfaceC20902316k6LLZZ;
        UILayout uILayoutLJI;
        C20975416vt c20975416vt = (C20975416vt) aObjectS1S1200100_43.l1;
        String str = aObjectS1S1200100_43.s0;
        IAnchorUpdateLayoutContent.UpdateAnchorLayoutType updateType = (IAnchorUpdateLayoutContent.UpdateAnchorLayoutType) aObjectS1S1200100_43.l2;
        long j = aObjectS1S1200100_43.j3;
        Throwable it = (Throwable) obj;
        int iOrdinal = 0;
        c20975416vt.e = false;
        C20939316q4 c20939316q4X1 = c20975416vt.c.x1();
        Intrinsics.checkNotNull(it);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Comparable comparableLIZIZ = C20976016vz.LIZIZ(c20975416vt.a.i);
        int iOrdinal2 = c20975416vt.a.i.LIZJ.ordinal();
        c20939316q4X1.getClass();
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (comparableLIZIZ == null) {
            comparableLIZIZ = 0L;
        }
        linkedHashMap.put("current_update_user_id", comparableLIZIZ);
        InterfaceC20901816k1 interfaceC20901816k1 = c20939316q4X1.d;
        if (interfaceC20901816k1 != null && (interfaceC20902316k6LLZZ = interfaceC20901816k1.LLZZ()) != null && (uILayoutLJI = interfaceC20902316k6LLZZ.LJI()) != null) {
            iOrdinal = uILayoutLJI.ordinal();
        }
        linkedHashMap.put("current_ui_layout", Integer.valueOf(iOrdinal));
        linkedHashMap.put("current_range", Integer.valueOf(iOrdinal2));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("update_user_id", str);
        linkedHashMap.put("update_type", Integer.valueOf(updateType.ordinal()));
        linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, it);
        linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
        c20939316q4X1.LJJJJIZL("anchor_update_layout_failed", linkedHashMap);
        C1442730nXQ.LIZLLL(it);
        return Unit.INSTANCE;
    }

    public AObjectS1S1200100_43(C20975416vt c20975416vt, String str, IAnchorUpdateLayoutContent.UpdateAnchorLayoutType updateAnchorLayoutType, long j, int i) {
        this.$t = i;
        this.l1 = c20975416vt;
        this.s0 = str;
        this.l2 = updateAnchorLayoutType;
        this.j3 = j;
    }
}
