package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1011380cJh implements QModel {
    public final Fragment a;
    public Aweme b;
    public int c;

    public AbstractC1011380cJh(Fragment feedItemFragment) {
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        this.a = feedItemFragment;
        this.c = -1;
    }
}
