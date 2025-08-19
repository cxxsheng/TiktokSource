package X;

import android.app.Activity;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879920YXb {
    public final Activity LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public String LJII;

    public final void LIZJ() {
        this.LIZIZ = 0;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = 0L;
        this.LJI = 0L;
        this.LJII = "unknown";
    }

    public final void LIZ() {
        int i = this.LIZIZ;
        if (i == 2) {
            this.LJ = SystemClock.uptimeMillis();
            this.LIZIZ = 3;
            if (Intrinsics.areEqual(this.LJII, "video_page")) {
                LIZIZ();
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        this.LJI = SystemClock.uptimeMillis();
        this.LIZIZ = 5;
        LIZIZ();
    }

    public final void LIZIZ() throws JSONException {
        String keyword;
        int index;
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        Activity activity = this.LIZ;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        companion.getClass();
        SearchResultParam value = SearchIntermediateViewModel.Companion.LIZIZ((FragmentActivity) activity).pl1().getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("click_2_create", this.LIZLLL - this.LIZJ);
        jSONObject.put("create_2_play", this.LJ - this.LIZLLL);
        jSONObject.put("click_2_play", this.LJ - this.LIZJ);
        jSONObject.put("resume_2_play", this.LJI - this.LJFF);
        if (value == null || (keyword = value.getKeyword()) == null) {
            keyword = "";
        }
        jSONObject.put("keyword", keyword);
        if (value != null) {
            index = value.getIndex();
        } else {
            index = 0;
        }
        jSONObject.put("page_index", index);
        LIZJ();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_detail_video_play", jSONObject, "com.ss.android.ugc.aweme.search.monitor.SearchDetailPageMonitor", "com.ss.android.ugc.aweme.search.monitor.SearchDetailPageMonitor$StateController", "report", "()V", "0");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(state=");
        sb.append(this.LIZIZ);
        sb.append(", searchVideoClickTime=");
        sb.append(this.LIZJ);
        sb.append(", detailOnCreateTime=");
        sb.append(this.LIZLLL);
        sb.append(", detailVideoRenderTime=");
        sb.append(this.LJ);
        sb.append(", searchActivityResumeTime=");
        sb.append(this.LJFF);
        sb.append(", searchVideoRenderTime=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C879920YXb(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LJII = "unknown";
    }
}
