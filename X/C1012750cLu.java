package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import io.reactivex.functions.Consumer;

/* renamed from: X.0cLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final /* synthetic */ class C1012750cLu implements Consumer {
    public final /* synthetic */ C1012670cLm a;
    public final /* synthetic */ User b;
    public final /* synthetic */ Aweme c;

    public /* synthetic */ C1012750cLu(C1012670cLm c1012670cLm, User user, Aweme aweme) {
        this.a = c1012670cLm;
        this.b = user;
        this.c = aweme;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        long jLongValue;
        C1012670cLm c1012670cLm = this.a;
        User user = this.b;
        Aweme aweme = this.c;
        Long l = (Long) obj;
        c1012670cLm.getClass();
        if (l == null) {
            jLongValue = 0;
        } else {
            jLongValue = l.longValue();
        }
        user.roomId = jLongValue;
        if (aweme.isLive() && 0 == user.roomId) {
            c1012670cLm.LLILLJJLI(user.getUid());
            BusinessComponentServiceUtils.getLiveStateManager().removeCache(Long.valueOf(user.getUid()).longValue());
        }
    }
}
