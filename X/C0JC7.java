package X;

import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.minigame.merge.miniapp.subscribe.SubscriptionSettingsActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.view.AppbrandSwitch;
import java.util.Set;

/* renamed from: X.0JC7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JC7 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AppbrandSwitch a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ RecyclerView c;
    public final /* synthetic */ SubscriptionSettingsActivity d;

    @Override // java.lang.Runnable
    public final void run() {
        SubscriptionSettingsActivity subscriptionSettingsActivity = this.d;
        subscriptionSettingsActivity.h = subscriptionSettingsActivity.g.isMainSwitchOn();
        SubscriptionSettingsActivity subscriptionSettingsActivity2 = this.d;
        subscriptionSettingsActivity2.i = subscriptionSettingsActivity2.h;
        final Set<C492230JBy> noAskSubscriptions = subscriptionSettingsActivity2.g.getNoAskSubscriptions();
        C0J9U.LIZLLL(new Runnable() { // from class: X.0JC6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0JC7 c0jc7 = this.b;
                c0jc7.a.setChecked(c0jc7.d.h);
                if (!noAskSubscriptions.isEmpty()) {
                    C0JC7 c0jc72 = this.b;
                    SubscriptionSettingsActivity subscriptionSettingsActivity3 = c0jc72.d;
                    subscriptionSettingsActivity3.j = true;
                    if (subscriptionSettingsActivity3.i) {
                        c0jc72.b.setVisibility(0);
                        this.b.c.setVisibility(0);
                    }
                    C0JC7 c0jc73 = this.b;
                    c0jc73.c.setLayoutManager(new LinearLayoutManager(c0jc73.d, 1, false));
                    C492230JBy[] c492230JByArr = new C492230JBy[noAskSubscriptions.size()];
                    C0JC7 c0jc74 = this.b;
                    c0jc74.c.setAdapter(new C0JC5(c0jc74.d, (C492230JBy[]) noAskSubscriptions.toArray(c492230JByArr)));
                }
            }
        }, true);
    }

    public C0JC7(SubscriptionSettingsActivity subscriptionSettingsActivity, AppbrandSwitch appbrandSwitch, TextView textView, RecyclerView recyclerView) {
        this.d = subscriptionSettingsActivity;
        this.a = appbrandSwitch;
        this.b = textView;
        this.c = recyclerView;
    }
}
