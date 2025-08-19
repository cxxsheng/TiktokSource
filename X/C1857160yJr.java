package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.search.history.ui.AbsHistoryViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857160yJr extends AbsHistoryViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1857160yJr(View itemView, C1857220yJx adapter) {
        super(itemView, adapter);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    public final void m2(int i, String str) {
        this.a.a.Yk1(str);
        try {
            this.a.notifyItemRemoved(i);
            C1857220yJx c1857220yJx = this.a;
            if (c1857220yJx.a.a.size() == 0) {
                c1857220yJx.b.h2().setVisibility(8);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.hi.ui.GroupHistoryViewHolder", "deleteConversationAndNotify", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("GroupHistoryViewHolder delete conversation failed" + e);
        }
    }
}
