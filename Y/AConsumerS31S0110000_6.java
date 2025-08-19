package Y;

import X.AbstractC19783912Ly;
import X.C0B40;
import X.C0BSU;
import X.C0C07;
import X.C274780Aj3;
import X.C283190Awc;
import X.C286310B3y;
import X.C286320B3z;
import X.C289910BHu;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interact.audience.fragment.InteractAudienceSettingFragment;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public class AConsumerS31S0110000_6 implements Consumer {
    public final int $t;
    public Object l0;
    public boolean z1;

    public static final void accept$4(AConsumerS31S0110000_6 aConsumerS31S0110000_6, Object obj) {
        ((InteractAudienceSettingFragment) aConsumerS31S0110000_6.l0).lambda$onCreate$1(aConsumerS31S0110000_6.z1, (AbstractC19783912Ly) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
        }
    }

    public static final void accept$5(AConsumerS31S0110000_6 aConsumerS31S0110000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoTalk update_setting ");
        sb.append(((Ref.ObjectRef) aConsumerS31S0110000_6.l0).element);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJ;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS31S0110000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$6(AConsumerS31S0110000_6 aConsumerS31S0110000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoTalk update_setting ");
        sb.append(((Ref.ObjectRef) aConsumerS31S0110000_6.l0).element);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJIJIL;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS31S0110000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        RxBus.LIZJ().LIZ(new C283190Awc(aConsumerS31S0110000_6.z1));
    }

    public static final void accept$0(AConsumerS31S0110000_6 aConsumerS31S0110000_6, Object obj) {
        C286310B3y c286310B3y = (C286310B3y) aConsumerS31S0110000_6.l0;
        boolean z = aConsumerS31S0110000_6.z1;
        Throwable th = (Throwable) obj;
        c286310B3y.getClass();
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
            c286310B3y.a.l.setChecked(!z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(apiServerException.getErrorCode());
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        ALogger.e("ttlive_link", th.getMessage());
    }

    public static final void accept$1(AConsumerS31S0110000_6 aConsumerS31S0110000_6, Object obj) {
        C286320B3z c286320B3z = (C286320B3z) aConsumerS31S0110000_6.l0;
        boolean z = aConsumerS31S0110000_6.z1;
        Throwable th = (Throwable) obj;
        c286320B3z.getClass();
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
            c286320B3z.a.k.setChecked(!z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(apiServerException.getErrorCode());
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        ALogger.e("ttlive_link", th.getMessage());
    }

    public static final void accept$2(AConsumerS31S0110000_6 aConsumerS31S0110000_6, Object obj) {
        C0B40 c0b40 = (C0B40) aConsumerS31S0110000_6.l0;
        boolean z = aConsumerS31S0110000_6.z1;
        Throwable th = (Throwable) obj;
        c0b40.getClass();
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
            c0b40.a.f1395m.setChecked(!z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(apiServerException.getErrorCode());
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        ALogger.e("ttlive_link", th.getMessage());
    }

    public static final void accept$3(AConsumerS31S0110000_6 aConsumerS31S0110000_6, Object obj) {
        String str;
        String str2;
        C0BSU c0bsu = (C0BSU) aConsumerS31S0110000_6.l0;
        boolean z = aConsumerS31S0110000_6.z1;
        c0bsu.getClass();
        PluginProperty<Boolean> pluginProperty = C0C07.LJLJJI;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        HashMap map = new HashMap();
        IRoom iRoom = c0bsu.f;
        if (iRoom != null) {
            map.put("anchor_id", String.valueOf(iRoom.getAnchorId()));
            map.put("room_id", String.valueOf(c0bsu.f.getId()));
        }
        map.put("send_gift_scene", ((IInteractService) ServiceManager.getService(IInteractService.class)).changeMode2String(2));
        if (c0bsu.K) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("room_orientation", str);
        if (z) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        map.put("gift_guest_switch_type", str2);
        MiddlewareLiveLogger.inst().sendLog("gift_guest_switch", map, C274780Aj3.class, IRoom.class);
    }

    public AConsumerS31S0110000_6(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
