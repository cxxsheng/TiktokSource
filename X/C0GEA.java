package X;

import android.content.Context;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GEA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GEA {
    public final Context LIZ;
    public final AwemeDraft LIZIZ;
    public final AICreationTaskInfo LIZJ;
    public final C0GH2 LIZLLL;

    public C0GEA(Context context, AICreationTaskInfo taskInfo, C0GH2 c0gh2, AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        this.LIZ = context;
        this.LIZIZ = awemeDraft;
        this.LIZJ = taskInfo;
        this.LIZLLL = c0gh2;
    }
}
