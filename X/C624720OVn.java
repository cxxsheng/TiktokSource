package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.PopRoomInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.shopping.api.address.AddressUtil;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624720OVn {
    public static final C624720OVn LIZ = new C624720OVn();

    public final synchronized void LIZIZ(long j, String str, String str2) {
        ControllerCenter.LIZJ(str, str2).LJJIJIIJIL().LJJIJLIJ(j);
    }

    public final synchronized void LIZ(String str, String str2, ECCurrentPromotion eCCurrentPromotion) {
        String addressType;
        String receiveAddressId;
        if (eCCurrentPromotion == null) {
            return;
        }
        if (eCCurrentPromotion.statusCode == 0) {
            PopRoomInfo popRoomInfo = eCCurrentPromotion.roomInfo;
            if (popRoomInfo != null) {
                LIZ.LIZIZ(popRoomInfo.getVirtualRoomId(), str, str2);
            }
            PopRoomInfo popRoomInfo2 = eCCurrentPromotion.roomInfo;
            String addressStrategy = null;
            if (popRoomInfo2 != null) {
                addressType = popRoomInfo2.getAddressType();
            } else {
                addressType = null;
            }
            PopRoomInfo popRoomInfo3 = eCCurrentPromotion.roomInfo;
            if (popRoomInfo3 != null) {
                receiveAddressId = popRoomInfo3.getReceiveAddressId();
            } else {
                receiveAddressId = null;
            }
            PopRoomInfo popRoomInfo4 = eCCurrentPromotion.roomInfo;
            if (popRoomInfo4 != null) {
                addressStrategy = popRoomInfo4.getAddressStrategy();
            }
            LIZJ(receiveAddressId, addressType, addressStrategy);
        }
    }

    public static void LIZJ(String str, String str2, String str3) throws JSONException, NumberFormatException {
        int i;
        if (str != null && str.length() != 0) {
            if (str2 != null) {
                try {
                    i = Integer.parseInt(str2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.ecn5", "paint3", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            } else {
                i = -1;
            }
            JSONObject jSONObjectBuildAddress = AddressUtil.INSTANCE.buildAddress(str, i, str3);
            IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
            if (iAddressService != null) {
                iAddressService.setAddress(jSONObjectBuildAddress, 1, true, null, null);
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveAddress");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveAddressInfo: addr=");
            sb.append(jSONObjectBuildAddress);
            eCLoggerTag.d(StringBuilderCache.release(sb));
        }
    }
}
