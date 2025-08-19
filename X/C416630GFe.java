package X;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416630GFe {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final AICreationTaskInfo LIZJ;
    public final AigcProcessResponse LIZLLL;
    public final AigcProcessTaskInfoResponse LJ;

    public C416630GFe(boolean z, boolean z2, AICreationTaskInfo aICreationTaskInfo, AigcProcessResponse aigcProcessResponse, AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, UnifyAIGCLoadingSceneDisplay sceneDisplay, int i) {
        z2 = (i & 2) != 0 ? true : z2;
        aigcProcessResponse = (i & 16) != 0 ? null : aigcProcessResponse;
        aigcProcessTaskInfoResponse = (i & 32) != 0 ? null : aigcProcessTaskInfoResponse;
        Intrinsics.checkNotNullParameter((i & 64) != 0 ? UnifyAIGCLoadingSceneDisplay.PROP : sceneDisplay, "sceneDisplay");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = aICreationTaskInfo;
        this.LIZLLL = aigcProcessResponse;
        this.LJ = aigcProcessTaskInfoResponse;
    }
}
