package X;

import android.widget.ImageView;
import androidx.fragment.app.FragmentContainerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ktd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536140Ktd {
    public static final /* synthetic */ int LIZLLL = 0;
    public final ImageView LIZ;
    public final DmtTextView LIZIZ;
    public final ImageView LIZJ;

    public C536140Ktd(ImageView leavePreview, DmtTextView fileName, ImageView moreOption, FragmentContainerView pageContainer) {
        Intrinsics.checkNotNullParameter(leavePreview, "leavePreview");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(moreOption, "moreOption");
        Intrinsics.checkNotNullParameter(pageContainer, "pageContainer");
        this.LIZ = leavePreview;
        this.LIZIZ = fileName;
        this.LIZJ = moreOption;
    }
}
