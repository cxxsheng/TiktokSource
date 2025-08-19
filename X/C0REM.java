package X;

import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0REM, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0REM {
    public final List<TarotProcessorScene> LIZ = new ArrayList();
    public final List<TarotProcessorScene> LIZIZ = new ArrayList();

    public final void LIZ() {
        LIZJ(CollectionsKt__CollectionsKt.listOf((Object[]) new TarotProcessorScene[]{TarotProcessorScene.ImageExtractFeatureProcessorScene, TarotProcessorScene.ImageRecommendFrameProcessorScene, TarotProcessorScene.FilePickColorProcessorScene, TarotProcessorScene.ImagePreDecodeFirstMediaProcessorScene, TarotProcessorScene.ImagePreCopyProcessorScene, TarotProcessorScene.MetaDataPreloadProcessorScene, TarotProcessorScene.LivePhotoDecodeProcessorScene}));
    }

    public final void LIZIZ() {
        LIZLLL(CollectionsKt__CollectionsKt.listOf((Object[]) new TarotProcessorScene[]{TarotProcessorScene.VideoRecommendFrameProcessorScene, TarotProcessorScene.VideoExtractFeatureProcessorScene, TarotProcessorScene.FilePickColorProcessorScene, TarotProcessorScene.ImagePreDecodeFirstMediaProcessorScene, TarotProcessorScene.VideoPreCopyProcessorScene, TarotProcessorScene.VideoCompileProcessorScene, TarotProcessorScene.MetaDataPreloadProcessorScene, TarotProcessorScene.VideoToImageProcessorScene}));
    }

    public final void LIZJ(List pipelines) {
        Intrinsics.checkNotNullParameter(pipelines, "pipelines");
        Iterator it = pipelines.iterator();
        while (it.hasNext()) {
            C20224513y4.LIZ(it.next(), this.LIZ);
        }
    }

    public final void LIZLLL(List pipelines) {
        Intrinsics.checkNotNullParameter(pipelines, "pipelines");
        Iterator it = pipelines.iterator();
        while (it.hasNext()) {
            C20224513y4.LIZ(it.next(), this.LIZIZ);
        }
    }
}
