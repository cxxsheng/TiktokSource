package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182341AMj {
    public static final void LIZIZ(VideoEditView videoEditView) {
        Intrinsics.checkNotNullParameter(videoEditView, "<this>");
        videoEditView.g.kl1(CollectionsKt__CollectionsJVMKt.listOf(new VideoSegment("cutsame://filepath-placeholder", 100, 100, videoEditView.getVeEditor().getDuration())));
        videoEditView.LJJIIJZLJL();
    }

    public static final void LIZ(VideoEditView videoEditView, FragmentActivity context, CutMultiVideoViewModel cutMultiVideoViewModel, VideoCoverDataSource videoCoverDataSource) {
        Intrinsics.checkNotNullParameter(videoEditView, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cutMultiVideoViewModel, "cutMultiVideoViewModel");
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new VideoSegment("cutsame://filepath-placeholder", 100, 100, videoEditView.getVeEditor().getDuration()));
        videoEditView.M = videoCoverDataSource;
        int i = 1;
        if (listListOf.size() <= 1) {
            i = 0;
        }
        videoEditView.LJ(context, cutMultiVideoViewModel, listListOf, i);
    }
}
