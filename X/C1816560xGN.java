package X;

import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.group.api.model.SimpleRoomInfo;
import com.bytedance.android.xr.xrsdk_api.model.ObserveRequest;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xGN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816560xGN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ObserveRequest request, AbstractC1816510xGI callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIIL, "/room/core/observe/v1/", new ArrayList(), request, callback, new TypeToken<ResultData<SimpleRoomInfo>>() { // from class: X.0xFr
        }.getType(), false, 192);
    }
}
