package X;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.share.IScreenshotCommonModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15lT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20656015lT implements IScreenshotCommonModel {
    public final SharePackage LIZ;
    public final Activity LIZIZ;

    @Override // com.ss.android.ugc.aweme.share.IScreenshotCommonModel
    public final ViewGroup getPreview() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.share.IScreenshotCommonModel
    public final SharePackage getSharePackage() {
        return this.LIZ;
    }

    public C20656015lT(FragmentActivity activity, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = sharePackage;
        this.LIZIZ = activity;
        sharePackage.getExtras().putBoolean("is_qr_code_enabled", false);
    }
}
