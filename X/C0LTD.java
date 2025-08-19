package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.0LTD, reason: invalid class name */
/* loaded from: classes6.dex */
public interface C0LTD {
    void LIZ(C0LTC c0ltc);

    List<Aweme> getAwemeList();

    boolean hasMore();

    boolean isLoading();

    void loadMore();

    void onDestroy();
}
