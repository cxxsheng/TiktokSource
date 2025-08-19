package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.im.ConsultInfo;
import com.bytedance.android.livesdkapi.depend.model.live.im.IMIndustryServiceInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;

/* renamed from: X.0sCA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621750sCA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DataCenter dataCenter) {
        boolean z;
        String str;
        Room room;
        IMIndustryServiceInfo iMIndustryServiceInfo;
        ConsultInfo consultInfo;
        HashMap map = new HashMap();
        if (dataCenter != null && DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "anchor";
        } else if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (iMIndustryServiceInfo = room.imIndustryServiceInfo) != null && (consultInfo = iMIndustryServiceInfo.consultInfo) != null && consultInfo.roles == 2) {
            str = "manager";
        } else {
            str = "audience";
        }
        map.put("user_role", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_im_entrance_click", new HashMap(), C274780Aj3.class, Room.class);
    }

    public static void LIZIZ(DataCenter dataCenter) {
        boolean z;
        String str;
        Room room;
        IMIndustryServiceInfo iMIndustryServiceInfo;
        ConsultInfo consultInfo;
        HashMap map = new HashMap();
        if (dataCenter != null && DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "anchor";
        } else if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (iMIndustryServiceInfo = room.imIndustryServiceInfo) != null && (consultInfo = iMIndustryServiceInfo.consultInfo) != null && consultInfo.roles == 2) {
            str = "manager";
        } else {
            str = "audience";
        }
        map.put("user_role", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_im_entrance_show", new HashMap(), C274780Aj3.class, Room.class);
    }
}
