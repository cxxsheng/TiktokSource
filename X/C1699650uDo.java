package X;

import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.api.Source;
import com.ss.android.ugc.aweme.mix.flow.MixFlow$mainHandler$2;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS32S0000100_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699650uDo {
    public final MutableLiveData<Pair<Source, Aweme>> LIZ;
    public final boolean LIZIZ;
    public final C1699630uDm LIZJ;
    public final Lazy LIZLLL;
    public final LinkedList<CompilationFlow> LJ;
    public final HashMap<CompilationFlow, List<C1699660uDp>> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public C1699650uDo() {
        throw null;
    }

    public C1699650uDo(String mixId, C1406440mat c1406440mat) {
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        this.LIZ = c1406440mat;
        this.LIZIZ = false;
        this.LIZJ = new C1699630uDm(null, mixId);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((MixFlow$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.mix.flow.MixFlow$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "MixFlow$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJ = new LinkedList<>();
        this.LJFF = new HashMap<>();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 549));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 548));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C1699660uDp LIZ(C1699650uDo c1699650uDo, long j, Function1 function1, C1699660uDp c1699660uDp, int i) {
        long j2;
        CompilationFlow compilationFlow;
        MixStatisStruct mixStatisStruct;
        C1699660uDp c1699660uDp2 = c1699660uDp;
        Function1 function12 = function1;
        CompilationFlow compilationFlowLIZ = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if ((i & 2) != 0) {
            function12 = null;
        }
        if ((i & 4) != 0) {
            c1699660uDp2 = null;
        }
        if (j >= 0) {
            MixStruct mixStructLIZ = c1699650uDo.LIZJ.LIZ();
            if (mixStructLIZ != null && (mixStatisStruct = mixStructLIZ.statis) != null) {
                j2 = mixStatisStruct.updatedToEpisode;
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (j <= j2) {
                int iBinarySearch$default = CollectionsKt__CollectionsKt.binarySearch$default(c1699650uDo.LJ, 0, 0, new ALambdaS32S0000100_33(j, 0), 3, (Object) null);
                if (iBinarySearch$default >= 0) {
                    CompilationFlow compilationFlow2 = c1699650uDo.LJ.get(iBinarySearch$default);
                    Intrinsics.checkNotNull(compilationFlow2);
                    compilationFlow = compilationFlow2;
                } else {
                    if (function12 == null || (compilationFlow = (CompilationFlow) function12.invoke(c1699650uDo)) == null) {
                        C1699630uDm c1699630uDm = c1699650uDo.LIZJ;
                        compilationFlow = new CompilationFlow(c1699630uDm.LIZ, objArr2 == true ? 1 : 0, j, objArr == true ? 1 : 0, c1699630uDm, new C554320Lhr(false, false, false, false, 31), 10);
                    }
                    c1699650uDo.LJ.add((-iBinarySearch$default) - 1, compilationFlow);
                    compilationFlow.ol1().observeForever(new C510100Jsj(new ALambdaS506S0200000_33(c1699650uDo, compilationFlow, 46)));
                }
                if (c1699660uDp2 != null) {
                    compilationFlowLIZ = c1699660uDp2.LIZ();
                }
                if (!Intrinsics.areEqual(compilationFlowLIZ, compilationFlow)) {
                    if (c1699660uDp2 != null) {
                        c1699660uDp2.LIZ.setValue(compilationFlow);
                    } else {
                        return new C1699660uDp(c1699650uDo, compilationFlow);
                    }
                }
                return c1699660uDp2;
            }
        }
        return (C1699660uDp) c1699650uDo.LJII.getValue();
    }
}
