package X;

import android.content.Context;
import com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo;
import com.bytedance.android.ec.common.api.IBottomRightCardManager;
import com.bytedance.android.ec.common.api.IGetExplainPromotion;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0OIV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OIV {
    public static final /* synthetic */ int LIZ = 0;

    public static IBottomRightCardManager LIZ(Context context, ILiveRoomInfo iLiveRoomInfo, IGetExplainPromotion getExplainPromotion) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getExplainPromotion, "getExplainPromotion");
        try {
            ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
            if (iLiveCommerceService != null) {
                BaseParams baseParams = BaseParams.INSTANCE;
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(LiveRoomParams.class);
                String strRoomId = iLiveRoomInfo.roomId();
                String str = "";
                if (strRoomId == null) {
                    strRoomId = "";
                }
                String strBroadcastId = iLiveRoomInfo.broadcastId();
                if (strBroadcastId == null) {
                    strBroadcastId = "";
                }
                String strBroadcastSecId = iLiveRoomInfo.broadcastSecId();
                if (strBroadcastSecId != null) {
                    str = strBroadcastSecId;
                }
                return iLiveCommerceService.getBottomRightCardManager(context, iLiveRoomInfo, (LiveRoomParams) baseParams.buildParams(orCreateKotlinClass, new LiveRoomParams.Factory(strRoomId, strBroadcastId, str, "1001", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap())), 1, getExplainPromotion, new IBottomRightCardBtmInfo() { // from class: X.0OIW
                    @Override // com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo
                    public final String get3DBtm() {
                        return "a1.b6269.c73952.d636231";
                    }

                    @Override // com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo
                    public final String getButtonBtm() {
                        return "a1.b6269.c73952.d2119";
                    }

                    @Override // com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo
                    public final String getItemBtm() {
                        return "a1.b6269.c73952.d8397";
                    }

                    @Override // com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo
                    public final String getMatchingBtm() {
                        return "a1.b6269.c73952.d01803";
                    }
                });
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.com.hea22.ecs65", "safgbotricarman", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }
}
