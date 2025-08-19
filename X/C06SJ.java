package X;

import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.official.sendpacket.DouyinSendPacketService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.06SJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06SJ extends LiveRecyclableWidget {
    public Disposable a;
    public Room b;
    public String c;
    public boolean d;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        this.b = null;
        this.d = false;
        Disposable disposable = this.a;
        if (disposable != null && !disposable.isDisposed()) {
            this.a.dispose();
        }
    }

    public void onEvent(LiveLoginEvent liveLoginEvent) {
        IBaseUser iBaseUser;
        if (liveLoginEvent != null && (iBaseUser = liveLoginEvent.LIZ) != null && liveLoginEvent.success && this.d) {
            String strValueOf = String.valueOf(iBaseUser.getIdString());
            PluginProperty<Set<String>> pluginProperty = LivePluginProperties.STAR_ROOM_OPEN_RED_PACKET_UIDS;
            Set<String> setLIZ = pluginProperty.LIZ();
            setLIZ.add(strValueOf);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, setLIZ);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws JSONException {
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && dataCenter.get("data_room", (String) null) != null) {
            this.b = (Room) this.dataCenter.get("data_room", (String) null);
            this.a = RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS91S0100000_3(this, 645));
            Set<String> setLIZ = LivePluginProperties.STAR_ROOM_OPEN_RED_PACKET_ROOM.LIZ();
            String strValueOf = String.valueOf(this.b.getId());
            if (!setLIZ.contains(strValueOf)) {
                PluginProperty<Set<String>> pluginProperty = LivePluginProperties.STAR_ROOM_OPEN_RED_PACKET_UIDS;
                HashSet hashSet = new HashSet();
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, hashSet);
            }
            if (((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
                if (TTLiveSDKContext.getHostService() != null && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ() != null) {
                    if (LivePluginProperties.STAR_ROOM_OPEN_RED_PACKET_UIDS.LIZ().contains(String.valueOf(((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr()))) {
                        JSONObject jSONObject = new JSONObject();
                        BaseMonitor.LJIIL(jSONObject, "openStatus", 2);
                        C936910aNa.LJIIIIZZ("ttlive_cny_meet_packet_all", 1, jSONObject);
                        return;
                    }
                }
                C1713006gX.LIZLLL().getClass();
                ((InterfaceC918970Zue) ((DouyinSendPacketService) LiveClient.get().getService(DouyinSendPacketService.class)).queryRedPacket(this.b.getId(), "D10001").filter(new Predicate() { // from class: X.06SI
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.reactivex.functions.Predicate
                    public final boolean test(Object obj) throws JSONException {
                        T t2;
                        T t3;
                        String str;
                        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                        JSONObject jSONObject2 = new JSONObject();
                        if (c1430760nE7 != null && (t3 = c1430760nE7.data) != 0) {
                            if (((C06SH) t3).LIZ) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            BaseMonitor.LJIILJJIL(jSONObject2, "openStatus", str);
                            ALogger.d("ttlive_cny_meet_red_packet_response", ((C06SH) c1430760nE7.data).toString());
                        } else {
                            BaseMonitor.LJIILJJIL(jSONObject2, "data", "null");
                            ALogger.d("ttlive_cny_meet_red_packet_response", "null");
                        }
                        C936910aNa.LJIIIIZZ("ttlive_cny_udpate_all", 0, jSONObject2);
                        if (c1430760nE7 == null || (t2 = c1430760nE7.data) == 0 || !((C06SH) t2).LIZ) {
                            return false;
                        }
                        return true;
                    }
                }).flatMap(new AFunctionS439S0100000_3(this, 41)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZJ(new AConsumerS91S0100000_3(this, 643), new AConsumerS91S0100000_3(this, 644));
                return;
            }
            if (setLIZ.contains(strValueOf)) {
                JSONObject jSONObject2 = new JSONObject();
                BaseMonitor.LJIIL(jSONObject2, "openStatus", 2);
                C936910aNa.LJIIIIZZ("ttlive_cny_meet_packet_all", 1, jSONObject2);
                return;
            }
            ((InterfaceC918970Zue) Observable.timer(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS91S0100000_3(this, 642));
        }
    }

    public final void Ig(String str, boolean z) {
        boolean z2 = true;
        if (!new SSettingKey<Boolean>() { // from class: X.06SK
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            BaseWebDialogFragment baseWebDialogFragmentBuild = ((IBrowserService) ServiceManager.getService(IBrowserService.class)).buildWebDialog(str).setWidth(206).setHeight(LivePhotoEditExperiments.DEFAULT).setRadius(0).setMargin(0).setBackground(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent)).setGravity(17).setCanceledOnTouchOutside(false).build();
            if (this.context instanceof FragmentActivity) {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIIL(jSONObject, "openStatus", 1);
                BaseMonitor.LJIILJJIL(jSONObject, "local", String.valueOf(z));
                C936910aNa.LJIIIIZZ("ttlive_cny_meet_packet_all", 0, jSONObject);
                LiveDialogFragment.show((FragmentActivity) this.context, baseWebDialogFragmentBuild);
            }
            this.d = true;
        } else if (this.context instanceof FragmentActivity) {
            JSONObject jSONObject2 = new JSONObject();
            BaseMonitor.LJIIL(jSONObject2, "openStatus", 1);
            BaseMonitor.LJIILJJIL(jSONObject2, "local", String.valueOf(z));
            C936910aNa.LJIIIIZZ("ttlive_cny_meet_packet_all", 0, jSONObject2);
            if (((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).showHybridDialog(this.context, AnnieHelper.createH5SchemeBuilderByUrl(str).appendQueryParameter("width", "206").appendQueryParameter("height", "500").appendQueryParameter("radius", "0").appendQueryParameter("margin", "0").appendQueryParameter("gravity", "other").appendQueryParameter("type", "popup").appendQueryParameter("mask_click_disable", ProfileManager.VERSION).build(), null) == null) {
                z2 = false;
            }
            this.d = z2;
        }
        if (((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin() && TTLiveSDKContext.getHostService() != null && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ() != null) {
            String strValueOf = String.valueOf(((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUserIdStr());
            PluginProperty<Set<String>> pluginProperty = LivePluginProperties.STAR_ROOM_OPEN_RED_PACKET_UIDS;
            Set<String> setLIZ = pluginProperty.LIZ();
            setLIZ.add(strValueOf);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, setLIZ);
        }
        PluginProperty<Set<String>> pluginProperty2 = LivePluginProperties.STAR_ROOM_OPEN_RED_PACKET_ROOM;
        Set<String> setLIZ2 = pluginProperty2.LIZ();
        setLIZ2.add(String.valueOf(this.b.getId()));
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, setLIZ2);
    }
}
