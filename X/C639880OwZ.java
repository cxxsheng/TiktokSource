package X;

import Y.ACallableS217S0000000_15;
import android.os.Handler;
import com.bytedance.realx.base.ThreadUtils;
import com.ss.avframework.livestreamv2.utils.TinyGLTextureFrameBufferPool;
import com.ss.avframework.livestreamv2.utils.TinyTextureBufferPool;
import com.ss.avframework.opengl.GLThreadManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0OwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639880OwZ implements InterfaceC639900Owb {
    public final C639860OwX LIZ;
    public final TinyTextureBufferPool LIZIZ;
    public final TinyGLTextureFrameBufferPool LIZJ;
    public final Handler LIZLLL;
    public final Map<String, C639910Owc> LJ;

    public C639880OwZ(C639860OwX c639860OwX) {
        TinyTextureBufferPool tinyTextureBufferPool;
        this.LIZ = c639860OwX;
        Handler mainGlHandle = GLThreadManager.getMainGlHandle();
        this.LIZLLL = mainGlHandle;
        this.LJ = new ConcurrentHashMap();
        if (c639860OwX.g.LJIIIZ) {
            tinyTextureBufferPool = (TinyTextureBufferPool) ThreadUtils.invokeAtFrontUninterruptibly(mainGlHandle, new ACallableS217S0000000_15(0));
        } else {
            tinyTextureBufferPool = null;
        }
        this.LIZIZ = tinyTextureBufferPool;
        this.LIZJ = c639860OwX.g.LJIIJ ? (TinyGLTextureFrameBufferPool) ThreadUtils.invokeAtFrontUninterruptibly(mainGlHandle, new ACallableS217S0000000_15(1)) : null;
    }
}
