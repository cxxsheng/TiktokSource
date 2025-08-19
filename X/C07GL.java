package X;

import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07GL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07GL {
    public static final /* synthetic */ C07GL LIZ = new C07GL();

    @JvmStatic
    public static C07GC LIZ(DataCenter dataCenter) {
        C07GC c07gc;
        C0CIP roomInteractivityService;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        Object objLIZLLL = null;
        if (iRoomContextService != null && (roomInteractivityService = iRoomContextService.getRoomInteractivityService(dataCenter, 0L)) != null) {
            objLIZLLL = roomInteractivityService.LIZLLL();
        }
        if (!(objLIZLLL instanceof C07GC) || (c07gc = (C07GC) objLIZLLL) == null) {
            return new C07GC() { // from class: X.07GK
                @Override // X.C07GC
                public final C1873007Fd Rh0(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return null;
                }

                @Override // X.C07GC
                public final Property<C1873007Fd> dB(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return null;
                }

                @Override // X.C07GC
                public final void fI0(String key, C07GD rule) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(rule, "rule");
                }

                @Override // X.C07GC
                public final C1873007Fd sW0(String key, C07GF config) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(config, "config");
                    return null;
                }

                @Override // X.C07GC
                public final C07GI Oc1(String key, C07GG rule) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(rule, "rule");
                    return new C07GI();
                }
            };
        }
        return c07gc;
    }
}
