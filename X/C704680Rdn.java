package X;

import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import java.lang.Enum;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rdn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704680Rdn<KEY extends Enum<KEY>> implements InterfaceC704660Rdl<KEY> {
    public final Function2<C0RA8<KEY>, ICaptureSessionContext, ICaptureSessionContext> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C704680Rdn(Function2<? super C0RA8<KEY>, ? super ICaptureSessionContext, ICaptureSessionContext> function2) {
        this.LIZ = function2;
    }

    @Override // X.InterfaceC704660Rdl
    public final InterfaceC704260Rd7<KEY> LIZ(final Map<C0RA8<KEY>, C704770Rdw> contextCreators) {
        Intrinsics.checkNotNullParameter(contextCreators, "contextCreators");
        final Function2<C0RA8<KEY>, ICaptureSessionContext, ICaptureSessionContext> function2 = this.LIZ;
        if (function2 != null) {
            return new C704690Rdo<KEY>(contextCreators, function2) { // from class: X.0Rdp
                public final Function2<C0RA8<KEY>, ICaptureSessionContext, ICaptureSessionContext> LIZLLL;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(contextCreators);
                    Intrinsics.checkNotNullParameter(contextCreators, "contextCreators");
                    this.LIZLLL = function2;
                }

                @Override // X.C704690Rdo
                public final ICaptureSessionContext LJFF(C0RA8<KEY> key, List<? extends InterfaceC704930ReC> strategies, ICaptureSessionContext origin) {
                    ICaptureSessionContext iCaptureSessionContextInvoke;
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(strategies, "strategies");
                    Intrinsics.checkNotNullParameter(origin, "origin");
                    Function2<C0RA8<KEY>, ICaptureSessionContext, ICaptureSessionContext> function22 = this.LIZLLL;
                    if (function22 != null && (iCaptureSessionContextInvoke = function22.invoke(key, origin)) != null) {
                        return iCaptureSessionContextInvoke;
                    }
                    return origin;
                }
            };
        }
        return new C704690Rdo(contextCreators);
    }
}
