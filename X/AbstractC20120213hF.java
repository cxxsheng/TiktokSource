package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesSurfaceViewExperiment;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13hF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20120213hF {
    public final C20120413hH LIZ;
    public final InterfaceC1684230tow LIZIZ;

    public AbstractC20120213hF(C20120413hH varHolder) {
        Intrinsics.checkNotNullParameter(varHolder, "varHolder");
        this.LIZ = varHolder;
        this.LIZIZ = varHolder.LIZ;
    }

    public static VideoSurfaceHolderImpl LIZ(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(root, SlidesSurfaceViewExperiment.LIZ());
        View view = videoSurfaceHolderImplLJIIJ.getView();
        if (view != null) {
            view.setTag(520093697, Boolean.TRUE);
        }
        Intrinsics.checkNotNull(videoSurfaceHolderImplLJIIJ);
        return videoSurfaceHolderImplLJIIJ;
    }

    public static VideoSurfaceHolderImpl LIZIZ(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        if (root.getChildCount() <= 0) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(root, 0);
        if (!Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(520093697), Boolean.TRUE)) {
            return null;
        }
        Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
        if (!(tag instanceof VideoSurfaceHolderImpl)) {
            return null;
        }
        return (VideoSurfaceHolderImpl) tag;
    }
}
