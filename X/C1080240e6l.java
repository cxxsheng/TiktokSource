package X;

import android.content.Context;
import bolts.Task;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.movie.view.FeedMvTagView;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0e6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080240e6l {
    public static final /* synthetic */ int LJFF = 0;
    public final FeedMvTagView LIZ;
    public Aweme LIZIZ;
    public String LIZJ;
    public JSONObject LIZLLL;
    public final Context LJ;

    public C1080240e6l(FeedMvTagView feedMvTagView, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = feedMvTagView;
        this.LJ = context;
    }

    public final void LIZ(final Aweme aweme, final String eventName) {
        String strOptString;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject = this.LIZLLL;
        if (jSONObject == null) {
            strOptString = "";
        } else {
            strOptString = jSONObject.optString("request_id");
        }
        final LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        Task.call(new Callable() { // from class: X.0e6k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String id;
                String str = eventName;
                C1289540jYL c1289540jYL = new C1289540jYL();
                c1289540jYL.LIZIZ("log_pb", C1972707hK.LIZ.LIZ(logPbBean));
                c1289540jYL.LIZIZ("author_id", aweme.getAuthorUid());
                c1289540jYL.LIZIZ("group_id", aweme.getAid());
                c1289540jYL.LIZIZ("enter_from", this.LIZJ);
                AnchorInfo anchorInfo = aweme.getAnchorInfo();
                if (anchorInfo != null) {
                    id = anchorInfo.getId();
                } else {
                    id = null;
                }
                c1289540jYL.LIZIZ("mv_id", id);
                c1289540jYL.LIZIZ("anchor_type", "mv_page");
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.movie.utils.MovieTagHelper", "com.ss.android.ugc.aweme.movie.utils.MovieTagHelper$mobShowOrClickTag$1", "call", "()Ljava/lang/Object;", "0");
                return null;
            }
        }, MobClickHelper.getExecutorService());
    }
}
