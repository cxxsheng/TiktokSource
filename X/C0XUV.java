package X;

import android.view.View;
import com.ss.android.ugc.aweme.homepage.caption.CaptionBusiness;
import com.ss.android.ugc.aweme.homepage.caption.ExpansionDirection;
import com.ss.android.ugc.aweme.search.caption.CaptionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUV extends C0XUW {
    public final String LJI;
    public final CaptionInfo LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XUV(View anchorView, long j, String str, CaptionInfo captionInfo) {
        super(true, ExpansionDirection.RIGHT_TO_LEFT, anchorView, CaptionBusiness.SEARCH_ENTRANCE_CAPTION, j, false);
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.LJI = str;
        this.LJII = captionInfo;
    }
}
