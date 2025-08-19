package X;

import android.content.Context;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c33, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001060c33 {
    public static final C1002310c54 LIZJ = new C1002310c54();
    public final Context LIZ;
    public final CopyOnWriteArrayList<InterfaceC1002360c59> LIZIZ = new CopyOnWriteArrayList<>();

    public C1001060c33(Context context) {
        this.LIZ = context;
    }

    public final C1015880cQx LIZIZ(Function1<? super C1015880cQx, Unit> compose) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        C1015880cQx c1015880cQx = new C1015880cQx(this);
        compose.invoke(c1015880cQx);
        return c1015880cQx;
    }

    public final void LIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        if (C017I.LIZ == 1) {
            C1002310c54.LIZIZ(eventName, new C1002340c57(MapsKt__MapsKt.toMutableMap(map)), this.LIZ, this.LIZIZ);
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, map, "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.ETKit", "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.ETKit", "sendEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
        }
    }
}
