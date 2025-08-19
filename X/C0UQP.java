package X;

import com.bytedance.ies.ugc.aweme.classroom.uploader.image.ImageXUploader;
import com.bytedance.ies.ugc.aweme.classroom.uploader.video.VideoUploader;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQP {
    public static AbstractC1831780xev LIZ(C0UQO media) {
        Intrinsics.checkNotNullParameter(media, "media");
        int i = C774800UKt.LIZ[media.LIZ().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new VideoUploader((C0UQQ) media);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new ImageXUploader((C0UQN) media);
    }
}
