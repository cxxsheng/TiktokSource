package Y;

import X.C630610Ohc;
import android.os.Handler;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class ACallableS402S0100000_15 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS402S0100000_15 aCallableS402S0100000_15) {
        Property property = (Property) aCallableS402S0100000_15.l0;
        return property.startWith((Property) property.getValue());
    }

    public static final Object call$0(ACallableS402S0100000_15 aCallableS402S0100000_15) {
        return ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).createLiveStreamWithConfig((C630610Ohc) aCallableS402S0100000_15.l0);
    }

    public static final Object call$2(ACallableS402S0100000_15 aCallableS402S0100000_15) {
        try {
            return new SurfaceTextureHelper((Handler) aCallableS402S0100000_15.l0);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.buf.SurfaceTextureHelper$1", "cal", "java/lang/RuntimeException", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS402S0100000_15(Object obj, Property<T> property) {
        this.$t = property;
        this.l0 = obj;
    }
}
