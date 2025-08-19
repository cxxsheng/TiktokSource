package X;

import android.view.View;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0krP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1339800krP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ View b;

    public RunnableC1339800krP(String str, View view) {
        this.a = str;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1339790krO interfaceC1339790krO;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if ((bottomTabAbility instanceof InterfaceC1339790krO) && (interfaceC1339790krO = (InterfaceC1339790krO) bottomTabAbility) != null) {
            interfaceC1339790krO.B91(this.b, this.a);
        }
    }
}
