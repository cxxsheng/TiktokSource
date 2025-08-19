package X;

import com.ss.android.ugc.aweme.services.video.IVideoConfigService;
import com.ss.android.ugc.aweme.videoquality.processor2.SourceStageImportSceneVideoSizeProcessor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.reflect.KProperty;

/* renamed from: X.1I9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2382891I9s implements IVideoConfigService {
    public static int LIZ = 720;
    public static int LIZIZ = 1280;
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    @Override // com.ss.android.ugc.aweme.services.video.IVideoConfigService
    public final int getVideoHeight() {
        LIZ();
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoConfigService
    public final int getVideoWidth() {
        LIZ();
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVideoConfigService
    public final void invalidate() {
        LIZJ.set(false);
    }

    public final void LIZ() {
        AtomicBoolean atomicBoolean = LIZJ;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (atomicBoolean) {
            if (atomicBoolean.compareAndSet(false, true)) {
                C2382861I9p c2382861I9pLIZ = new SourceStageImportSceneVideoSizeProcessor().LIZ();
                C2382851I9o c2382851I9o = c2382861I9pLIZ.LIZJ;
                KProperty<?>[] kPropertyArr = C2382861I9p.LIZLLL;
                LIZ = c2382851I9o.getValue(c2382861I9pLIZ, kPropertyArr[0]).getWidth();
                LIZIZ = c2382861I9pLIZ.LIZJ.getValue(c2382861I9pLIZ, kPropertyArr[0]).getHeight();
            }
        }
    }
}
