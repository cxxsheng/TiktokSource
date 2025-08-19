package X;

import android.widget.ImageView;
import android.widget.ProgressBar;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FileNameTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536110Kta {
    public static final /* synthetic */ int LJII = 0;
    public final ImageView LIZ;
    public final FileNameTextView LIZIZ;
    public final DmtTextView LIZJ;
    public final ProgressBar LIZLLL;
    public final DmtTextView LJ;
    public final DuxButton LJFF;
    public final DuxButton LJI;

    public C536110Kta(ImageView fileIcon, FileNameTextView fileName, DmtTextView sizeTip, ProgressBar downloadProgress, DmtTextView errorTip, DuxButton btnPrimary, DuxButton btnTertiary) {
        Intrinsics.checkNotNullParameter(fileIcon, "fileIcon");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(sizeTip, "sizeTip");
        Intrinsics.checkNotNullParameter(downloadProgress, "downloadProgress");
        Intrinsics.checkNotNullParameter(errorTip, "errorTip");
        Intrinsics.checkNotNullParameter(btnPrimary, "btnPrimary");
        Intrinsics.checkNotNullParameter(btnTertiary, "btnTertiary");
        this.LIZ = fileIcon;
        this.LIZIZ = fileName;
        this.LIZJ = sizeTip;
        this.LIZLLL = downloadProgress;
        this.LJ = errorTip;
        this.LJFF = btnPrimary;
        this.LJI = btnTertiary;
    }
}
