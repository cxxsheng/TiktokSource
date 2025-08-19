package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.discover.IStarListApi;
import com.ss.android.ugc.aweme.discover.StarListHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20289014Kf extends C20265814Bh {
    public final C21607319aW d = new InterfaceC20267514By() { // from class: X.19aW
        @Override // X.InterfaceC20267514By
        public final void LIZIZ(DiggAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
        }

        @Override // X.InterfaceC20267514By
        public final void LJII(DiggAction action) {
            VideoItemParams videoItemParams;
            Intrinsics.checkNotNullParameter(action, "action");
            if (action == DiggAction.DIGG) {
                QModel qModel = this.LIZ.b;
                if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
                    FeedParam feedParamLJJ = videoItemParams.LJJ();
                    Aweme aweme = videoItemParams.getAweme();
                    if (feedParamLJJ != null && aweme != null) {
                        IStarListApi iStarListApi = StarListHelper.LIZ;
                        StarListHelper.LIZ(feedParamLJJ, aweme, new C20846816b9(1, feedParamLJJ.getChallengeId(), "", aweme.getAid(), aweme.getAuthorUid(), ""));
                    }
                }
            }
        }

        @Override // X.InterfaceC20267514By
        public final void LIZLLL(Aweme aweme, DiggAction diggAction) {
            C14A5.LJI(aweme, diggAction);
        }

        @Override // X.InterfaceC20267514By
        public final void LJFF(Aweme aweme, DiggAction diggAction) {
            C14A5.LJFF(aweme, diggAction);
        }

        @Override // X.InterfaceC20267514By
        public final void LJIIIIZZ(Aweme aweme, DiggAction diggAction) {
            C14A5.LIZIZ(aweme, diggAction);
        }

        @Override // X.InterfaceC20267514By
        public final void LIZ(Aweme aweme, DiggAction diggAction, Throwable th) {
            C14A5.LJ(aweme, diggAction);
        }

        @Override // X.InterfaceC20267514By
        public final void LJ(Aweme aweme, DiggAction diggAction, Throwable th) {
            C14A5.LIZ(aweme, diggAction);
        }

        @Override // X.InterfaceC20267514By
        public final void LIZJ(Aweme aweme, DiggAction diggAction, EventJsonBuilder eventJsonBuilder, String str, String str2) {
            C14A5.LIZLLL(aweme, diggAction, eventJsonBuilder, str, str2);
        }

        @Override // X.InterfaceC20267514By
        public final void LJI(Aweme aweme, DiggAction action, LikeVideoEvent event, String enterFrom, String enterMethod) {
            VideoItemParams videoItemParams;
            FeedParam feedParamLJJ;
            String str;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            QModel qModel = this.LIZ.b;
            if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (feedParamLJJ = videoItemParams.LJJ()) == null) {
                return;
            }
            event.LJJL = feedParamLJJ.getPreviousPage();
            event.LJJJLZIJ = feedParamLJJ.getPageType();
            event.LJJJJI(feedParamLJJ);
            event.LJIIIZ = feedParamLJJ.getCreationId();
            event.LJJIL = feedParamLJJ.getSearchId();
            event.LJJIZ = feedParamLJJ.getVsEnterFrom();
            event.LJJJ = feedParamLJJ.getVsEntranceType();
            event.LJJJI = feedParamLJJ.getVsSessionId();
            String vsResultId = feedParamLJJ.getVsResultId();
            if (vsResultId == null || vsResultId.length() <= 0) {
                vsResultId = aweme.getAid();
            }
            event.LJJJIL = vsResultId;
            event.LJJZZIII = feedParamLJJ.getFromGroupId();
            InterfaceC1067480dmB.h1.getClass();
            event.LJIJJ(C1067490dmC.LIZIZ(videoItemParams), new String[0]);
            event.LJJLIIIJ = enterMethod;
            if (action == DiggAction.DIGG) {
                event.LJJLI = feedParamLJJ.getPreviousPage();
                event.LJJZ = System.currentTimeMillis() - videoItemParams.LJJIJLIJ();
                event.LJJJJI = feedParamLJJ.getScene();
                if (feedParamLJJ.getAtVideo()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                event.LJLIIL = str;
            }
        }
    };

    @Override // X.C20265814Bh
    public final InterfaceC20267514By T() {
        return this.d;
    }
}
