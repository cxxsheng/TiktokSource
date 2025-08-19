package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Scl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC729520Scl implements InterfaceC729560Scp {
    @Override // X.InterfaceC729560Scp
    public final void LJ() {
        C1G59.LJFF(C729530Scm.LIZIZ, "Player");
    }

    @Override // X.InterfaceC729560Scp
    public final void LJJIFFI() {
        C1G59.LJFF(C729530Scm.LIZIZ, "Player");
    }

    @Override // X.InterfaceC729560Scp
    public final void LJJII() {
        C1G59.LJFF(C729530Scm.LIZIZ, "Player");
    }

    @Override // X.InterfaceC729560Scp
    public final void LJL() {
        C1G59.LJFF(C729530Scm.LIZIZ, "Player");
    }

    @Override // X.InterfaceC729560Scp
    public final void onPlayCompleted() {
        C1G59.LJFF(C729530Scm.LIZIZ, "Player");
    }

    @Override // X.InterfaceC729560Scp
    public final void onPrepared() {
        C1G59.LJFF(C729530Scm.LIZIZ, "Player");
    }

    @Override // X.InterfaceC729560Scp
    public void LJJIJLIJ(float f, int i) {
        C729530Scm c729530Scm = C729530Scm.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DefaultMusicPlayerListener:onProgressChange] progress: ");
        sb.append(f);
        sb.append(", playBackTime: ");
        sb.append(i);
        StringBuilderCache.release(sb);
        C1G59.LJFF(c729530Scm, "Player");
    }

    @Override // X.InterfaceC729560Scp
    public final void onFailed(int i, String failedMsg) {
        Intrinsics.checkNotNullParameter(failedMsg, "failedMsg");
        C729530Scm c729530Scm = C729530Scm.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DefaultMusicPlayerListener:onFailed] failedCode: ");
        sb.append(i);
        sb.append(", failedMsg: ");
        sb.append(failedMsg);
        StringBuilderCache.release(sb);
        C1G59.LJFF(c729530Scm, "Player");
    }
}
