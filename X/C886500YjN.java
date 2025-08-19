package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendRequestData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YjN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886500YjN implements InterfaceC886480YjL {
    public final InterfaceC886530YjQ LIZ;

    @Override // X.InterfaceC886930Yk4
    public void onAttach() {
    }

    @Override // X.InterfaceC886930Yk4
    public void onDetach() {
    }

    public final String LJII() {
        String aid;
        LoadState loadState;
        String strLJIIIIZZ;
        SearchCommonMobParam searchCommonMobParamLIZ;
        C886180Yir value;
        PopularRecommendData popularRecommendData;
        PopularRecommendRequestData popularRecommendRequestDataLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Context(position=");
        sb.append(this.LIZ.getPosition());
        sb.append(", docType=");
        sb.append(this.LIZ.getDocType());
        sb.append(", alaSrc=");
        sb.append(this.LIZ.getAlaSrc());
        sb.append(", adStyleType=");
        sb.append(this.LIZ.LJJL());
        sb.append(", gid=");
        Aweme aweme = this.LIZ.getAweme();
        String str = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", fetchGid=");
        C886180Yir value2 = this.LIZ.LJJLIIIJJI().getValue();
        if (value2 != null) {
            loadState = value2.LIZ;
        } else {
            loadState = null;
        }
        if (loadState == LoadState.SUCCESS && (value = this.LIZ.LJJLIIIJJI().getValue()) != null && (popularRecommendData = value.LIZIZ) != null && (popularRecommendRequestDataLIZ = popularRecommendData.LIZ()) != null) {
            strLJIIIIZZ = popularRecommendRequestDataLIZ.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        sb.append(strLJIIIIZZ);
        sb.append(", searchId=");
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
            str = searchCommonMobParamLIZ.LIZ;
        }
        sb.append(str);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C886500YjN(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
    }

    @Override // X.InterfaceC886480YjL
    public final void d(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg: ");
        sb.append(msg);
        sb.append(", ");
        sb.append(LJII());
        C1181120gjT.LIZ("popular_recommend", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC886480YjL
    public final void e(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg: ");
        sb.append(msg);
        sb.append(", ");
        sb.append(LJII());
        C1181120gjT.LIZJ("popular_recommend", StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC886480YjL
    public final void i(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg: ");
        sb.append(msg);
        sb.append(", ");
        sb.append(LJII());
        C1181120gjT.LIZLLL("popular_recommend", StringBuilderCache.release(sb));
    }
}
