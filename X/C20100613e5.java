package X;

import com.ss.android.ugc.playerkit.model.PlayerConfig;
import java.util.Queue;

/* renamed from: X.13e5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20100613e5 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final Queue<Long> LJII;
    public final int LJIIIIZZ;

    public C20100613e5(PlayerConfig.BufferConfig bufferConfig) {
        this.LIZ = bufferConfig.mInteractionBlockDurationPreloaded;
        this.LIZIZ = bufferConfig.mInteractionBlockDurationNonPreloaded;
        this.LIZJ = bufferConfig.mNetBlockDurationMax;
        this.LIZLLL = bufferConfig.mNetBlockIncFactor;
        this.LJ = bufferConfig.mNetBlockDurationInitial;
        this.LJFF = bufferConfig.mExpType;
        this.LJI = bufferConfig.LIZ;
        this.LJII = bufferConfig.LIZJ;
        this.LJIIIIZZ = bufferConfig.LIZIZ;
    }
}
