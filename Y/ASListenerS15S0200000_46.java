package Y;

import X.C1686390tsQ;
import X.C1AG2;
import X.C1B1C;
import X.C1B6L;
import X.C2203401B5j;
import X.C405830Fow;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.component.ViewComponent;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLScrollPreloadAllCardVideoExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.ItemImgDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.PreloadTriggerType;
import com.ss.android.ugc.aweme.musiccard.MusicCardPlaylistPage;
import com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistFragment;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class ASListenerS15S0200000_46 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 1:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 3:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$3(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS15S0200000_46(MusicCardDailyPlaylistFragment musicCardDailyPlaylistFragment, int i) {
        this.$t = i;
        this.l1 = musicCardDailyPlaylistFragment;
        this.l0 = 0;
    }

    public ASListenerS15S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrollStateChanged$2(ASListenerS15S0200000_46 aSListenerS15S0200000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            EventBusWrapper.post(new C405830Fow(false));
        } else {
            EventBusWrapper.post(new C405830Fow(true));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrollStateChanged$3(ASListenerS15S0200000_46 aSListenerS15S0200000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((C1AG2) aSListenerS15S0200000_46.l0).LLLLL();
            T t2 = ((Ref.ObjectRef) aSListenerS15S0200000_46.l1).element;
            Intrinsics.checkNotNull(t2);
            recyclerView.removeOnScrollListener((RecyclerView.OnScrollListener) t2);
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS15S0200000_46 aSListenerS15S0200000_46, RecyclerView recyclerView, int i) {
        C2Feed c2FeedLIZLLL;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ViewComponent viewComponent = (ViewComponent) aSListenerS15S0200000_46.l0;
            RecyclerView recyclerView2 = (RecyclerView) aSListenerS15S0200000_46.l1;
            C1B6L c1b6l = viewComponent.j;
            if (c1b6l != null) {
                ItemImgDisplayManager.LJ(false);
                if (recyclerView2 != null) {
                    TimonTransmit.android_view_View_removeCallbacks(recyclerView2, c1b6l);
                }
                viewComponent.j = null;
            }
            if (ItemImgDisplayManager.LIZ()) {
                ItemImgDisplayManager.LJIIIZ(PreloadTriggerType.Idle);
                return;
            } else {
                ((ViewComponent) aSListenerS15S0200000_46.l0).LJJ();
                return;
            }
        }
        if (MLScrollPreloadAllCardVideoExperiments.LIZ() && (c2FeedLIZLLL = ((ViewComponent) aSListenerS15S0200000_46.l0).LIZLLL()) != null) {
            c2FeedLIZLLL.LIZLLL();
        }
        if (i != 1) {
            return;
        }
        C2203401B5j.LJFF();
    }

    public static final void onScrollStateChanged$1(ASListenerS15S0200000_46 aSListenerS15S0200000_46, RecyclerView recyclerView, int i) {
        String page;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Integer num = (Integer) aSListenerS15S0200000_46.l0;
        if (num != null && num.intValue() == 0 && i == 1) {
            MusicCardExtensionDialogContext pageContext = ((MusicCardDailyPlaylistFragment) aSListenerS15S0200000_46.l1).getPageContext();
            if (pageContext == null || (page = pageContext.a) == null) {
                page = MusicCardPlaylistPage.PAGE_FEED_TODAY_PLAYLIST.getPage();
            }
            Intrinsics.checkNotNullParameter(page, "page");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("page", page);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("today_playlist_drag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logMusicCardPlaylistDialogDrag", "(Ljava/lang/String;)V", "0");
            recyclerView.setOnScrollListener(null);
        }
        aSListenerS15S0200000_46.l0 = Integer.valueOf(i);
    }

    public static final void onScrolled$1(ASListenerS15S0200000_46 aSListenerS15S0200000_46, RecyclerView recyclerView, int i, int i2) {
        QArchLiveData<Integer> qArchLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C1686390tsQ c1686390tsQLIZJ = ((ViewComponent) aSListenerS15S0200000_46.l0).LIZJ();
        if (c1686390tsQLIZJ != null && (qArchLiveData = c1686390tsQLIZJ.a) != null) {
            qArchLiveData.postValue(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrolled$3(ASListenerS15S0200000_46 aSListenerS15S0200000_46, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C1AG2) aSListenerS15S0200000_46.l0).LLLLL();
        T t2 = ((Ref.ObjectRef) aSListenerS15S0200000_46.l1).element;
        Intrinsics.checkNotNull(t2);
        recyclerView.removeOnScrollListener((RecyclerView.OnScrollListener) t2);
    }

    public static final void onScrolled$2(ASListenerS15S0200000_46 aSListenerS15S0200000_46, RecyclerView recyclerView, int i, int i2) {
        String string;
        boolean z;
        Object tag;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        AppBarLayout appBarLayout = ((C1B1C) aSListenerS15S0200000_46.l0).d;
        if (appBarLayout != null && (tag = appBarLayout.getTag()) != null) {
            string = tag.toString();
        } else {
            string = null;
        }
        if (TextUtils.equals(string, "close")) {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) aSListenerS15S0200000_46.l1;
            if (recyclerView.computeVerticalScrollOffset() == 0) {
                z = true;
            } else {
                z = false;
            }
            doubleBallSwipeRefreshLayout.setEnabled(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrolled$0(Y.ASListenerS15S0200000_46 r12, androidx.recyclerview.widget.RecyclerView r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS15S0200000_46.onScrolled$0(Y.ASListenerS15S0200000_46, androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
