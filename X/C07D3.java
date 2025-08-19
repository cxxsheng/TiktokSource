package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07D3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07D3 {
    public static String LIZ = "6";

    public static void LIZ() {
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
        Mob.Extra extraObtain = Mob.Extra.obtain();
        extraObtain.put("entrance_type", "long_press_panel");
        extraObtain.put("target_step", ProfileManager.VERSION);
        extraObtain.put("dou_plus_medium", "long_press_panel");
        extraObtain.put("dou_plus_serving_type", "my_group");
        extraObtain.put("dou_plus_entrance_type", ProfileManager.VERSION);
        extraObtain.put("dou_plus_entrance_level", "2");
        extraObtain.put("dou_plus_referer", "long_press_panel");
        extraObtain.put("dou_plus_order_type", "live");
        extraObtain.put("dou_plus_entrance_seq", LIZ);
        iLiveDouPlusService.logEvent(false, "click_dou_plus", "", extraObtain.map());
    }

    public static void LIZIZ(int i) {
        LIZ = String.valueOf(i);
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
        Mob.Extra extraObtain = Mob.Extra.obtain();
        extraObtain.put("entrance_type", "long_press_panel");
        extraObtain.put("target_step", ProfileManager.VERSION);
        extraObtain.put("dou_plus_medium", "long_press_panel");
        extraObtain.put("dou_plus_serving_type", "my_group");
        extraObtain.put("dou_plus_entrance_type", ProfileManager.VERSION);
        extraObtain.put("dou_plus_entrance_level", "2");
        extraObtain.put("dou_plus_referer", "long_press_panel");
        extraObtain.put("dou_plus_order_type", "live");
        extraObtain.put("dou_plus_entrance_seq", String.valueOf(i));
        iLiveDouPlusService.logEvent(false, "show_dou_plus", "", extraObtain.map());
    }

    public static void LIZJ(long j, final Context context, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return;
        }
        ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).showDouPlusLiveEntry(str, j, "long_press_panel", new InterfaceC1698806eF() { // from class: X.07D2
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                DouPlusEntry douPlusEntry = (DouPlusEntry) obj;
                if (douPlusEntry != null) {
                    String str2 = str;
                    Context context2 = context;
                    HashMap map = new HashMap();
                    map.put("is_live", "0");
                    map.put("sec_anchor_id", str2);
                    map.put(Scene.SCENE_SERVICE, "dou_plus");
                    Uri.Builder builderBuildUpon = Uri.parse(douPlusEntry.douPlusEntry).buildUpon();
                    builderBuildUpon.appendQueryParameter("dou_plus_source", "douyin").appendQueryParameter("dou_plus_sub_source", "origin_entrance").appendQueryParameter("dou_plus_medium", "long_press_panel").appendQueryParameter("dou_plus_serving_type", "other_group").appendQueryParameter("dou_plus_entrance_type", ProfileManager.VERSION).appendQueryParameter("dou_plus_entrance_level", "2").appendQueryParameter("dou_plus_referer", "long_press_panel").appendQueryParameter("dou_plus_order_type", "live").appendQueryParameter("target_step", ProfileManager.VERSION);
                    ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                    if (iLiveDouPlusService != null) {
                        iLiveDouPlusService.showDouPlusDialog(context2, map, builderBuildUpon.toString(), null);
                    }
                }
            }
        });
    }
}
