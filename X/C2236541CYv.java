package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2236541CYv implements IMglFeedCardLifecycle {
    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onAppEnterBackground(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onDynamicCardDislike() {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onDynamicCardDraw(boolean z, boolean z2) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onDynamicCardOpen() {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onDynamicCardShow(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onDynamicCardSkip() {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onFeedDynamicRequestResult(MglFeedCardResult cardResult) {
        Intrinsics.checkNotNullParameter(cardResult, "cardResult");
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onFeedDynamicRequestStart() {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onFeedLoadMore(List<? extends Aweme> list) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onFeedRefreshed(List<? extends Aweme> list) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onPause() {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public void onStop() {
    }
}
