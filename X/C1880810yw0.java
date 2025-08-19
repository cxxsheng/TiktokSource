package X;

import com.ss.android.ugc.aweme.services.composer.editor.LivePhotoComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880810yw0 {
    public static InfiniPackLivePhotoData LIZ(LivePhotoComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        int mode = composer.getMode();
        return new InfiniPackLivePhotoData(composer.getVideoPath(), composer.getVideoWidth(), composer.getVideoHeight(), composer.getVideoDuration(), composer.getVideoRotation(), composer.getPhotoPath(), composer.getPhotoWidth(), composer.getPhotoHeight(), composer.getPhotoRotation(), composer.getCoverPresentTimestampUS(), composer.getEffectId(), composer.getEffectPath(), mode, composer.getOriginPath(), composer.getVersion());
    }
}
