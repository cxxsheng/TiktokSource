package X;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;

/* renamed from: X.1Bac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211751Bac {
    public static final String LJI = C2211751Bac.class.getSimpleName();
    public TransmitThread LIZ;
    public RunnableC460200HuR LIZIZ;
    public final ContextManager.CastContext LIZJ;
    public final CastLogger LIZLLL;
    public final C2211741Bab LJ;
    public InterfaceC460190HuQ LJFF;

    public C2211751Bac(ContextManager.CastContext castContext, C2211741Bab c2211741Bab) {
        this.LIZJ = castContext;
        this.LIZLLL = ContextManager.getLogger(castContext);
        this.LJ = c2211741Bab;
    }
}
