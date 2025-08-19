package X;

import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pbg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652410Pbg {
    public final IMusicControlNode.OperationType LIZ;
    public final MusicPanel LIZIZ;

    public C652410Pbg(IMusicControlNode.OperationType type, MusicPanel panel) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZ = type;
        this.LIZIZ = panel;
    }
}
