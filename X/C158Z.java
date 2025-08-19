package X;

import android.content.Context;
import android.os.Message;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.notice.NoticeServiceServiceImpl;
import com.ss.android.ugc.aweme.notice.api.INoticeService;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeDetailResponse;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.158Z, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C158Z implements INoticeService {
    public static final C158Z LIZIZ = new C158Z();
    public final /* synthetic */ INoticeService LIZ = NoticeServiceServiceImpl.LJJIJLIJ();

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final AbstractC1859050yMu LIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return this.LIZ.LIZ(sessionId);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LJ(AbstractC1859050yMu session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return this.LIZ.LJ(session);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LJFF(int i) {
        return this.LIZ.LJFF(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LJI(msg);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LJII(C157B countMessage) {
        Intrinsics.checkNotNullParameter(countMessage, "countMessage");
        return this.LIZ.LJII(countMessage);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LJIIIIZZ(SessionInteract session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return this.LIZ.LJIIIIZZ(session);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final InterfaceC1857280yK3 LJIIIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return this.LIZ.LJIIIZ(sessionId);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final List<InterfaceC1857280yK3> LJIIJ(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return this.LIZ.LJIIJ(keyword);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final List<AbstractC1859050yMu> LJIIJJI(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return this.LIZ.LJIIJJI(keyword);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final int LJIIL(InterfaceC1857280yK3 noticeSessionInteract) {
        Intrinsics.checkNotNullParameter(noticeSessionInteract, "noticeSessionInteract");
        return this.LIZ.LJIIL(noticeSessionInteract);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LJIILIIL(int i) {
        return this.LIZ.LJIILIIL(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final int LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final C470240IPj LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJIILLIIL(int i, BaseNotice notice) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        this.LIZ.LJIILLIIL(i, notice);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJIIZILJ(NotificationIndicator event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.LJIIZILJ(event);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJIJ(int i) {
        this.LIZ.LJIJ(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final Fragment LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJIJJ() {
        this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final String LJIJJLI(int i) {
        return this.LIZ.LJIJJLI(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJIL(ImageView backView) {
        Intrinsics.checkNotNullParameter(backView, "backView");
        this.LIZ.LJIL(backView);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final Pair<Integer, Boolean> LJJ() {
        return this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJI(long j) {
        this.LIZ.LJJI(j);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIFFI() {
        this.LIZ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJII(SessionInteract interact) {
        Intrinsics.checkNotNullParameter(interact, "interact");
        this.LIZ.LJJII(interact);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final String LJJIII(int i) {
        return this.LIZ.LJJIII(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIIJ(String str) {
        this.LIZ.LJJIIJ(str);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIIJZLJL(AbstractC1859050yMu session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ.LJJIIJZLJL(session);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final int LJJIIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return this.LIZ.LJJIIZ(sessionId);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIIZI() {
        this.LIZ.LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIJ(Context context, String forwardId, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(forwardId, "forwardId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LJJIJ(context, forwardId, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final Observable<NoticeDetailResponse> LJJIJIIJI(List<C0G0G> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJJIJIIJI(model);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final void LJJIJIIJIL(AbstractC205074156f handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ.LJJIJIIJIL(handler);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final List<BaseNotice> LJJIJIL(int i, List<? extends BaseNotice> list, boolean z) {
        return this.LIZ.LJJIJIL(i, list, z);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final C157S LJJIJL(int i) {
        return this.LIZ.LJJIJL(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.INoticeService
    public final boolean LLJZIJLIL(NoticeCount noticeCount) {
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        return this.LIZ.LLJZIJLIL(noticeCount);
    }
}
