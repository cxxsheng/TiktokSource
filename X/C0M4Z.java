package X;

import com.bytedance.lynx.webview.TTWebSdk;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M4Z, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M4Z {
    public static final C0M4Z LIZ = new C0M4Z();

    public static void LIZ(FeedItemList feedItemList) {
        if (feedItemList != null && feedItemList.getItems() != null) {
            List<Aweme> items = feedItemList.getItems();
            Intrinsics.checkNotNull(items);
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                if (((Aweme) it.next()).getAwemeType() == 108) {
                    LIZ.getClass();
                    ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0jeo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (TTWebSdk.isTTWebView()) {
                                TTWebSdk.preloadUrl("https://survey.feelgood.cn/embed-survey", 86400L, "", "", false);
                            }
                            C0M4Z.LIZ.getClass();
                        }
                    });
                }
            }
        }
    }
}
