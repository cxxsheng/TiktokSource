package X;

import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m67, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387360m67 {
    public final Function1<Function1<? super Float, Unit>, Unit> LIZ;
    public final Function1<Function1<? super Float, Unit>, Unit> LIZIZ;
    public final Function0<VideoViewHolderProducerParams> LIZJ;
    public final Function1<InterfaceC1387400m6B, Unit> LIZLLL;
    public final Function1<InterfaceC1387400m6B, Unit> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1387360m67) {
            return CheckNpe.checkEqual(((C1387360m67) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoriesRootModuleConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1387360m67(Function0 paramProvider, Function1 registerProgressObserver, Function1 unRegisterProgressObserver, Function1 registerVideoViewHolderEventListener, Function1 unRegisterVideoViewHolderEventListener) {
        Intrinsics.checkNotNullParameter(registerProgressObserver, "registerProgressObserver");
        Intrinsics.checkNotNullParameter(unRegisterProgressObserver, "unRegisterProgressObserver");
        Intrinsics.checkNotNullParameter(paramProvider, "paramProvider");
        Intrinsics.checkNotNullParameter(registerVideoViewHolderEventListener, "registerVideoViewHolderEventListener");
        Intrinsics.checkNotNullParameter(unRegisterVideoViewHolderEventListener, "unRegisterVideoViewHolderEventListener");
        this.LIZ = registerProgressObserver;
        this.LIZIZ = unRegisterProgressObserver;
        this.LIZJ = paramProvider;
        this.LIZLLL = registerVideoViewHolderEventListener;
        this.LJ = unRegisterVideoViewHolderEventListener;
    }
}
