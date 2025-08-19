package Y;

import X.C109X;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewDataManager;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.controller.PadGameSkyLightController;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ACallableS8S1000000_20 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS8S1000000_20 aCallableS8S1000000_20) {
        Lazy lazy = PizzaPopViewDataManager.LIZ;
        PizzaPopViewDataManager.LIZLLL(aCallableS8S1000000_20.s0);
        PizzaPopViewDataManager.LJ();
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS8S1000000_20 aCallableS8S1000000_20) {
        String str = aCallableS8S1000000_20.s0;
        if (str != null) {
            int i = PadGameSkyLightController.LIZLLL().getInt(str, 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pad_game_sl_hold_date_");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            String string = PadGameSkyLightController.LIZLLL().getString(strRelease, "");
            String strLIZIZ = PadGameSkyLightController.LIZIZ();
            if (!Intrinsics.areEqual(string, strLIZIZ)) {
                int i2 = i + 1;
                PadGameSkyLightController.LIZLLL().storeString(strRelease, strLIZIZ);
                PadGameSkyLightController.LIZLLL().storeInt(str, i2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("current holder:");
                sb2.append(strRelease);
                sb2.append(" count = ");
                sb2.append(i2);
                sb2.append(" time = ");
                sb2.append(strLIZIZ);
                C109X.LIZ("PadGameSkyLightController", StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS8S1000000_20(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
