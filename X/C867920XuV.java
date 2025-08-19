package X;

import android.view.View;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.SearchAdFeedbackMobEvent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0XuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867920XuV implements ICommercializeFlowFeedCallback {
    public final /* synthetic */ SearchMixAdVideoViewHolder LIZ;

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void LIZIZ() {
        this.LIZ.f7();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final boolean LIZJ() {
        return C0Y1L.LIZIZ().LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final InterfaceC877540YNx LIZLLL() {
        final SearchMixAdVideoViewHolder searchMixAdVideoViewHolder = this.LIZ;
        return new InterfaceC877540YNx() { // from class: X.0XuU
            @Override // X.InterfaceC877540YNx
            public final void LIZ(String eventName) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                SearchAdFeedbackMobEvent searchAdFeedbackMobEvent = new SearchAdFeedbackMobEvent(eventName);
                searchAdFeedbackMobEvent.LJLJL(searchMixAdVideoViewHolder.b, searchMixAdVideoViewHolder.LJJJIL());
                searchAdFeedbackMobEvent.post();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void LJI() {
        this.LIZ.L3();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final int LJJIJIIJI() {
        return C0Y1L.LIZIZ().LJFF;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void LLLLII() {
        C0Y1L.LIZIZ().LJ = false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final JSONObject getSearchParams() {
        return this.LIZ.X7;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void pauseVideo() {
        this.LIZ.pauseVideo();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void LJFF() {
        C0Y1L.LIZIZ().LIZLLL = true;
        C0Y1L.LIZIZ().LJ = true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final long getCurrentPosition() {
        return this.LIZ.U4.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final String getEventType() {
        String str = this.LIZ.p1;
        Intrinsics.checkNotNullExpressionValue(str, "getEventType(...)");
        return str;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final String getSearchId() {
        return this.LIZ.LJJJIL().LJIIL;
    }

    public C867920XuV(SearchMixAdVideoViewHolder searchMixAdVideoViewHolder) {
        this.LIZ = searchMixAdVideoViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.O4(aweme);
    }
}
