package X;

import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nFG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431470nFG {
    public static final List<Integer> LIZJ;
    public Sticker LIZ;
    public int LIZIZ = -1;

    static {
        List<Integer> value = LiveEffectSettings.LIVE_ANCHOR_EFFECT_PREVIEW_SUPPORT_SCENES.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZJ = value;
    }
}
