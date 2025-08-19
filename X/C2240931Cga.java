package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeCountClearBadCaseOpt;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeVHDeserializeMobParamOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240931Cga extends AbsNoticeDataSource<NoticeResponse> {
    public final C2241141Cgv LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource
    public final String LJFF() {
        return "type_net_notice";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2240931Cga(C2241141Cgv nCtx) {
        super(66, -3);
        Intrinsics.checkNotNullParameter(nCtx, "nCtx");
        Lazy lazy = NoticeConstantsHelper.LIZ;
        this.LJIIIZ = nCtx;
        LIZ(new InterfaceC2240921CgZ<NoticeResponse>() { // from class: X.159l
            @Override // X.InterfaceC2240921CgZ
            public final void onError(int i) {
            }

            @Override // X.InterfaceC2240921CgZ
            public final Object LIZ(int i, Object obj, String str) {
                NoticeResponse response = (NoticeResponse) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                if (i != 1) {
                    if (i == 4) {
                        List<BaseNotice> list = response.items;
                        if (list != null && !list.isEmpty()) {
                            C2240931Cga c2240931Cga = this.LIZ;
                            c2240931Cga.LJIIJ = response.maxTime;
                            c2240931Cga.LJIIJJI = response.minTime;
                        } else {
                            response.hasMore = false;
                            return response;
                        }
                    }
                } else {
                    List<BaseNotice> list2 = response.items;
                    if (list2 != null && !list2.isEmpty()) {
                        C2240931Cga c2240931Cga2 = this.LIZ;
                        c2240931Cga2.LJIIJ = response.maxTime;
                        c2240931Cga2.LJIIJJI = response.minTime;
                        return response;
                    }
                }
                return response;
            }
        });
        if (NoticeVHDeserializeMobParamOptExperiment.LIZ()) {
            LIZ(new C14G6());
        }
        LIZ(new C116Z());
        LIZ(new C194878116b());
        if (NoticeCountClearBadCaseOpt.LIZ()) {
            LIZ(new C158M(-3));
        }
    }

    public final void LJI(String str) {
        Observable<NoticeResponse> observableError;
        long j = this.LJIIJ;
        long j2 = this.LJIIJJI;
        Lazy lazy = NoticeConstantsHelper.LIZ;
        C2241281Ch9.LJI(j, j2, -3, 0, 0, -1, -1);
        try {
            observableError = C158T.b.getAggregateList(this.LJIIJ, this.LJIIJJI, 20, Long.parseLong(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.api.not4", "getNoticeAggregateList", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            observableError = Observable.error(e);
        }
        Single singleFromObservable = Single.fromObservable(observableError);
        Intrinsics.checkNotNullExpressionValue(singleFromObservable, "fromObservable(...)");
        this.LJFF = LJ(AbsNoticeDataSource.LIZJ(LIZLLL(singleFromObservable)));
    }
}
