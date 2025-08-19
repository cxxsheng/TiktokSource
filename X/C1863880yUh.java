package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.duoshan.rips.titlebar.notice.DuoshanTopInteractiveLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0yUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863880yUh {
    public static void LIZ() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        final int interactiveNoticeUnreadCount = platformAbility.getAwemeNotice().getInteractiveNoticeUnreadCount();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update interactive count ");
        sb.append(interactiveNoticeUnreadCount);
        sb.append(", time is ");
        sb.append(System.currentTimeMillis());
        sb.append('$');
        IMLog.i(StringBuilderCache.release(sb));
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0yUi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuoshanTopInteractiveLogic.Companion.getClass();
                DuoshanTopInteractiveLogic.unreadCount.setValue(Integer.valueOf(interactiveNoticeUnreadCount));
            }
        });
        if (platformAbility.getAwemeNotice().LJIILJJIL()) {
            DuoshanTopInteractiveLogic.repo.storeInt("duoshan_im_left_top_notice_unread_count", interactiveNoticeUnreadCount);
        }
    }
}
