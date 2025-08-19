package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2CustomDiskCacheEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlinx.coroutines.Deferred;

/* renamed from: X.0G9N, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0G9N {
    UrlModel LIZ(Aweme aweme, String str, String str2);

    Deferred<C2CustomDiskCacheEvent> LIZIZ(String str, List<? extends Aweme> list);
}
