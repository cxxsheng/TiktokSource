package X;

import com.ss.android.ugc.aweme.horizon.playcontrol.PhotosPlayControlBiz;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;

/* renamed from: X.0t7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657400t7f {
    public static final PhotosPlayControlBiz LIZ;
    public static final PhotosPlayControlBiz LIZIZ;
    public static final PhotosPlayControlBiz LIZJ;

    static {
        PhotosPlayControlBiz.Page page = PhotosPlayControlBiz.Page.Feed;
        LIZ = new PhotosPlayControlBiz("see_together", page, ReportExperiment.REPORT_RANDOM_MAX);
        LIZIZ = new PhotosPlayControlBiz("single_pinch_page", page, 3000);
        LIZJ = new PhotosPlayControlBiz("core", page, 1000);
    }
}
