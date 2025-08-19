package X;

import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1880330yvE<T> implements TaskCallback<T> {
    public final TaskCallback<T> LIZ;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
    public void onCancel() {
        this.LIZ.onCancel();
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
    public void onProgressUpdate(float f) {
        this.LIZ.onProgressUpdate(f);
    }

    public AbstractC1880330yvE(TaskCallback<T> wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        this.LIZ = wrap;
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
    public void onFailure(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.LIZ.onFailure(t2);
    }
}
