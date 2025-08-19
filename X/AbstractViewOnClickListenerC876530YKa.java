package X;

import android.view.View;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.0YKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractViewOnClickListenerC876530YKa implements View.OnClickListener {
    public final Long a = null;

    public abstract void LIZ();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean zIsDoubleClick;
        ViewEventTracker.onViewClick(view);
        Long l = this.a;
        if (l != null) {
            l.longValue();
            zIsDoubleClick = NoDoubleClickUtils.LIZ(view, this.a.longValue());
        } else {
            zIsDoubleClick = NoDoubleClickUtils.isDoubleClick(view);
        }
        if (zIsDoubleClick) {
            return;
        }
        LIZ();
    }
}
