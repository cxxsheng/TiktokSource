package Y;

import X.C1732540v4r;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.emoji.manager.EmojiManagerActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.SoftInputResizeFuncLayoutView;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class AObjectS513S0100000_34 implements Function0 {
    public final int $t;
    public Object l0;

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS513S0100000_34 aObjectS513S0100000_34) {
        ((C1732540v4r) aObjectS513S0100000_34.l0).v4();
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS513S0100000_34 aObjectS513S0100000_34) {
        PlatformAbility.LIZIZ.getHostEnv().LJIIJJI((List) aObjectS513S0100000_34.l0);
        return null;
    }

    public static final Object invoke$4(AObjectS513S0100000_34 aObjectS513S0100000_34) {
        PlatformAbility.LIZIZ.getHostEnv().LJI((Message) aObjectS513S0100000_34.l0);
        return null;
    }

    public static final Object invoke$5(AObjectS513S0100000_34 aObjectS513S0100000_34) {
        ((EmojiManagerActivity) aObjectS513S0100000_34.l0).Y3();
        return null;
    }

    public static final Object invoke$0(AObjectS513S0100000_34 aObjectS513S0100000_34) {
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = (SoftInputResizeFuncLayoutView) aObjectS513S0100000_34.l0;
        softInputResizeFuncLayoutView.getClass();
        ThreadUtils.runOnUiThread(new ARunnableS370S0100000_34(softInputResizeFuncLayoutView, 2));
        return null;
    }

    public static final Object invoke$2(AObjectS513S0100000_34 aObjectS513S0100000_34) {
        ((ChatRoomActivity) aObjectS513S0100000_34.l0).f.getLogExtras();
        PlatformAbility.LIZIZ.getHostEnv().LJIILIIL();
        return null;
    }

    public AObjectS513S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
