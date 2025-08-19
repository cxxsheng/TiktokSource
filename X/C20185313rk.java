package X;

import android.content.Context;
import com.bytedance.android.shopping.api.video.AVScene;
import com.ss.android.ugc.aweme.commerce.sdk.videosession.VideoPlayView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20185313rk {
    public final Context LIZ;
    public final AVScene LIZIZ;
    public final C20183113rO LIZJ;
    public VideoPlayView LIZLLL;
    public Function0<Unit> LJ;

    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        VideoPlayView videoPlayView = this.LIZLLL;
        if (videoPlayView != null && videoPlayView.getParent() != null) {
            VideoPlayView videoPlayView2 = this.LIZLLL;
            if (videoPlayView2 != null && !Intrinsics.areEqual(aweme, videoPlayView2.b)) {
                Function0<Unit> function0 = this.LJ;
                if (function0 != null) {
                    function0.invoke();
                }
                VideoPlayView videoPlayView3 = this.LIZLLL;
                if (videoPlayView3 != null) {
                    videoPlayView3.LJFF(aweme);
                    videoPlayView3.LIZJ();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("texture view is not attached yet");
    }

    public C20185313rk(Context context, AVScene aVScene, C20183113rO sharedConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedConfig, "sharedConfig");
        this.LIZ = context;
        this.LIZIZ = aVScene;
        this.LIZJ = sharedConfig;
    }
}
