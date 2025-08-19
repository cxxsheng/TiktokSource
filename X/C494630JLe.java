package X;

import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgService;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0JLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494630JLe {
    public final BdpAppContext LIZ;
    public ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> LIZIZ;
    public final ArrayMap<String, String> LIZJ = new ArrayMap<>();
    public final SubscribeMsgService LIZLLL;

    public C494630JLe(BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
        this.LIZLLL = (SubscribeMsgService) bdpAppContext.getService(SubscribeMsgService.class);
    }

    public static String LIZIZ(Map map) {
        StringBuilder sb = new StringBuilder();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public final void LIZJ(List<C0JBW> list) {
        SubscribeMsgService subscribeMsgService;
        C0JJ3 hostClientUserInfo = ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo();
        if (hostClientUserInfo != null && hostClientUserInfo.LJFF && (subscribeMsgService = this.LIZLLL) != null) {
            subscribeMsgService.reportSubscriptions(list, new InterfaceC492240JBz() { // from class: X.0JLk
                @Override // X.InterfaceC492240JBz
                public void onInternalError(String str) {
                    AppBrandLogger.i("SubscribeMessageProcessor", "onInternalError", str);
                    ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener = this.LIZ.LIZIZ;
                    if (extendDataFetchListener != null) {
                        extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError(str));
                    }
                }

                @Override // X.InterfaceC492240JBz
                public final void onSuccess(ArrayMap<String, String> arrayMap) {
                    if (!arrayMap.isEmpty()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_putAll((ArrayMap) this.LIZ.LIZJ, (ArrayMap) arrayMap);
                    }
                    C494630JLe c494630JLe = this.LIZ;
                    ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener = c494630JLe.LIZIZ;
                    if (extendDataFetchListener != null) {
                        extendDataFetchListener.onCompleted(ExtendDataFetchResult.createOK(c494630JLe.LIZJ));
                    }
                }

                @Override // X.InterfaceC492240JBz
                public void LIZJ(String str) {
                    AppBrandLogger.i("SubscribeMessageProcessor", "onNetworkError", str);
                    ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener = this.LIZ.LIZIZ;
                    if (extendDataFetchListener != null) {
                        extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) SubscribeMsgError.NETWORK_ERROR, str));
                    }
                }

                @Override // X.InterfaceC492240JBz
                public void LIZIZ(SubscribeMsgError subscribeMsgError, String str) {
                    AppBrandLogger.i("SubscribeMessageProcessor", "onServerError", str);
                    ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener = this.LIZ.LIZIZ;
                    if (extendDataFetchListener != null) {
                        extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) subscribeMsgError, str));
                    }
                }
            });
        }
    }

    public static String LIZ(Map map) {
        StringBuilder sb = new StringBuilder();
        for (String str : map.keySet()) {
            if (((Boolean) map.get(str)).booleanValue()) {
                sb.append(str);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }
}
