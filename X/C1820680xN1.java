package X;

import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.business.XrGameSceneModel;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.XrGameInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrGameInfoNotify;
import com.bytedance.android.xrsdk.api.ApiServiceProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xN1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820680xN1 {
    public static final int LIZ;
    public static final int LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
    static {
        int iIntValue;
        if (ApiServiceProxy.LIZ().isBOEEnable()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = 20158;
            }
            iIntValue = ((Number) callScope.getCallResult().value).intValue();
        } else {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = 20200;
            }
            iIntValue = ((Number) callScope2.getCallResult().value).intValue();
        }
        LIZ = iIntValue;
        LIZIZ = 1;
    }

    public static void LIZ(String receiveContentStr, String sequenceId) {
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        Long lValueOf;
        XrGameInfo gameInfo;
        XrGameSceneManager xrGameSceneManagerLJIJJLI2;
        XrGameSceneManager xrGameSceneManagerLJIJJLI3;
        Intrinsics.checkNotNullParameter(receiveContentStr, "receiveContentStr");
        Intrinsics.checkNotNullParameter(sequenceId, "sequenceId");
        XrGameInfoNotify xrGameInfoNotify = (XrGameInfoNotify) GsonProtectorUtils.fromJson(new Gson(), receiveContentStr, XrGameInfoNotify.class);
        long type = xrGameInfoNotify.getType();
        if (type == 1) {
            XrGameInfo xrGameInfo = (XrGameInfo) GsonUtil.fromJson(xrGameInfoNotify.getData(), XrGameInfo.class);
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(String.valueOf(xrGameInfo.getRoom_id()));
            if (xrRoomInfoLIZJ != null && (xrGameSceneManagerLJIJJLI3 = xrRoomInfoLIZJ.LJIJJLI()) != null) {
                Intrinsics.checkNotNull(xrGameInfo);
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrGameSceneManager_xrgame", "handleGameInfoUpdate", 1);
                xrGameSceneManagerLJIJJLI3.LJJ(xrGameInfo);
                return;
            }
            return;
        }
        if (type == 2) {
            XrGameInfo xrGameInfo2 = (XrGameInfo) GsonUtil.fromJson(xrGameInfoNotify.getData(), XrGameInfo.class);
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap2 = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ2 = C1817110xHG.LIZJ(String.valueOf(xrGameInfo2.getRoom_id()));
            if (xrRoomInfoLIZJ2 == null || (xrGameSceneManagerLJIJJLI2 = xrRoomInfoLIZJ2.LJIJJLI()) == null) {
                return;
            }
            Intrinsics.checkNotNull(xrGameInfo2);
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrGameSceneManager_xrgame", "handleGameInfoChange", 1);
            xrGameSceneManagerLJIJJLI2.LJJ(xrGameInfo2);
            return;
        }
        if (type != 3) {
            return;
        }
        XrGameInfo xrGameInfo3 = (XrGameInfo) GsonUtil.fromJson(xrGameInfoNotify.getData(), XrGameInfo.class);
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap3 = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ3 = C1817110xHG.LIZJ(String.valueOf(xrGameInfo3.getRoom_id()));
        if (xrRoomInfoLIZJ3 == null || (xrGameSceneManagerLJIJJLI = xrRoomInfoLIZJ3.LJIJJLI()) == null) {
            return;
        }
        Intrinsics.checkNotNull(xrGameInfo3);
        synchronized (xrGameSceneManagerLJIJJLI) {
            XrGameSceneModel xrGameSceneModel = xrGameSceneManagerLJIJJLI.LIZIZ;
            if (xrGameSceneModel != null && (gameInfo = xrGameSceneModel.getGameInfo()) != null) {
                lValueOf = Long.valueOf(gameInfo.getGame_unique_id());
            } else {
                lValueOf = null;
            }
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleGameInfoDestroy, game_unique_id = ");
            sb.append(xrGameInfo3.getGame_unique_id());
            sb.append(", currentRoomUniqueId = ");
            sb.append(lValueOf);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameSceneManager_xrgame", StringBuilderCache.release(sb), 1);
            long game_unique_id = xrGameInfo3.getGame_unique_id();
            if (lValueOf != null && lValueOf.longValue() == game_unique_id && xrGameInfo3.getGame_unique_id() != -1) {
                XrGameSceneModel xrGameSceneModel2 = xrGameSceneManagerLJIJJLI.LIZIZ;
                if (xrGameSceneModel2 != null) {
                    xrGameSceneModel2.updateGameInfo(xrGameInfo3);
                }
                xrGameSceneManagerLJIJJLI.LJ(false, true, false, AFLambdaS394S0000000_36.get$arr$(15));
            }
        }
    }
}
