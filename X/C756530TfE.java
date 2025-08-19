package X;

import com.ss.android.ugc.aweme.shortvideo.edit.DefaultVideoSizeProvider;
import com.ss.android.ugc.aweme.shortvideo.edit.FastImportVideoSizeProvider;
import com.ss.android.ugc.aweme.shortvideo.edit.StoryFastImportVideoSizeProvider;
import com.ss.android.ugc.aweme.shortvideo.edit.StoryVideoSizeProvider;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.videoquality.processor2.EditStageAllSceneVideoSizeProcessor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756530TfE {
    public static final EditStageAllSceneVideoSizeProcessor LIZ(VideoPublishEditModel model, boolean z) {
        AbstractC756520TfD defaultVideoSizeProvider;
        Intrinsics.checkNotNullParameter(model, "model");
        if (z) {
            if (model.isFastImport()) {
                defaultVideoSizeProvider = new StoryFastImportVideoSizeProvider(model);
            } else {
                defaultVideoSizeProvider = new StoryVideoSizeProvider(model);
            }
        } else if (model.isFastImport()) {
            defaultVideoSizeProvider = new FastImportVideoSizeProvider(model);
        } else {
            defaultVideoSizeProvider = new DefaultVideoSizeProvider(model);
        }
        return new EditStageAllSceneVideoSizeProcessor(new C756540TfF(defaultVideoSizeProvider));
    }
}
