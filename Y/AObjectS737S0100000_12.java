package Y;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.channel.CmdManager$onViewTouchDownAfter$1$invoke$1;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.functions.BiConsumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public class AObjectS737S0100000_12 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS737S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS737S0100000_12 aObjectS737S0100000_12, Object obj, Object obj2) {
        try {
            ((BiConsumer) aObjectS737S0100000_12.l0).accept(obj, obj2);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.XplayApiImpl$19", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$1(AObjectS737S0100000_12 aObjectS737S0100000_12, Object obj, Object obj2) {
        try {
            ((BiConsumer) aObjectS737S0100000_12.l0).accept(obj, obj2);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.XplayApiImpl$20", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$2(AObjectS737S0100000_12 aObjectS737S0100000_12, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        ((Number) obj2).longValue();
        if (bitmap != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, OscarDispatcher.LIZJ, null, new CmdManager$onViewTouchDownAfter$1$invoke$1(aObjectS737S0100000_12, bitmap, null), 2, null);
        }
        return Unit.INSTANCE;
    }
}
