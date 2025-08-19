package X;

import android.os.Message;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.157s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C205113157s implements Function0 {
    public final /* synthetic */ RedPointManager a;
    public final /* synthetic */ Message b;
    public final /* synthetic */ NoticeList c;
    public final /* synthetic */ FollowTabNoticeEvent d;

    public /* synthetic */ C205113157s(RedPointManager redPointManager, Message message, NoticeList noticeList, FollowTabNoticeEvent followTabNoticeEvent) {
        this.a = redPointManager;
        this.b = message;
        this.c = noticeList;
        this.d = followTabNoticeEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RedPointManager redPointManager = this.a;
        Message message = this.b;
        NoticeList noticeList = this.c;
        FollowTabNoticeEvent followTabNoticeEvent = this.d;
        redPointManager.getClass();
        RedPointManager.LJIILL(message, noticeList, followTabNoticeEvent);
        return null;
    }
}
