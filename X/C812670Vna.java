package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.videonotes.SearchVideoNoteEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Vna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812670Vna extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C812670Vna(SmartImageView itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 554));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 553));
    }

    public final SearchVideoNoteEvent h2(String str) {
        Aweme aweme;
        String searchParams;
        FeedParam feedParamLJJ;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FragmentActivity fragmentActivityLIZ = C812660VnZ.LIZ(context);
        String authorUid = null;
        if (fragmentActivityLIZ == null) {
            return null;
        }
        VideoItemParams videoItemParams = C812640VnX.LIZ(fragmentActivityLIZ).a;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        SearchJson searchJson = SearchJson.LIZ;
        VideoItemParams videoItemParams2 = (VideoItemParams) this.b.getValue();
        if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        } else {
            searchParams = null;
        }
        searchJson.getClass();
        JSONObject jSONObjectLJ = SearchJson.LJ(searchParams);
        SearchVideoNoteEvent searchVideoNoteEvent = new SearchVideoNoteEvent(str);
        searchVideoNoteEvent.enterFrom("general_search");
        SearchVideoNoteEvent searchVideoNoteEvent2 = searchVideoNoteEvent;
        searchVideoNoteEvent2.appendCustomParams("button_type", "click_image");
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        searchVideoNoteEvent2.appendCustomParams("author_id", authorUid);
        searchVideoNoteEvent2.LJIL(jSONObjectLJ.optString("search_id"));
        searchVideoNoteEvent2.searchKeyword(jSONObjectLJ.optString("search_keyword"));
        searchVideoNoteEvent2.LJJ(jSONObjectLJ.optString("search_result_id"));
        searchVideoNoteEvent2.rank(Integer.valueOf(jSONObjectLJ.optInt("rank")));
        return searchVideoNoteEvent2;
    }
}
