package X;

import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vZ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751290vZ6 {
    public final AbstractC1751480vZP LIZ;
    public String LIZIZ;
    public AudioPlayStatus LIZJ;
    public String LIZLLL;
    public C1751420vZJ LJ;
    public boolean LJFF;
    public C558620Lon LJI;

    public final void LIZ(AudioPlayStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZJ = status;
    }

    public C1751290vZ6(AbstractC1751480vZP playType) {
        Intrinsics.checkNotNullParameter(playType, "playType");
        this.LIZ = playType;
        this.LIZJ = AudioPlayStatus.DEFAULT;
    }
}
