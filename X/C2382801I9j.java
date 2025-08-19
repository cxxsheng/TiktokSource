package X;

import com.ss.android.ugc.aweme.services.video.IVideoConfigService;
import com.ss.android.ugc.aweme.videoquality.processor2.SourceStageRecordSceneVideoSizeProcessor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.reflect.KProperty;

/* renamed from: X.1I9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2382801I9j implements IVideoConfigService {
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
                C2382821I9l c2382821I9lLIZ = new SourceStageRecordSceneVideoSizeProcessor().LIZ();
                C2382831I9m c2382831I9m = c2382821I9lLIZ.LIZJ;
                KProperty<?>[] kPropertyArr = C2382821I9l.LIZLLL;
                LIZ = c2382831I9m.getValue(c2382821I9lLIZ, kPropertyArr[0]).getWidth();
                LIZIZ = c2382821I9lLIZ.LIZJ.getValue(c2382821I9lLIZ, kPropertyArr[0]).getHeight();
            }
        }
    }
}
