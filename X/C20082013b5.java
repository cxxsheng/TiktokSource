package X;

import com.ss.android.ugc.aweme.player.sdk.api.ItemSettleFilter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13b5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20082013b5 {
    public static long LIZ;
    public static long LIZIZ;
    public static final long LIZJ = PlayerSettingCenter.getPagerSlideMinTimeWhenPreRender();
    public static final long LIZLLL = PlayerSettingCenter.getPagerSlideMinTimeWhenNotPreRender();
    public static final ItemSettleFilter LJ;

    static {
        Object config = InjectedConfigManager.getConfig(ItemSettleFilter.class, ItemSettleFilter.DEF);
        Intrinsics.checkNotNullExpressionValue(config, "getConfig(...)");
        LJ = (ItemSettleFilter) config;
    }
}
