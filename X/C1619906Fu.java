package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1619906Fu {
    public static boolean LIZ(C1567305y8 layerContext) {
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        Map<String, C04QR> mapDc;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        RoomContext roomContextLIZIZ = layerContext.LIZIZ();
        if (roomContextLIZIZ != null && (interfaceC1162704ZyIl1 = roomContextLIZIZ.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && (mapDc = value.dc(null)) != null && mapDc.get("external_left_back") != null) {
            return true;
        }
        return false;
    }
}
