package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.search.abtest.experiment.DetailSearchBarAndBoxFixExp;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarViewVisModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hm5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1221180hm5 implements Runnable {
    public CallbackRunnable _d_p;
    public int a = ((C1217780hgb) DetailSearchBarAndBoxFixExp.LIZIZ.getValue()).LIZ();
    public final /* synthetic */ C1221160hm3 b;
    public final /* synthetic */ QUIManager c;
    public final /* synthetic */ QModel d;

    @Override // java.lang.Runnable
    public final void run() {
        Boolean boolValueOf;
        VideoItemParams videoItemParams;
        Aweme aweme;
        C1221190hm6 c1221190hm6LJJIJL;
        Aweme aweme2;
        FeedEntryModule feedEntryModule;
        String strLJJII;
        FeedEntryModule feedEntryModule2;
        String strLJJII2;
        final String aid;
        C1221200hm7 c1221200hm7;
        C1679350th4 c1679350th4;
        VideoItemParams videoItemParams2;
        Context context;
        int i = this.a;
        if (i > 0) {
            this.a = i - 1;
            QExecutor.INSTANCE.main().post(this);
            return;
        }
        C1221160hm3 c1221160hm3 = this.b;
        String aid2 = null;
        if (c1221160hm3.d == null) {
            QUIManager qUIManager = this.c;
            if (qUIManager != null) {
                context = qUIManager.context();
            } else {
                context = null;
            }
            c1221160hm3.d = C2019407or.LIZ(context);
        }
        final FeedSearchBarViewVisModel feedSearchBarViewVisModel = this.b.d;
        if (feedSearchBarViewVisModel != null) {
            QModel qModel = this.d;
            if ((qModel instanceof VideoItemParams) && (videoItemParams2 = (VideoItemParams) qModel) != null) {
                c1221190hm6LJJIJL = videoItemParams2.LJJIJL();
                aweme2 = videoItemParams2.getAweme();
            } else {
                c1221190hm6LJJIJL = null;
                aweme2 = null;
            }
            String[] strArr = new String[2];
            if (c1221190hm6LJJIJL != null && (c1679350th4 = c1221190hm6LJJIJL.LIZ) != null) {
                feedEntryModule = c1679350th4.LIZIZ;
            } else {
                feedEntryModule = null;
            }
            if ((feedEntryModule instanceof FeedEntryModule) && feedEntryModule != null) {
                strLJJII = feedEntryModule.LJJII();
            } else {
                strLJJII = null;
            }
            strArr[0] = strLJJII;
            if (c1221190hm6LJJIJL != null && (c1221200hm7 = c1221190hm6LJJIJL.LIZIZ) != null) {
                feedEntryModule2 = c1221200hm7.LIZIZ;
            } else {
                feedEntryModule2 = null;
            }
            if ((feedEntryModule2 instanceof FeedEntryModule) && feedEntryModule2 != null) {
                strLJJII2 = feedEntryModule2.LJJII();
            } else {
                strLJJII2 = null;
            }
            strArr[1] = strLJJII2;
            final List barMsg = CollectionsKt__CollectionsKt.listOf((Object[]) strArr);
            Intrinsics.checkNotNullParameter(barMsg, "barMsg");
            if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.07oq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<C2002607m9> value = feedSearchBarViewVisModel.Yk1().getValue();
                        if (value == null) {
                            value = new ArrayList<>();
                        }
                        value.add(new C2002607m9(aid, barMsg));
                        if (value.size() > 8) {
                            CollectionsKt__MutableCollectionsKt.removeFirstOrNull(value);
                        }
                        feedSearchBarViewVisModel.Yk1().setValue(value);
                    }
                });
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bar distributeBottomVideoGroupBindFinish");
        FeedSearchBarViewVisModel feedSearchBarViewVisModel2 = this.b.d;
        if (feedSearchBarViewVisModel2 != null) {
            boolValueOf = Boolean.valueOf(feedSearchBarViewVisModel2.b);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        QModel qModel2 = this.d;
        if ((qModel2 instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel2) != null && (aweme = videoItemParams.getAweme()) != null) {
            aid2 = aweme.getAid();
        }
        sb.append(aid2);
        StringBuilderCache.release(sb);
    }

    public RunnableC1221180hm5(C1221160hm3 c1221160hm3, QUIManager qUIManager, QModel qModel) {
        this.b = c1221160hm3;
        this.c = qUIManager;
        this.d = qModel;
    }
}
