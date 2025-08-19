package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kK7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319160kK7 {
    public final Context LIZ;
    public final FrameLayout LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public InterfaceC1662260tFV LJ;
    public boolean LJFF;

    public C1319160kK7(Context context, FrameLayout videoContainer, CoverImageView coverImageView, DmtLoadingLayout dmtLoadingLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        this.LIZ = context;
        this.LIZIZ = videoContainer;
        this.LIZJ = coverImageView;
        this.LIZLLL = dmtLoadingLayout;
    }
}
