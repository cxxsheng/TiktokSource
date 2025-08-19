package X;

import com.ss.android.ugc.aweme.comment.model.CmtFeedLoadConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.coroutines.Continuation;

/* renamed from: X.0EfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public interface InterfaceC374430EfO {
    CmtFeedLoadConfig LIZ();

    Object g7(Continuation<? super List<? extends Aweme>> continuation);

    boolean hasMore();

    boolean isLoading();
}
