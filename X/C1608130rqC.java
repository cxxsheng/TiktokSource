package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608130rqC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, Map map) {
        Map<String, String> map2;
        InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
        if (map != null) {
            map2 = MapsKt__MapsKt.toMap(map);
        } else {
            map2 = null;
        }
        interfaceC18484075rLJIIJJI.sendLog(str, map2, IRoom.class);
    }

    public static void LIZ(C268590AXu msg, int i, String photoType) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(photoType, "photoType");
        LIZIZ("livesdk_vs_photo_save", AnonymousClass0701.LJIIJ().LIZ(msg, i, photoType));
    }
}
