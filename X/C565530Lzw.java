package X;

import Y.ASListenerS6S0100000_13;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel;
import com.bytedance.photodraweeview.PhotoViewerDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565530Lzw {
    public final Activity LIZ;
    public final InterestAlbumViewModel LIZIZ;
    public final C16I3 LIZJ;
    public final C847680X7b LIZLLL;
    public PhotoViewerDialog LJ;
    public C565500Lzt LJFF;
    public ASListenerS6S0100000_13 LJI;

    public C565530Lzw(FragmentActivity activity, InterestAlbumViewModel viewModel, C16I3 previewAdapter, C847680X7b c847680X7b) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(previewAdapter, "previewAdapter");
        this.LIZ = activity;
        this.LIZIZ = viewModel;
        this.LIZJ = previewAdapter;
        this.LIZLLL = c847680X7b;
    }
}
