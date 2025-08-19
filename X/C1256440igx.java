package X;

import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interfaces.IPreloadHelper;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NotImplementedError;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0igx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256440igx {
    @JvmStatic
    public static String LIZIZ(Intent intent) {
        String stringExtra = intent.getStringExtra("refer");
        String stringExtra2 = intent.getStringExtra("enter_from");
        if (TextUtils.equals(stringExtra, "page_challenge_mention")) {
            if (!TextUtils.isEmpty(stringExtra2)) {
                return stringExtra2;
            }
        } else if (stringExtra == null) {
            return stringExtra2;
        }
        return stringExtra;
    }

    @JvmStatic
    public static C1256410igu LIZ(String str) {
        switch (str.hashCode()) {
            case -1335224239:
                if (!str.equals("detail")) {
                    return null;
                }
                return new C1256410igu(str, new C1256480ih1());
            case -1030905023:
                if (!str.equals("recommend_feed")) {
                    return null;
                }
                return new C1256410igu(str, new C1256500ih3());
            case -263316245:
                if (!str.equals("mix_search")) {
                    return null;
                }
                return new C1256410igu(str, new IPreloadHelper<Object>() { // from class: X.0ih0
                    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
                    public final Object getResult(long j) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
                    public final boolean isSameRequest(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("An operation is not implemented: ");
                        sb.append("Not yet implemented");
                        throw new NotImplementedError(StringBuilderCache.release(sb));
                    }

                    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
                    public final void preload(final Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (params.length == 0) {
                            return;
                        }
                        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0YSY
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                                    try {
                                        Object obj = params[0];
                                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.model.SearchResultParam");
                                        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJJJ((SearchResultParam) obj);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.SearchPreloadHelper$preload$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        CrashlyticsWrapper.catchException(e);
                                    }
                                }
                            }
                        });
                    }
                });
            case 855642572:
                if (!str.equals("detail_batch")) {
                    return null;
                }
                return new C1256410igu(str, new C1256490ih2());
            default:
                return null;
        }
    }
}
