package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.15A2, reason: invalid class name */
/* loaded from: classes37.dex */
public class C15A2 extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {
    public BaseNotice a;
    public final View b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
    }

    public C15A2(View view) {
        super(view);
        this.b = view;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        BaseNotice baseNotice = this.a;
        if (baseNotice != null) {
            int vcdAuthStatus = baseNotice.getVcdAuthStatus();
            PlatformAbility.LIZIZ.getSocialNotice().LJJJ();
            if (vcdAuthStatus == 1) {
                return true;
            }
        }
        getLayoutPosition();
        return true;
    }
}
