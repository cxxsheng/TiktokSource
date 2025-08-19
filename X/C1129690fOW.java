package X;

import com.ss.android.ugc.pendant_base.view.video.AnimationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fOW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129690fOW {
    public final AnimationType LIZ;
    public final C1131970fSC LIZIZ;

    public C1129690fOW() {
        this(0);
    }

    public /* synthetic */ C1129690fOW(int i) {
        this(AnimationType.OPEN_RED_PACKET, new C1131970fSC(1, false));
    }

    public C1129690fOW(AnimationType animationType, C1131970fSC bonusConfig) {
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        Intrinsics.checkNotNullParameter(bonusConfig, "bonusConfig");
        this.LIZ = animationType;
        this.LIZIZ = bonusConfig;
    }
}
