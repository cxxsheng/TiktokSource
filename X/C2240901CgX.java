package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MineCommentResponse;
import com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CgX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240901CgX extends AbsNoticeDataSource<MineCommentResponse> {
    public long LJIIIZ;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource
    public final String LJFF() {
        return "type_net_mine_comment";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2240901CgX() {
        super(14, -101);
        Lazy lazy = NoticeConstantsHelper.LIZ;
        LIZ(new InterfaceC2240921CgZ<MineCommentResponse>() { // from class: X.1CgV
            @Override // X.InterfaceC2240921CgZ
            public final void onError(int i) {
            }

            @Override // X.InterfaceC2240921CgZ
            public final Object LIZ(int i, Object obj, String str) {
                MineCommentResponse response = (MineCommentResponse) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                if (i != 1) {
                    if (i == 4) {
                        List<BaseNotice> items = response.getItems();
                        if (items != null && !items.isEmpty()) {
                            this.LIZ.getClass();
                            this.LIZ.LJIIIZ = response.minTime;
                        } else {
                            response.hasMore = false;
                            return response;
                        }
                    }
                } else {
                    List<CommentNotice> list = response.items;
                    if (list != null && !list.isEmpty()) {
                        this.LIZ.getClass();
                        this.LIZ.LJIIIZ = response.minTime;
                        return response;
                    }
                }
                return response;
            }
        });
        LIZ(new C14G7(14));
    }

    public final void LJI() {
        Observable<MineCommentResponse> observableError;
        try {
            observableError = C158T.b.getMineComment(this.LJIIIZ, 20);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.api.not4", "gmin1com1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            observableError = Observable.error(e);
        }
        Single singleFromObservable = Single.fromObservable(observableError);
        Intrinsics.checkNotNullExpressionValue(singleFromObservable, "fromObservable(...)");
        this.LJFF = LJ(AbsNoticeDataSource.LIZJ(LIZLLL(singleFromObservable)));
    }
}
