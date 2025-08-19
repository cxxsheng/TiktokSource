package X;

import android.view.View;
import com.bytedance.dux.badge.DuxBadgeView;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1BWX, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BWX implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public C1BWX(int i, DuxBadgeView duxBadgeView) {
        this.a = i;
        this.b = duxBadgeView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.checkBadgeColorFilter(this.a, this.b);
        }
    }
}
