package X;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.comment.OfflineCommentKeva;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dE5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046340dE5 implements InterfaceC1049870dJm {
    @Override // X.InterfaceC1049870dJm
    public final boolean LIZLLL() {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1049870dJm
    public final boolean LIZ() {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            OfflineReportEvent.LJJLIIIJL = 0;
            return true;
        }
        OfflineReportEvent.LJJLIIIJL = 1;
        return false;
    }

    @Override // X.InterfaceC1049870dJm
    public final void LIZIZ(C1049840dJj params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC1049870dJm
    public final Task<CommentItemList> LIZJ(C1049840dJj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return Task.call(new Callable() { // from class: X.0dcL
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Gson gson = new Gson();
                Lazy lazy = OfflineCommentKeva.LIZ;
                String aid = OfflineKevaUtils.LJFF();
                Intrinsics.checkNotNullParameter(aid, "aid");
                String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_comment_keva", 1).getString(aid, "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                CommentItemList commentItemList = (CommentItemList) GsonProtectorUtils.fromJson(gson, string, CommentItemList.class);
                List<? extends Comment> list = commentItemList.items;
                if (list != null) {
                    Integer numValueOf = Integer.valueOf(list.size());
                    Intrinsics.checkNotNull(numValueOf);
                    OfflineReportEvent.LJJLIIIJJIZ = numValueOf.intValue();
                    return commentItemList;
                }
                OfflineReportEvent.LJJLIIIJJIZ = 0;
                return commentItemList;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
