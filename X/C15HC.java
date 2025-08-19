package X;

import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentHeaderView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.AbsPushGuideHeaderBinder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15HC, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15HC extends C15HE {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15HC(PushGuideDialogFragmentHeaderView contentView, C15FB headerContext) {
        super(contentView, headerContext);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(headerContext, "headerContext");
    }

    @Override // X.C15HE
    public AbsPushGuideHeaderBinder LIZIZ(String type, PushGuideDialogFragmentHeaderView contentView, C15FB context) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C15HB(contentView, context);
    }
}
