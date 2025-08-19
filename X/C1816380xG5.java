package X;

import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager$showEffectGamePage$2;
import com.bytedance.android.xr.fusion.net.XrGamePrepareRequest;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.XrGameInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xG5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816380xG5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, XrGameSceneManager$showEffectGamePage$2 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrGamePrepareRequest xrGamePrepareRequest = new XrGamePrepareRequest(Long.valueOf(j), "");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPrepareGame ");
        sb.append(xrGamePrepareRequest);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrGameApiManager", StringBuilderCache.release(sb), null, 4);
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "maya/game_together/prepare_page/v1/", new ArrayList(), xrGamePrepareRequest, callback, new TypeToken<ResultData<XrGameInfo>>() { // from class: X.0xG6
        }.getType(), false, 192);
    }
}
