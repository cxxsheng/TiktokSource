package Y;

import X.C03UD;
import X.C03UE;
import X.C841503Ak;
import X.C921103c6;
import X.C921403c9;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.kmp.common.context.DevicePlatform;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public class AObjectS11S0000000_1 implements Function0 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public AObjectS11S0000000_1(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS11S0000000_1 aObjectS11S0000000_1) {
        C921103c6.LIZIZ.back();
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS11S0000000_1 aObjectS11S0000000_1) {
        C921103c6.LIZIZ.back();
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS11S0000000_1 aObjectS11S0000000_1) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C03UD c03ud = C03UE.LIZ;
        Object valueSafely = settingsManager.getValueSafely("custom_applog_linear_map_config", C03UD.class, c03ud);
        if (valueSafely != null) {
            return valueSafely;
        }
        return c03ud;
    }

    public static final Object invoke$0(AObjectS11S0000000_1 aObjectS11S0000000_1) {
        String str;
        String appId = C921403c9.LIZ().getAppId();
        String channel = C921403c9.LIZ().getChannel();
        int i = C841503Ak.LIZ[DevicePlatform.ANDROID.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "Harmony";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "Android";
            }
        } else {
            str = "iOS";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StaticResource/img/ByteKMP_Coil aid/");
        sb.append(appId);
        sb.append('/');
        sb.append(channel);
        sb.append('/');
        sb.append(str);
        StringBuilderCache.release(sb);
        return CollectionsKt__CollectionsJVMKt.listOf(new Object() { // from class: X.03Al
        });
    }
}
