package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemenotice.api.NoticeApi;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeLogger$ListLogger;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867540yab {
    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    public static final void LIZIZ(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markRead|groupId=");
        sb.append(i);
        sb.append(",unreadCount=");
        sb.append(i2);
        IMLog.i(StringBuilderCache.release(sb));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (i == 59 || i == 438) {
                NoticeManager.LIZ("GeneralUtils_markRead2", i);
                IMInternalProxy.get().getNoticeService().LIZIZ(i2);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        IMLog2.INSTANCE.getDelegate().logPostUnread(i, -1, "GeneralUtils markRead");
        EventBusWrapper.post(new NotificationIndicator("GenalUtils_markRead", i, -1));
    }

    public static final void LIZ(final AbstractC1861480yQp interact, final int i, final String sessionID, final long j) {
        Intrinsics.checkNotNullParameter(interact, "interact");
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Integer numValueOf = Integer.valueOf(i);
        NoticeApi noticeApi = C158S.b;
        C158S.LIZLLL(numValueOf.intValue(), 20).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<NoticeResponse>() { // from class: X.14v7
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                C20460614v3.LIZIZ(interact);
            }

            @Override // io.reactivex.Observer
            public final void onNext(NoticeResponse notice) {
                Intrinsics.checkNotNullParameter(notice, "notice");
                NoticeLogger$ListLogger.LJFF(i, sessionID);
                C20461414vB.LIZLLL(i, j / 1000);
            }
        });
    }
}
