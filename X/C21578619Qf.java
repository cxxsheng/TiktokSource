package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.experiment.SearchFeedBarScrollBackKeepWordFixExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.CommonPrioritySearchBarModel;
import kotlin.Lazy;

/* renamed from: X.19Qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21578619Qf {
    public static CommonPrioritySearchBarModel LIZ(Aweme aweme, InterfaceC20352514dc interfaceC20352514dc, String str) {
        String aid;
        String strRelease;
        String requestId;
        String aid2;
        if (SearchFeedBarScrollBackKeepWordFixExperiment.LIZ().getLruCacheFixEnable() && aweme != null && (aid = aweme.getAid()) != null && aid.length() > 0) {
            String aid3 = null;
            if (SearchFeedBarScrollBackKeepWordFixExperiment.LIZ().getLruCacheKey()) {
                if (aweme != null) {
                    requestId = aweme.getRequestId();
                } else {
                    requestId = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create: imprId: ");
                sb.append(requestId);
                sb.append(", cacheKey: ");
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                sb.append(aid2);
                sb.append('_');
                sb.append(str);
                sb.append('_');
                sb.append(requestId);
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                if (aweme != null) {
                    aid3 = aweme.getAid();
                }
                sb2.append(aid3);
                sb2.append('_');
                sb2.append(str);
                sb2.append('_');
                sb2.append(requestId);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                if (aweme != null) {
                    aid3 = aweme.getAid();
                }
                sb3.append(aid3);
                sb3.append('_');
                sb3.append(str);
                strRelease = StringBuilderCache.release(sb3);
            }
            if (SearchFeedBarScrollBackKeepWordFixExperiment.LIZ().getLruCachePutOpt() && C21578319Qc.LIZIZ(aweme) == null) {
                return new CommonPrioritySearchBarModel(interfaceC20352514dc);
            }
            Lazy<LruCache<String, CommonPrioritySearchBarModel>> lazy = CommonPrioritySearchBarModel.LJFF;
            CommonPrioritySearchBarModel commonPrioritySearchBarModel = lazy.getValue().get(strRelease);
            if (commonPrioritySearchBarModel == null) {
                CommonPrioritySearchBarModel commonPrioritySearchBarModel2 = new CommonPrioritySearchBarModel(interfaceC20352514dc);
                lazy.getValue().put(strRelease, commonPrioritySearchBarModel2);
                return commonPrioritySearchBarModel2;
            }
            return commonPrioritySearchBarModel;
        }
        return new CommonPrioritySearchBarModel(interfaceC20352514dc);
    }
}
