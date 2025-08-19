package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZTC, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZTC {
    public static final /* synthetic */ int LIZ = 0;

    public static LiveStreamType LIZ(LiveMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == LiveMode.AUDIO) {
            return LiveStreamType.AUDIO;
        }
        return LiveStreamType.VIDEO;
    }
}
