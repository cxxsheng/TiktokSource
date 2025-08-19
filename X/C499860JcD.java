package X;

import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import com.ss.ugc.aweme.EditorComposer;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C499860JcD {
    public static final void LIZ(IExternalService iExternalService, EditConfig config, PublishVideoJumpActivity activity) {
        Intrinsics.checkNotNullParameter(iExternalService, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Creation creation = CreationDslKt.creation(new ALambdaS896S0100000_12(config, 1104));
        IComposerService iComposerServiceComposerService = iExternalService.composerService();
        EditorComposer infiniEditor = creation.getInfiniEditor();
        Intrinsics.checkNotNull(infiniEditor);
        IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity, infiniEditor, creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback(), null, 256, null);
    }
}
