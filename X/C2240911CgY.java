package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MineDanmakuResponse;
import com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240911CgY extends AbsNoticeDataSource<MineDanmakuResponse> {
    public int LJIIIZ;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource
    public final String LJFF() {
        return "type_net_mine_danmaku";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2240911CgY() {
        super(15, -102);
        Lazy lazy = NoticeConstantsHelper.LIZ;
        LIZ(new InterfaceC2240921CgZ<MineDanmakuResponse>() { // from class: X.14GC
            @Override // X.InterfaceC2240921CgZ
            public final void onError(int i) {
            }

            @Override // X.InterfaceC2240921CgZ
            public final Object LIZ(int i, Object obj, String str) {
                MineDanmakuResponse response = (MineDanmakuResponse) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                int size = 0;
                if (i != 1) {
                    if (i == 4) {
                        List<BaseNotice> items = response.getItems();
                        if (items != null && !items.isEmpty()) {
                            C2240911CgY c2240911CgY = this.LIZ;
                            int i2 = c2240911CgY.LJIIIZ;
                            List<BaseNotice> items2 = response.getItems();
                            if (items2 != null) {
                                size = items2.size();
                            }
                            c2240911CgY.LJIIIZ = i2 + size;
                        } else {
                            response.setHasMore(false);
                            return response;
                        }
                    }
                } else {
                    List<BaseNotice> items3 = response.getItems();
                    if (items3 != null && !items3.isEmpty()) {
                        C2240911CgY c2240911CgY2 = this.LIZ;
                        List<BaseNotice> items4 = response.getItems();
                        if (items4 != null) {
                            size = items4.size();
                        }
                        c2240911CgY2.LJIIIZ = size;
                        return response;
                    }
                }
                return response;
            }
        });
        LIZ(new C14G7(15));
    }

    public final void LJI() {
        Observable<MineDanmakuResponse> observableError;
        try {
            observableError = C158T.b.getMineDanmaku(this.LJIIIZ, 20);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.api.not4", "gmin1dan", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            observableError = Observable.error(e);
        }
        Single singleFromObservable = Single.fromObservable(observableError);
        Intrinsics.checkNotNullExpressionValue(singleFromObservable, "fromObservable(...)");
        this.LJFF = LJ(AbsNoticeDataSource.LIZJ(LIZLLL(singleFromObservable)));
    }
}
