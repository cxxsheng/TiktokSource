package X;

import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.official.sendpacket.DouyinSendPacketService;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.06SC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06SC extends LiveRecyclableWidget {
    public SharedPrefHelper a;
    public Room b;
    public String c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = SharedPrefHelper.LIZJ(this.context, "live_official_send_packet");
    }

    public final void Ig(String str) {
        if (!SettingKeyUtils.LIZLLL()) {
            BaseWebDialogFragment baseWebDialogFragmentBuild = ((IBrowserService) ServiceManager.getService(IBrowserService.class)).buildWebDialog(str).setWidth(274).setHeight(LivePhotoEditExperiments.DEFAULT).setRadius(0).setMargin(0).setBackground(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent)).setGravity(17).setCanceledOnTouchOutside(false).build();
            Context context = this.context;
            if (context instanceof FragmentActivity) {
                LiveDialogFragment.show((FragmentActivity) context, baseWebDialogFragmentBuild);
            }
        } else {
            ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).showHybridDialog(this.context, AnnieHelper.createH5SchemeBuilderByUrl(str).appendQueryParameter("type", "popup").appendQueryParameter("width", "274").appendQueryParameter("height", "500").appendQueryParameter("radius", "0").appendQueryParameter("margin", "0").appendQueryParameter("gravity", "center").appendQueryParameter("mask_click_disable", ProfileManager.VERSION).build(), null);
        }
        if (((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin() && TTLiveSDKContext.getHostService() != null && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ() != null) {
            this.a.LJIIJ(Boolean.TRUE, String.valueOf(((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr()));
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.HAS_SHOWN_SEND_RED_PACKET;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && dataCenter.get("data_room", (String) null) != null) {
            if (((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
                if (TTLiveSDKContext.getHostService() != null && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ() != null) {
                    if (this.a.LIZ.contains(String.valueOf(((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr()))) {
                        return;
                    }
                }
            } else if (LivePluginProperties.HAS_SHOWN_SEND_RED_PACKET.LIZ().booleanValue()) {
                return;
            } else {
                ((InterfaceC918970Zue) Observable.timer(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS91S0100000_3(this, 538));
            }
            this.b = (Room) this.dataCenter.get("data_room", (String) null);
            C1713006gX.LIZLLL().getClass();
            ((InterfaceC918970Zue) ((DouyinSendPacketService) LiveClient.get().getService(DouyinSendPacketService.class)).queryRedPacket(this.b.getId(), "D10001").filter(new Predicate() { // from class: X.06SG
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) throws JSONException {
                    T t2;
                    T t3;
                    String str;
                    C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                    JSONObject jSONObject = new JSONObject();
                    if (c1430760nE7 != null && (t3 = c1430760nE7.data) != 0) {
                        if (((C06SH) t3).LIZ) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        BaseMonitor.LJIILJJIL(jSONObject, "openStatus", str);
                    } else {
                        BaseMonitor.LJIILJJIL(jSONObject, "data", "null");
                    }
                    C936910aNa.LJIIIIZZ("ttlive_dtask_send_packet", 0, jSONObject);
                    if (c1430760nE7 == null || (t2 = c1430760nE7.data) == 0 || !((C06SH) t2).LIZ) {
                        return false;
                    }
                    return true;
                }
            }).flatMap(new AFunctionS439S0100000_3(this, 36)).filter(new Predicate() { // from class: X.06SD
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    return ((C06SE) obj).LIZIZ;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZJ(new AConsumerS91S0100000_3(this, 539), new AConsumerS174S0000000_3(27));
        }
    }
}
