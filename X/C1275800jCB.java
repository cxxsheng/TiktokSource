package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXSettingsService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

@ABKey("hybrid_optimize_initialization_config")
/* renamed from: X.0jCB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275800jCB {

    @Group(isDefault = true, value = "默认不开启")
    public static final C1275810jCC LIZ = new Object() { // from class: X.0jCC

        @SerializedName("optimize_bullet_init")
        public boolean LIZ;

        @SerializedName("optimize_webcast_init")
        public boolean LIZIZ;
    };

    public static void LIZ() {
        ABManager aBManager = ABManager.getInstance();
        Object input = LIZ;
        Object valueSafely = aBManager.getValueSafely(true, "hybrid_optimize_initialization_config", 31744, C1275810jCC.class, input);
        if (valueSafely != null) {
            input = valueSafely;
        }
        Lazy<Keva> lazy = DefaultAnnieXSettingsService.a;
        Intrinsics.checkNotNullParameter(input, "input");
        Keva value = DefaultAnnieXSettingsService.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        value.storeString("hybrid_optimize_initialization_config", GsonProtectorUtils.toJson(DefaultAnnieXSettingsService.b.getValue(), input));
    }
}
