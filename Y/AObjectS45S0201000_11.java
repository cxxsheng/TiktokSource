package Y;

import android.view.KeyEvent;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class AObjectS45S0201000_11 implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    public static final Object invoke$0(AObjectS45S0201000_11 aObjectS45S0201000_11) {
        return ((MiniGameActivityProxyHelper) aObjectS45S0201000_11.l0).lambda$onKeyDown$26(aObjectS45S0201000_11.i2, (KeyEvent) aObjectS45S0201000_11.l1);
    }

    public static final Object invoke$1(AObjectS45S0201000_11 aObjectS45S0201000_11) {
        return ((MiniGameActivityProxyHelper) aObjectS45S0201000_11.l0).lambda$onKeyDown$27(aObjectS45S0201000_11.i2, (KeyEvent) aObjectS45S0201000_11.l1);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public AObjectS45S0201000_11(MiniGameActivityProxyHelper miniGameActivityProxyHelper, int i, KeyEvent keyEvent, int i2) {
        this.$t = i2;
        this.l0 = miniGameActivityProxyHelper;
        this.i2 = i;
        this.l1 = keyEvent;
    }
}
