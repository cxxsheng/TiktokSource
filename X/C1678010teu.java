package X;

import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0teu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678010teu {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final View LIZJ;
    public final IPlayerManager LIZLLL;
    public final C1678030tew LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1678010teu)) {
            return false;
        }
        C1678010teu c1678010teu = (C1678010teu) obj;
        return Intrinsics.areEqual(this.LIZ, c1678010teu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1678010teu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1678010teu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1678010teu.LIZLLL) && Intrinsics.areEqual(this.LJ, c1678010teu.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        C1678030tew c1678030tew = this.LJ;
        return iHashCode + (c1678030tew == null ? 0 : c1678030tew.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryFlowDetailLaunchParams(context=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", videoView=");
        sb.append(this.LIZJ);
        sb.append(", playerManager=");
        sb.append(this.LIZLLL);
        sb.append(", mobParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1678010teu(Context context, Aweme aweme, KeepSurfaceTextureView videoView, C1690670tzK playerManager, C1678030tew c1678030tew) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(playerManager, "playerManager");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = videoView;
        this.LIZLLL = playerManager;
        this.LJ = c1678030tew;
    }
}
