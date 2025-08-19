package X;

import com.ss.android.ugc.aweme.base.common.ServiceCache;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912920Zkt<T> {
    public static final C912920Zkt<Integer> LIZJ;
    public static final C912920Zkt<Boolean> LIZLLL;
    public static final C912920Zkt<Integer> LJ;
    public static final C912920Zkt<Boolean> LJFF;
    public static final C912920Zkt<Boolean> LJI;
    public static final C912920Zkt<Boolean> LJII;
    public static final C912920Zkt<Boolean> LJIIIIZZ;
    public final String LIZ;
    public final T LIZIZ;

    public final T LIZ() {
        T t2;
        String key = this.LIZ;
        T defaultValue = this.LIZIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        C912940Zkv.LIZ();
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && (t2 = (T) interfaceC925600a5L.getLiveSettingValue(key, defaultValue)) != null) {
            return t2;
        }
        return defaultValue;
    }

    static {
        Boolean bool = Boolean.TRUE;
        new C912920Zkt("live_acquaintance_finish_when_abnormal_restart", bool);
        LIZJ = new C912920Zkt<>("live_video_layout_optimize_value", 124);
        Boolean bool2 = Boolean.FALSE;
        new C912920Zkt("live_enable_adjust_full_display", bool2);
        new C912920Zkt("live_enable_same_style_face_sticker", bool2);
        new C912920Zkt("live_enable_face_sticker_guide", bool2);
        LIZLLL = new C912920Zkt<>("live_preview_smooth", bool);
        new C912920Zkt("live_pc_anchor_interact_video_margin_top", Float.valueOf(0.175f));
        new C912920Zkt("live_purchase_optimized_schema", "");
        new C912920Zkt("live_enable_open_video_schema", bool);
        LJ = new C912920Zkt<>("live_friend_room_preview_type", 0);
        LJFF = new C912920Zkt<>("live_compound_scene_fix", bool);
        LJI = new C912920Zkt<>("live_anchor_guide_dirty_camera_detect_config", bool2);
        LJII = new C912920Zkt<>("live_preview_report_roominfo_to_slardar", bool);
        LJIIIIZZ = new C912920Zkt<>("live_broadcast_npth_crash_collect", bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C912920Zkt(String key, Object defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        this.LIZ = key;
        this.LIZIZ = defaultValue;
    }
}
