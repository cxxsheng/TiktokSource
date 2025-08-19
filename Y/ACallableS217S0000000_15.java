package Y;

import com.ss.avframework.livestreamv2.utils.TinyGLTextureFrameBufferPool;
import com.ss.avframework.livestreamv2.utils.TinyTextureBufferPool;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class ACallableS217S0000000_15 implements Callable {
    public final int $t;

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

    public ACallableS217S0000000_15(int i) {
        this.$t = i;
    }

    public static final Object call$0(ACallableS217S0000000_15 aCallableS217S0000000_15) {
        return new TinyTextureBufferPool();
    }

    public static final Object call$1(ACallableS217S0000000_15 aCallableS217S0000000_15) {
        return new TinyGLTextureFrameBufferPool();
    }
}
