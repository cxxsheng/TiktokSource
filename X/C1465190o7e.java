package X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.LogLevel;
import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger;
import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformLiveGameDebugManager;
import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0o7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465190o7e extends OpenPlatformBaseDebugger implements InterfaceC1465790o8c {
    public PluginType a;

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger, X.InterfaceC1298404vr
    public final PluginType getPluginType() {
        return this.a;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger, X.InterfaceC1465150o7a
    public final void releaseDebug() {
        super.releaseDebug();
        throw null;
    }

    @Override // X.InterfaceC1465790o8c
    public final void LIZIZ() {
        OpenPlatformLiveGameDebugManager openPlatformLiveGameDebugManager;
        InterfaceC1465150o7a interfaceC1465150o7aLIZLLL = LIZLLL(PluginType.LYNX);
        if ((interfaceC1465150o7aLIZLLL instanceof OpenPlatformLiveGameDebugManager) && (openPlatformLiveGameDebugManager = (OpenPlatformLiveGameDebugManager) interfaceC1465150o7aLIZLLL) != null) {
            openPlatformLiveGameDebugManager.LIZIZ();
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger, X.InterfaceC1465150o7a
    public final void stopDebug() {
        OpenPlatformBaseDebugger openPlatformBaseDebugger;
        super.stopDebug();
        InterfaceC1465150o7a interfaceC1465150o7aLIZLLL = LIZLLL(PluginType.SONIC_GAME);
        if ((interfaceC1465150o7aLIZLLL instanceof OpenPlatformLiveGameDebugManager) && (openPlatformBaseDebugger = (OpenPlatformBaseDebugger) interfaceC1465150o7aLIZLLL) != null) {
            openPlatformBaseDebugger.stopDebug();
        }
    }

    public final InterfaceC1465150o7a LIZLLL(PluginType pluginType) {
        throw null;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger
    public final void setPluginType(PluginType pluginType) {
        Intrinsics.checkNotNullParameter(pluginType, "<set-?>");
        this.a = pluginType;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger
    public final boolean onScanFail(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("扫码失败：错误码 = ");
        sb.append(i);
        ToastUtil.centerToast(StringBuilderCache.release(sb));
        return false;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger
    public final boolean onScanSuccess(final String str) {
        if (str != null && str.length() != 0) {
            PluginType.Companion.getClass();
            PluginType pluginTypeLIZ = C1431240nEt.LIZ(str);
            if (pluginTypeLIZ != null) {
                int i = C1431140nEj.LIZ[pluginTypeLIZ.ordinal()];
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        C1431240nEt c1431240nEt = PluginType.Companion;
                        throw null;
                    }
                } else {
                    C1431240nEt c1431240nEt2 = PluginType.Companion;
                    throw null;
                }
            }
            OpenPlatformMiniAppDebugger.Companion.LIZ(str, new InterfaceC1465380o7x() { // from class: X.0o7h
                @Override // X.InterfaceC1465380o7x
                public final void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    ToastUtil.centerToast("处理失败：尝试获取长链失败");
                }

                @Override // X.InterfaceC1465380o7x
                public final void onSuccess(String httpsLink) {
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(httpsLink, "httpsLink");
                    String queryParameter = Uri.parse(httpsLink).getQueryParameter("tech_type");
                    if (queryParameter != null) {
                        numValueOf = Integer.valueOf(Integer.parseInt(queryParameter));
                    } else {
                        numValueOf = null;
                    }
                    PluginType.Companion.getClass();
                    PluginType pluginTypeLIZIZ = C1431240nEt.LIZIZ(numValueOf);
                    if (pluginTypeLIZIZ != PluginType.SONIC_GAME) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("处理失败：无法处理该二维码 ");
                        sb.append(str);
                        ToastUtil.centerToast(StringBuilderCache.release(sb));
                        return;
                    }
                    this.LIZ.setPluginType(pluginTypeLIZIZ);
                    this.LIZ.getClass();
                    throw null;
                }
            });
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("处理失败：无法处理该二维码 ");
        sb.append(str);
        ToastUtil.centerToast(StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.InterfaceC1465790o8c
    public void LIZ(String log, LogLevel level) throws JSONException {
        OpenPlatformLiveGameDebugManager openPlatformLiveGameDebugManager;
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(level, "level");
        InterfaceC1465150o7a interfaceC1465150o7aLIZLLL = LIZLLL(PluginType.LYNX);
        if ((interfaceC1465150o7aLIZLLL instanceof OpenPlatformLiveGameDebugManager) && (openPlatformLiveGameDebugManager = (OpenPlatformLiveGameDebugManager) interfaceC1465150o7aLIZLLL) != null) {
            openPlatformLiveGameDebugManager.LIZ(log, level);
        }
    }

    @Override // X.InterfaceC1465790o8c
    public void LIZJ(Uri schemaInfo, Function3<? super String, ? super String, ? super String, Unit> openPanel) {
        OpenPlatformLiveGameDebugManager openPlatformLiveGameDebugManager;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(openPanel, "openPanel");
        InterfaceC1465150o7a interfaceC1465150o7aLIZLLL = LIZLLL(PluginType.LYNX);
        if ((interfaceC1465150o7aLIZLLL instanceof OpenPlatformLiveGameDebugManager) && (openPlatformLiveGameDebugManager = (OpenPlatformLiveGameDebugManager) interfaceC1465150o7aLIZLLL) != null) {
            openPlatformLiveGameDebugManager.LIZJ(schemaInfo, openPanel);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger, X.InterfaceC1465150o7a
    public final void initDebug(Context context, DataCenter dataCenter, ViewGroup containerView, InterfaceC1464760o6x gameManager, Map<String, ? extends Object> extraParams, InterfaceC1465240o7j callback) {
        String str;
        long jLongValue;
        Long l;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(gameManager, "gameManager");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.initDebug(context, dataCenter, containerView, gameManager, extraParams, callback);
        Object obj = extraParams.get(Constants.APP_ID);
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        setAppId(str);
        Object obj2 = extraParams.get("game_id");
        if ((obj2 instanceof Long) && (l = (Long) obj2) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        setGameId(jLongValue);
        DataCenterExtensionsKt.isAnchor(dataCenter, true);
        createDebugFloatBall();
        callback.onInitSuccess();
    }
}
