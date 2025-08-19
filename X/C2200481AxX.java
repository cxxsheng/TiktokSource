package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200481AxX {
    public final InterfaceC2349901Grx LIZ;
    public final InterfaceC2350021Gs9 LIZIZ;
    public final InterfaceC2200561Axf LIZJ;
    public final InterfaceC2200441AxT LIZLLL;
    public final InterfaceC2200331AxI LJ;
    public final InterfaceC2200461AxV LJFF;
    public final InterfaceC2200311AxG LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2200481AxX) {
            return CheckNpe.checkEqual(((C2200481AxX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AttachInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2200481AxX(InterfaceC2200541Axd queueListenerRegistry, InterfaceC2200541Axd playerListenerRegistry, InterfaceC2200541Axd queueOperationInterceptorRegistry, InterfaceC2200541Axd playerOperationInterceptorRegistry, InterfaceC2200541Axd audioPlayer, InterfaceC2200541Axd audioQueue, InterfaceC2200541Axd audioPlayerQueueController) {
        Intrinsics.checkNotNullParameter(queueListenerRegistry, "queueListenerRegistry");
        Intrinsics.checkNotNullParameter(playerListenerRegistry, "playerListenerRegistry");
        Intrinsics.checkNotNullParameter(queueOperationInterceptorRegistry, "queueOperationInterceptorRegistry");
        Intrinsics.checkNotNullParameter(playerOperationInterceptorRegistry, "playerOperationInterceptorRegistry");
        Intrinsics.checkNotNullParameter(audioPlayer, "audioPlayer");
        Intrinsics.checkNotNullParameter(audioQueue, "audioQueue");
        Intrinsics.checkNotNullParameter(audioPlayerQueueController, "audioPlayerQueueController");
        this.LIZ = queueListenerRegistry;
        this.LIZIZ = playerListenerRegistry;
        this.LIZJ = queueOperationInterceptorRegistry;
        this.LIZLLL = playerOperationInterceptorRegistry;
        this.LJ = audioPlayer;
        this.LJFF = audioQueue;
        this.LJI = audioPlayerQueueController;
    }
}
