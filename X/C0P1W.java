package X;

import com.bytedance.live.livelink.kmp.api.base.video.NodeType;
import com.bytedance.live.livelink.kmp.api.base.video.Status;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0P1W, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0P1W {
    CopyOnWriteArraySet<C0P1W> LIZ();

    CopyOnWriteArraySet<C0P1W> LIZIZ();

    void LIZJ(C0P0K c0p0k);

    void LIZLLL(Status status);

    String getName();

    Status getStatus();

    NodeType getType();

    void init();

    void pause();

    void release();

    void resume();

    void start();

    void stop();
}
