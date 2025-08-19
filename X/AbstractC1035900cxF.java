package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1035900cxF extends RecyclerView.ViewHolder {
    public final View a;
    public final C1036850cym b;

    public abstract void h2(Aweme aweme);

    public abstract void i2();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1035900cxF(View layout, C1036850cym c1036850cym, CommentFeedFragment fragment) {
        super(layout);
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = layout;
        this.b = c1036850cym;
    }
}
