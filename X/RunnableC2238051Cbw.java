package X;

import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Cbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class RunnableC2238051Cbw implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbsActivity a;
    public final /* synthetic */ CommonItemView b;

    public RunnableC2238051Cbw(CommonItemView commonItemView, AbsActivity absActivity) {
        this.a = absActivity;
        this.b = commonItemView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mutualViewItemHighlight itemView hide1 isViewValid=");
        sb.append(this.a.isViewValid());
        ALog.i("HighLightItemView", StringBuilderCache.release(sb));
        if (!this.a.isViewValid()) {
            return;
        }
        this.b.setBackgroundResource(R.drawable.__res_0x7f085890);
    }
}
