package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResult;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236531CYu implements IMglFeedCardLifecycle {
    public static final C2236531CYu a = new C2236531CYu();
    public static final List<IMglFeedCardLifecycle> b = new ArrayList();

    static {
        RunnableC2236551CYw task = RunnableC2236551CYw.a;
        Intrinsics.checkNotNullParameter(task, "task");
        task.run();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onDynamicCardDislike() {
        Iterator<IMglFeedCardLifecycle> it = b.iterator();
        while (it.hasNext()) {
            it.next().onDynamicCardDislike();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onDynamicCardOpen() {
        Iterator<IMglFeedCardLifecycle> it = b.iterator();
        while (it.hasNext()) {
            it.next().onDynamicCardOpen();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onDynamicCardSkip() {
        Iterator<IMglFeedCardLifecycle> it = b.iterator();
        while (it.hasNext()) {
            it.next().onDynamicCardSkip();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onFeedDynamicRequestStart() {
        Iterator<IMglFeedCardLifecycle> it = b.iterator();
        while (it.hasNext()) {
            it.next().onFeedDynamicRequestStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onPause() {
        Iterator<IMglFeedCardLifecycle> it = b.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onResume() {
        Iterator<IMglFeedCardLifecycle> it = b.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onStop() {
        Iterator<IMglFeedCardLifecycle> it = b.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onFeedLoadMore(final List<? extends Aweme> list) {
        new Runnable() { // from class: X.1CYV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<IMglFeedCardLifecycle> list2 = C2236531CYu.b;
                List<Aweme> list3 = list;
                Iterator<IMglFeedCardLifecycle> it = list2.iterator();
                while (it.hasNext()) {
                    it.next().onFeedLoadMore(list3);
                }
            }
        }.run();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onFeedRefreshed(final List<? extends Aweme> list) {
        new Runnable() { // from class: X.1CYW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<IMglFeedCardLifecycle> list2 = C2236531CYu.b;
                List<Aweme> list3 = list;
                Iterator<IMglFeedCardLifecycle> it = list2.iterator();
                while (it.hasNext()) {
                    it.next().onFeedRefreshed(list3);
                }
            }
        }.run();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onAppEnterBackground(boolean z) {
        Iterator<IMglFeedCardLifecycle> it = b.iterator();
        while (it.hasNext()) {
            it.next().onAppEnterBackground(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onDynamicCardShow(boolean z) {
        Iterator<IMglFeedCardLifecycle> it = b.iterator();
        while (it.hasNext()) {
            it.next().onDynamicCardShow(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onFeedDynamicRequestResult(MglFeedCardResult cardResult) {
        Intrinsics.checkNotNullParameter(cardResult, "cardResult");
        Iterator<IMglFeedCardLifecycle> it = b.iterator();
        while (it.hasNext()) {
            it.next().onFeedDynamicRequestResult(cardResult);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onDynamicCardDraw(boolean z, boolean z2) {
        Iterator<IMglFeedCardLifecycle> it = b.iterator();
        while (it.hasNext()) {
            it.next().onDynamicCardDraw(z, z2);
        }
    }
}
