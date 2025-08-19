package X;

import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2;
import com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2;
import com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$onLoadInsertData$2;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v2.repository.PadMLVideoChannelFeedRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* renamed from: X.1B35, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B35 implements InterfaceC934050aIy<C1701930uHU, InterfaceC2202121B0l> {
    public final MLVideoChannelOutFlowRepository LIZ;
    public final C1B36 LIZIZ;
    public Job LIZJ;
    public Job LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC934050aIy
    public final Class<InterfaceC2202121B0l> LIZ() {
        return InterfaceC2202121B0l.class;
    }

    public C1B35(MLVideoChannelType mLVideoChannelType) {
        MLVideoChannelOutFlowRepository padMLVideoChannelOutFlowRepository;
        int i = C1B34.LIZ[mLVideoChannelType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                padMLVideoChannelOutFlowRepository = new MLVideoChannelOutFlowRepository();
            } else {
                padMLVideoChannelOutFlowRepository = new PadMLVideoChannelFeedRepository(mLVideoChannelType);
            }
        } else {
            padMLVideoChannelOutFlowRepository = new PadMLVideoChannelOutFlowRepository(mLVideoChannelType);
        }
        this.LIZ = padMLVideoChannelOutFlowRepository;
        this.LIZIZ = new C1B36();
        this.LJ = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if ((!(r1 instanceof X.C1B3F)) != false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(X.C0M4N r9, X.InterfaceC2202121B0l r10) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1B35.LIZJ(X.0M4N, X.1B0l):boolean");
    }

    @Override // X.InterfaceC934050aIy
    public final Object LIZIZ(C0M4N c0m4n, Object obj, InterfaceC23656098p interfaceC23656098p, Continuation continuation) {
        List<C2Model> list;
        C1B38 c1b38;
        C1701930uHU c1701930uHU = (C1701930uHU) obj;
        InterfaceC2202121B0l interfaceC2202121B0l = (InterfaceC2202121B0l) interfaceC23656098p;
        Class<?> cls = interfaceC2202121B0l.getClass();
        C1B3A c1b3a = null;
        if (Intrinsics.areEqual(cls, C1B38.class)) {
            if (LIZJ(c0m4n, interfaceC2202121B0l)) {
                if (interfaceC2202121B0l instanceof C1B38) {
                    c1b38 = (C1B38) interfaceC2202121B0l;
                } else {
                    c1b38 = null;
                }
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doRefresh$2(this, c1701930uHU, c1b38, c0m4n, null), continuation);
                if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCoroutineScope = Unit.INSTANCE;
                }
                if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return Unit.INSTANCE;
                }
                return objCoroutineScope;
            }
        } else if (Intrinsics.areEqual(cls, C1B3J.class)) {
            if (LIZJ(c0m4n, interfaceC2202121B0l)) {
                Object objCoroutineScope2 = CoroutineScopeKt.coroutineScope(new ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$doLoadMore$2(this, c0m4n, null), continuation);
                if (objCoroutineScope2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCoroutineScope2 = Unit.INSTANCE;
                }
                if (objCoroutineScope2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCoroutineScope2;
                }
                return Unit.INSTANCE;
            }
        } else {
            if (Intrinsics.areEqual(cls, C1B3A.class)) {
                if (interfaceC2202121B0l instanceof C1B3A) {
                    c1b3a = (C1B3A) interfaceC2202121B0l;
                }
                if (c1b3a == null || (list = c1b3a.LIZ) == null) {
                    list = c1701930uHU.LIZJ;
                }
                c0m4n.wM(new C1B3S(list, ProcessType.GRID_CHANGE));
                Unit unit = Unit.INSTANCE;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                return unit;
            }
            if (Intrinsics.areEqual(cls, C1B3N.class)) {
                Intrinsics.checkNotNull(interfaceC2202121B0l, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadInserAction");
                Object objCoroutineScope3 = CoroutineScopeKt.coroutineScope(new ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$onLoadInsertData$2(this, (C1B3N) interfaceC2202121B0l, c0m4n, null), continuation);
                if (objCoroutineScope3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCoroutineScope3 = Unit.INSTANCE;
                }
                if (objCoroutineScope3 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCoroutineScope3;
                }
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
