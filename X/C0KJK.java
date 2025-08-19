package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager$onRecordResult$2$1$1;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager$snapShot$1$onResult$1;
import com.ss.android.ugc.aweme.hamlet.impl.publisher.HamletPublishTask;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS2S5000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KJK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KJK {
    public static HamletPublishTask LIZ;
    public static HamletPublishTask LIZIZ;

    @JvmStatic
    public static final void LIZ(FragmentActivity fragmentActivity, String path, DebugPanelManager$snapShot$1$onResult$1 debugPanelManager$snapShot$1$onResult$1) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(path, "path");
        LIZ = new HamletPublishTask(debugPanelManager$snapShot$1$onResult$1);
        Creation creation = CreationDslKt.creation(new ALambdaS2S5000000_12(path, "测试发布图片内容", "测试发布图片标题", "hamlet_debug", "hamlet_debug", 0));
        IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
        EditorComposer infiniEditor = creation.getInfiniEditor();
        Intrinsics.checkNotNull(infiniEditor);
        PublishComposer publish = creation.getPublish();
        Intrinsics.checkNotNull(publish);
        iComposerServiceComposerService.startPublish(fragmentActivity, infiniEditor, publish, creation.getBizData(), null, creation.getCallback());
    }

    @JvmStatic
    public static final void LIZIZ(FragmentActivity fragmentActivity, String path, DebugPanelManager$onRecordResult$2$1$1 debugPanelManager$onRecordResult$2$1$1) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(path, "path");
        LIZIZ = new HamletPublishTask(debugPanelManager$onRecordResult$2$1$1);
        Creation creation = CreationDslKt.creation(new ALambdaS2S5000000_12(path, "测试发布视频内容", "测试发布视频标题", "hamlet_debug", "hamlet_debug", 1));
        IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
        EditorComposer infiniEditor = creation.getInfiniEditor();
        Intrinsics.checkNotNull(infiniEditor);
        PublishComposer publish = creation.getPublish();
        Intrinsics.checkNotNull(publish);
        iComposerServiceComposerService.startPublish(fragmentActivity, infiniEditor, publish, creation.getBizData(), null, creation.getCallback());
    }
}
