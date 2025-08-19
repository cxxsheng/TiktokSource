package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.077Q, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C077Q {
    @JvmStatic
    public static final boolean LJ() {
        if (C077Y.LIZ.getValue().LIZIZ() == 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final PluginProperty<Boolean> LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_enter_ren_qi_bao_entry_");
        sb.append(key);
        return new PluginProperty<>(StringBuilderCache.release(sb), Boolean.FALSE);
    }

    @JvmStatic
    public static final boolean LIZJ(DataCenter dataCenter) {
        Boolean bool;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null && bool.booleanValue()) {
            if (LIZ(dataCenter)) {
                return true;
            }
        } else if (LIZIZ(dataCenter)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(DataCenter dataCenter) {
        InterfaceC18531077m interfaceC18531077m;
        if (dataCenter == null || (interfaceC18531077m = (InterfaceC18531077m) dataCenter.get("data_room", (String) null)) == null) {
            return false;
        }
        C077Y c077y = C077Y.LIZ;
        if (!c077y.getValue().LIZ()) {
            return false;
        }
        if ((!interfaceC18531077m.isDouPlusPromotion() && !DouPlusUtil.LIZIZ(dataCenter).hasDouPlusEntry) || c077y.getValue().LIZJ() == 3 || c077y.getValue().LIZJ() == 4) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(DataCenter dataCenter) {
        IRoom iRoom;
        boolean z;
        IBaseUser owner;
        if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) == null) {
            return false;
        }
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
        if (iLiveDouPlusService != null && iLiveDouPlusService.isNeedDouPlusEntry()) {
            z = true;
        } else {
            z = false;
        }
        C077Y c077y = C077Y.LIZ;
        if (!c077y.getValue().LIZ() || (((owner = iRoom.getOwner()) != null && owner.getSecret() == 1) || ((iRoom.getRoomAuthStatus() != null && !iRoom.getRoomAuthStatus().isEnableDouPlus()) || !z || c077y.getValue().LIZJ() == 3 || c077y.getValue().LIZJ() == 4))) {
            return false;
        }
        return true;
    }
}
