package X;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.network.CJNetworkService;
import com.bytedance.caijing.sdk.infra.base.api.network.NetWorkState;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12FW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12FW implements CJNetworkService {
    public final String a = "CJHostNetworkServiceImpl";
    public final ConcurrentHashMap<CJNetworkService.NetStateChangeListener, NetworkStateManager.NetworkStateChangeListener> b = new ConcurrentHashMap<>();

    @Override // com.bytedance.caijing.sdk.infra.base.api.network.CJNetworkService
    public final boolean isAvailable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return NetworkUtils.isNetworkAvailable(context);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.network.CJNetworkService
    public final boolean isWifi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return NetworkUtils.isWifi(context);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.network.CJNetworkService
    public final void registerNetStateChangeListener(final CJNetworkService.NetStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerNetStateChangeListener: ");
        sb.append(listener);
        aLogServiceLIZJ.i(str, StringBuilderCache.release(sb));
        NetworkStateManager.NetworkStateChangeListener networkStateChangeListener = new NetworkStateManager.NetworkStateChangeListener() { // from class: X.12FL
            @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
            public final void onChange(NetworkUtils.NetworkType networkType) {
                listener.onChange(new NetWorkState(networkType.isAvailable(), networkType.isWifi()));
            }
        };
        this.b.put(listener, networkStateChangeListener);
        NetworkStateManager.getInstance().registerChangeListener(networkStateChangeListener);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.network.CJNetworkService
    public final void unRegisterNetStateChangeListener(CJNetworkService.NetStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unRegisterNetStateChangeListener: ");
        sb.append(listener);
        aLogServiceLIZJ.i(str, StringBuilderCache.release(sb));
        NetworkStateManager.NetworkStateChangeListener networkStateChangeListenerRemove = this.b.remove(listener);
        if (networkStateChangeListenerRemove != null) {
            NetworkStateManager.getInstance().unRegisterChangeListener(networkStateChangeListenerRemove);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.network.CJNetworkService
    public final String getNetType(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(context);
        if (networkTypeFast == null) {
            i = -1;
        } else {
            i = C1A2V.LIZ[networkTypeFast.ordinal()];
        }
        switch (i) {
            case 3:
                return "mobile";
            case 4:
                return "2G";
            case 5:
            case 6:
            case 7:
                return "3G";
            case 8:
                return "4G";
            case 9:
                return "5G";
            case 10:
            case 11:
            case 12:
                return "wifi";
            default:
                return "null";
        }
    }
}
