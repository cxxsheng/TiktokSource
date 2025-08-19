package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.07B0, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07B0 {
    public static final PluginProperty<Long> LIZ = new PluginProperty<>("gift_cycle_release_id", -1L);
    public static final PluginProperty<Long> LIZIZ = new PluginProperty<>("gift_cycle_release_gift_id", -1L);
    public static final PluginProperty<ImageModel> LIZJ = new PluginProperty<>("gift_cycle_release_image", new ImageModel());
    public static final PluginProperty<List<Long>> LIZLLL = new PluginProperty<>("gift_cycle_release_gift_ids", new ArrayList());
    public static final PluginProperty<Long> LJ = new PluginProperty<>("gift_cycle_release_time", -1L);
}
