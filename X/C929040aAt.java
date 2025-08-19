package X;

import android.view.View;
import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929040aAt extends C1348700l5l {
    public static final /* synthetic */ int w = 0;
    public final C929030aAs u = new InterfaceC21603719Zw() { // from class: X.0aAs
        @Override // X.InterfaceC21603719Zw
        public boolean interceptTurnProfile(QContext qContext, QModel qModel, Aweme aweme, int i) {
            return false;
        }

        @Override // X.InterfaceC21603719Zw
        public void onBindAvatar(QContext qContext, QModel qModel, Aweme aweme) {
        }

        @Override // X.InterfaceC21603719Zw
        public void onProcessUnFollowAction(QContext qContext, QModel qModel, Aweme aweme) {
        }

        @Override // X.InterfaceC21603719Zw, X.InterfaceC547400LSd
        public Map<String, Integer> providePriorityInfo() {
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC21603719Zw, X.InterfaceC547400LSd
        public Map<String, String> providePrioritySceneInfo() {
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC21603719Zw
        public void afterAsyncBind(QContext qContext, QModel qModel, Aweme aweme, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        @Override // X.InterfaceC21603719Zw
        public void onProcessFollowAction(QContext qContext, QModel qModel, Aweme aweme, String enterMethod) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        }

        @Override // X.InterfaceC21603719Zw
        public boolean interceptAvatarClick(View view, QContext qContext, QModel qModel, Aweme aweme) {
            if (view != null) {
                view.getId();
            }
            return false;
        }
    };
    public final C1328500kZB v = new InterfaceC1328530kZE() { // from class: X.0kZB
        @Override // X.InterfaceC1328530kZE
        public boolean disableSendDiggUpdateFailedEvent() {
            return false;
        }

        @Override // X.InterfaceC1328530kZE
        public boolean disableSendDiggViewClickEvent() {
            return false;
        }

        @Override // X.InterfaceC1328530kZE, X.InterfaceC547400LSd
        public Map<String, Integer> providePriorityInfo() {
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC1328530kZE, X.InterfaceC547400LSd
        public Map<String, String> providePrioritySceneInfo() {
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC1328530kZE
        public void onDiggClick(Aweme aweme, String eventType) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
        }

        @Override // X.InterfaceC1328530kZE
        public void onUnDiggClick(Aweme aweme, String eventType) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
        }

        @Override // X.InterfaceC1328530kZE
        public void onDiggFailed(QContext qContext, QModel qModel, Aweme aweme, String str) {
            C1328510kZC.LIZIZ(qContext, qModel, aweme, str);
        }

        @Override // X.InterfaceC1328530kZE
        public void onDiggSuccess(QContext qContext, QModel qModel, Aweme aweme, String str, Pair<String, Integer> pair) {
            C1328510kZC.LIZJ(qContext, qModel, aweme, str, pair);
        }

        @Override // X.InterfaceC1328530kZE
        public void onDiggRequest(int i, QContext qContext, QModel qModel, Aweme aweme, String str) {
            Intrinsics.checkNotNullParameter(qContext, "qContext");
        }

        @Override // X.InterfaceC1328530kZE
        public boolean sendCustomDiggRequest(QContext qContext, QModel qModel, Aweme aweme, boolean z, Function1<? super Throwable, Unit> function1) {
            C1328510kZC.LIZLLL(qContext, function1);
            return false;
        }

        @Override // X.InterfaceC1328530kZE
        public boolean interceptDiggClick(QContext qContext, QModel qModel, Aweme aweme, boolean z, String enterMethod) {
            Intrinsics.checkNotNullParameter(qContext, "qContext");
            Intrinsics.checkNotNullParameter(qModel, "qModel");
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            return false;
        }
    };

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC21603719Zw.class, this.u);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1328530kZE.class, this.v);
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC21603719Zw.class, this.u);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1328530kZE.class, this.v);
        }
    }
}
