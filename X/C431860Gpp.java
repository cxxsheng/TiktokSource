package X;

import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431860Gpp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String scene) {
        Video video;
        UrlModel originCover;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (aweme != null && (video = aweme.getVideo()) != null && (originCover = video.getOriginCover()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(originCover));
            lightenImageRequestBuilderLoad.callerId(scene);
            lightenImageRequestBuilderLoad.loadBitmap();
        }
    }
}
