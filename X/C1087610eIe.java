package X;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087610eIe extends C1844300xz7 {
    public final ViewGroup LIZLLL;
    public final ViewGroup LJ;
    public final ViewGroup LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1087610eIe(FragmentActivity context, SharePackage sharePackage, ViewGroup topContainer, ViewGroup middlePayload, ViewGroup bottomContainer) {
        super(context, sharePackage, null, 12);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(topContainer, "topContainer");
        Intrinsics.checkNotNullParameter(middlePayload, "middlePayload");
        Intrinsics.checkNotNullParameter(bottomContainer, "bottomContainer");
        this.LIZLLL = topContainer;
        this.LJ = middlePayload;
        this.LJFF = bottomContainer;
    }
}
