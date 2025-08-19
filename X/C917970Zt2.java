package X;

import com.bytedance.android.live.commonui.LIVE_AI_HAR;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.config.LiveFeatureConfig;
import com.bytedance.android.live.feature.config.LivePostClientSequenceConfig;
import com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig;
import com.bytedance.android.livesdkapi.model.CommunityFoldFixConfig;
import java.lang.reflect.Type;

/* renamed from: X.0Zt2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917970Zt2 {
    public static final SettingKey<LiveFeatureConfig> LIZ;
    public static final SettingKey<CommunityFoldFixConfig> LIZIZ;
    public static final SettingKey<Boolean> LIZJ;
    public static final SettingKey<Boolean> LIZLLL;
    public static final SettingKey<Integer> LJ;
    public static final SettingKey<Integer> LJFF;
    public static final LIVE_AI_HAR LJI;
    public static final SettingKey<LivePostClientSequenceConfig> LJII;
    public static final SettingKey<C908550Zdq> LJIIIIZZ;
    public static final SettingKey<LiveAiAsrConfig> LJIIIZ;
    public static final SettingKey<Boolean> LJIIJ;
    public static final SettingKey<Boolean> LJIIJJI;
    public static final SettingKey<Integer> LJIIL;

    public static final SettingKey<LiveAiAsrConfig> LIZ() {
        return LJIIIZ;
    }

    static {
        C917990Zt4 c917990Zt4 = new C917990Zt4();
        c917990Zt4.LIZ = "a_test";
        c917990Zt4.LIZJ = null;
        c917990Zt4.LIZIZ = "测试";
        c917990Zt4.LJFF = true;
        c917990Zt4.LJ = false;
        c917990Zt4.LIZLLL = String.class;
        new SettingKey("a_test", "测试", (Object) null, (Type) String.class, true, false, c917990Zt4.LJI);
        LIZ = LiveSettingKeys.LIVE_FEATURE_CONFIG;
        LIZIZ = LiveSettingKeys.LIVE_COMMUNITY_FOLD_FIX_CONFIG;
        LIZJ = LiveInfraSettingKeys.LIVE_CLEAR_SCREEN_WIDGET_GONE_OPTIMIZE;
        LIZLLL = LiveInfraSettingKeys.LIVE_CLEAR_SCREEN_WIDGET_GONE_OPTIMIZE_SWITCHER;
        LJ = LiveInfraSettingKeys.TOOLBAR_ITEM_SORT_SEQ_LIST;
        LJFF = LiveInfraSettingKeys.LIVE_ANIMATOR_DEGRADE_FPS_OPT;
        LJI = LIVE_AI_HAR.INSTANCE;
        LJII = LiveSettingKeys.LIVE_POST_CLIENT_SEQUENCE_CONFIG;
        LJIIIIZZ = LiveSettingKeys.LIVE_AI_PREVIEW_WORMHOLE_CONFIG;
        LJIIIZ = LiveSettingKeys.LIVE_AI_ASR_CONFIG;
        LJIIJ = LiveInfraSettingKeys.LIVE_VIDEO_TALK_ROOM_INTERACT_MORE_BUTTON_FOLD;
        LJIIJJI = LiveInfraSettingKeys.LIVE_TOOLBAR_MIN_SLOT;
        LJIIL = LiveSettingKeys.LIVE_STRATEGY_FAST_SCROLL_RECG_ROOM_COUNT;
    }
}
