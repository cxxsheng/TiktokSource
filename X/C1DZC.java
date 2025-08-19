package X;

import Y.ACallableS12S2100000_48;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import java.util.HashSet;
import java.util.concurrent.Callable;

/* renamed from: X.1DZC, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1DZC implements IAVPublishService.LiveThumCallback {
    public final HashSet<String> LIZ = new HashSet<>();
    public final /* synthetic */ C1DZA LIZIZ;

    public C1DZC(C1DZA c1dza) {
        this.LIZIZ = c1dza;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService.LiveThumCallback
    public final void publishSuccess(final String str) {
        Task.call(new Callable() { // from class: X.1DZB
            @Override // java.util.concurrent.Callable
            public final Object call() {
                PostAwemeAdapter awemeAdapter;
                C1DZC c1dzc = this.a;
                String str2 = str;
                c1dzc.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mLiveThumCallback.publishSuccess, liveId is ");
                sb.append(str2);
                C1DZ7.LIZ(StringBuilderCache.release(sb));
                PostTabFragment2 postTabFragment2LIZ = c1dzc.LIZIZ.LIZ();
                if (postTabFragment2LIZ == null) {
                    C1DZ7.LIZIZ("mLiveThumCallback.publishSuccess, fragment null");
                } else {
                    if (TextUtils.isEmpty(str2)) {
                        C1DZ7.LIZIZ("mLiveThumCallback.publishSuccess, invalid params");
                        return null;
                    }
                    c1dzc.LIZ.add(str2);
                    c1dzc.LIZIZ.getClass();
                    C2262321DZz c2262321DZz = postTabFragment2LIZ.E;
                    if (c2262321DZz != null && (awemeAdapter = c2262321DZz.getAwemeAdapter()) != null && awemeAdapter.c(str2, true)) {
                        boolean zTryRefreshList = postTabFragment2LIZ.tryRefreshList();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("refresh post list on publish success, result is ");
                        sb2.append(zTryRefreshList);
                        C1DZ7.LIZIZ(StringBuilderCache.release(sb2));
                        InterfaceC2262521DaJ interfaceC2262521DaJLJ = postTabFragment2LIZ.KV().LJ();
                        if (interfaceC2262521DaJLJ != null) {
                            interfaceC2262521DaJLJ.zh();
                            return null;
                        }
                    }
                }
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService.LiveThumCallback
    public final void onCallback(String str, String str2) {
        Task.call(new ACallableS12S2100000_48(this, str, str2, 3), Task.UI_THREAD_EXECUTOR);
    }
}
