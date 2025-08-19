package X;

import android.util.LongSparseArray;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.HashMap;

/* renamed from: X.0BCM, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0BCM {
    public static final PluginProperty<C0B4O> LIZ = new PluginProperty<>("live_anchor_group_purchase_tip_cache", new C0B4O());
    public static final PluginProperty<HashMap<String, Boolean>> LIZIZ;
    public static final PluginProperty<Boolean> LIZJ;
    public static final PluginProperty<Boolean> LIZLLL;
    public static final PluginProperty<Boolean> LJ;
    public static final PluginProperty<Integer> LJFF;

    static {
        new PluginProperty("live_anchor_has_vip_cache", new LongSparseArray());
        LIZIZ = new PluginProperty<>("live_anchor_has_vip_cache_v2", new HashMap());
        Boolean bool = Boolean.FALSE;
        LIZJ = new PluginProperty<>("gift_exhibition_entry_is_clicked", bool);
        LIZLLL = new PluginProperty<>("live_ec_flash_red_dot_click_ever", bool);
        LJ = new PluginProperty<>("live_clear_screen_optimize", bool);
        LJFF = new PluginProperty<>("live_profile_dynamic_sweep_anim_count", 0);
    }
}
