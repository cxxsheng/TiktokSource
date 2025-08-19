package X;

import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0GIW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GIW {
    public final UnifyAIGCLoadingSceneDisplay LIZ;
    public final Job LIZIZ;
    public int LIZJ;

    public C0GIW(UnifyAIGCLoadingSceneDisplay sceneType, Job job) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(job, "job");
        this.LIZ = sceneType;
        this.LIZIZ = job;
        this.LIZJ = 3;
    }
}
