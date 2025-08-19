package X;

import com.ss.android.ugc.aweme.socialnotice.cache.NoticeCacheRefreshController;
import com.ss.android.ugc.aweme.socialnotice.cache.NoticeListCacheManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeListCacheOptExperiment;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Fy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class CallableC20277914Fy<V> implements Callable {
    public static final CallableC20277914Fy<V> a = new CallableC20277914Fy<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C14G2 c14g2 = (C14G2) NoticeListCacheManager.LIZ.getValue();
        C20277814Fx target = NoticeListCacheManager.LIZIZ();
        c14g2.getClass();
        Intrinsics.checkNotNullParameter(target, "target");
        C14G1.LIZ(new ALambdaS513S0200000_40(c14g2, target, 46));
        String[] stringArray = C434801fr.LIZ("notice_list_operation_record", true).getStringArray("deleted_notice", new String[0]);
        Intrinsics.checkNotNull(stringArray);
        for (String str : stringArray) {
            Lazy lazy = NoticeListCacheManager.LIZ;
            Intrinsics.checkNotNull(str);
            NoticeListCacheManager.LIZ(str);
        }
        NoticeCacheRefreshController noticeCacheRefreshController = (NoticeCacheRefreshController) NoticeListCacheManager.LIZLLL.getValue();
        noticeCacheRefreshController.LIZIZ = true;
        Runnable runnable = noticeCacheRefreshController.LIZ;
        if (runnable != null) {
            noticeCacheRefreshController.LIZ(runnable);
        }
        if (!((Boolean) NoticeListCacheOptExperiment.LIZ.getValue()).booleanValue()) {
            C20277814Fx c20277814FxLIZIZ = NoticeListCacheManager.LIZIZ();
            C14G2 target2 = (C14G2) NoticeListCacheManager.LIZ.getValue();
            c20277814FxLIZIZ.getClass();
            Intrinsics.checkNotNullParameter(target2, "target");
            C14G1.LIZ(new ALambdaS513S0200000_40(c20277814FxLIZIZ, target2, 46));
        }
        return Unit.INSTANCE;
    }
}
