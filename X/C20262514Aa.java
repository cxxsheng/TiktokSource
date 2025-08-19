package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.14Aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20262514Aa {
    public static final JSONArray LIZ(C146D provider) throws JSONException {
        int i;
        IFeedViewHolder iFeedViewHolder;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Object objLIZIZ = provider.LIZIZ();
        IFeedDataContext iFeedDataContextFeedDataContext = null;
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext();
        }
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < 5; i2++) {
            jSONArray.put(-1);
        }
        if (iFeedDataContextFeedDataContext == null) {
            return jSONArray;
        }
        int currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition();
        int i3 = 0;
        do {
            Aweme item = iFeedDataContextFeedDataContext.getItem(currentPosition);
            if (item == null) {
                i = -1;
            } else if (item.isLive()) {
                if (item.isAd() && AwemeAdRankUtilsKt.LIZ(item)) {
                    i = 5;
                } else if (item.isAd()) {
                    i = 4;
                } else {
                    i = 3;
                }
            } else if (item.isAd() && AwemeAdRankUtilsKt.LIZ(item)) {
                i = 2;
            } else if (item.isAd()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONArray.put(i3, i);
            currentPosition--;
            i3++;
        } while (i3 < 5);
        return jSONArray;
    }

    public static final void LIZIZ(String modelName, String msg) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("model: ");
        sb.append(modelName);
        sb.append(", msg: ");
        sb.append(msg);
        AdALogHelper.LIZIZ("AdPTYFeedComponent", StringBuilderCache.release(sb));
    }
}
