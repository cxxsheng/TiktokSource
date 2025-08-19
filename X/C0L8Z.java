package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L8Z, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L8Z {
    public static final void LIZ(ShareImageToStoryModel shareImageToStoryModel, Aweme aweme) {
        Intrinsics.checkNotNullParameter(shareImageToStoryModel, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (MemoriesAweme.Companion.isSubStory(aweme)) {
            shareImageToStoryModel.setContentSource("upload");
            shareImageToStoryModel.setEnterFrom("flashback");
        }
    }
}
