package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.discuss.ui.TopicCommentRootModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YCH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YCH extends C0YCI {
    public final C0YCE b;
    public final QUIManager c;
    public final TopicCommentRootModule d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YCH(View itemView, C0YCE params) {
        Fragment fragment;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.b = params;
        QUIManager qUIManager = new QUIManager();
        this.c = qUIManager;
        TopicCommentRootModule topicCommentRootModule = new TopicCommentRootModule(itemView);
        this.d = topicCommentRootModule;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0ZHL c0zhl = params.e;
        if (c0zhl != null) {
            fragment = c0zhl.LIZIZ;
        } else {
            fragment = null;
        }
        qUIManager.init(topicCommentRootModule, context, fragment, false);
    }
}
