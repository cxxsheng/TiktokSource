package X;

import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T92, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T92 {
    public int LIZ;

    public final void LIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (C2268221DjV.LIZ().LJIIZILJ().LJJJJ(model, false)) {
            this.LIZ = 2;
        } else {
            if (!VideoPublishEditModelExtKt.LJLIL(model)) {
                return;
            }
            this.LIZ = 1;
        }
    }
}
