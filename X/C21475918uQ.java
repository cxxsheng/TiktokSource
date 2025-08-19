package X;

import com.ss.android.excitingvideo.model.VideoPlayModel;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18uQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21475918uQ {
    public final TTVideoEngine LIZ;
    public final VideoPlayModel LIZIZ;
    public C0IQ0 LIZJ;
    public final List<C0IQ0> LIZLLL;

    public final boolean LIZ() {
        while (!this.LIZLLL.isEmpty()) {
            C0IQ0 c0iq0 = (C0IQ0) ((ArrayList) this.LIZLLL).remove(0);
            this.LIZJ = c0iq0;
            if (c0iq0 != null && c0iq0.LIZ()) {
                return true;
            }
        }
        return false;
    }

    public C21475918uQ(TTVideoEngine engine, VideoPlayModel model) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = engine;
        this.LIZIZ = model;
        this.LIZLLL = new ArrayList();
    }
}
