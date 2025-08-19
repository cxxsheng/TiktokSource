package Y;

import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragmentViewModel;
import com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.SingleEmitter;
import io.reactivex.functions.Action;

/* loaded from: classes36.dex */
public class AActionS600S0100000_40 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public static final void run$0(AActionS600S0100000_40 aActionS600S0100000_40) {
        ((FeedCreateMusicPlaylistFragmentViewModel) aActionS600S0100000_40.l0).g.postValue(Boolean.FALSE);
    }

    public static final void run$1(AActionS600S0100000_40 aActionS600S0100000_40) {
        final FollowSkyLightUnreadBiz followSkyLightUnreadBiz = (FollowSkyLightUnreadBiz) aActionS600S0100000_40.l0;
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1426
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass1422 anonymousClass1422;
                FollowSkyLightUnreadBiz followSkyLightUnreadBiz2 = followSkyLightUnreadBiz;
                C202396141f c202396141f = followSkyLightUnreadBiz2.LIZ;
                if (c202396141f != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
                    anonymousClass1422.LIZLLL(followSkyLightUnreadBiz2, null);
                }
            }
        });
    }

    public static final void run$2(AActionS600S0100000_40 aActionS600S0100000_40) {
        ListenFeedCompilationItem listenFeedCompilationItem = (ListenFeedCompilationItem) aActionS600S0100000_40.l0;
        SingleEmitter<Boolean> singleEmitter = listenFeedCompilationItem.g;
        if (singleEmitter != null) {
            singleEmitter.onSuccess(Boolean.FALSE);
        }
        listenFeedCompilationItem.g = null;
        ((ListenFeedCompilationItem) aActionS600S0100000_40.l0).h = null;
    }

    public AActionS600S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
