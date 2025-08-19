package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.StoryModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750410TOy implements InterfaceC749250TKm<StoryModel> {
    public final VideoPublishEditModel LIZ;

    public C750410TOy(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(StoryModel storyModel) {
        StoryModel storyModel2 = storyModel;
        if (storyModel2 != null) {
            this.LIZ.texts = storyModel2.getTexts();
            this.LIZ.usePaint = Intrinsics.areEqual(storyModel2.getUsepaint(), Boolean.TRUE);
        }
    }
}
