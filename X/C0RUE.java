package X;

import com.ss.android.ugc.aweme.sticker.download.ResourceDownloadManager;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUE, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RUE implements C0RUC<Object, Object> {
    public final /* synthetic */ ResourceDownloadManager<Object, Object> LIZ;

    public C0RUE(ResourceDownloadManager<Object, Object> resourceDownloadManager) {
        this.LIZ = resourceDownloadManager;
    }

    @Override // X.C0RUC
    public final void LIZ(C0RUD<Object, Object> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ.LIZJ.LIZ(task);
        this.LIZ.LIZ();
    }

    @Override // X.C0RUC
    public final void LIZIZ(C700740RTx task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ResourceDownloadManager<Object, Object> resourceDownloadManager = this.LIZ;
        resourceDownloadManager.LIZIZ(new ALambdaS541S0200000_16(resourceDownloadManager, (ResourceDownloadManager<Object, Object>) task, (C0RUD<Object, Object>) 89));
    }
}
