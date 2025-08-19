package X;

import Y.ACListenerS77S0100000_40;
import android.content.Context;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;

/* renamed from: X.13zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20235513zq extends C566130M2e {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ C20234513zg LIZIZ;

    @Override // X.C566130M2e
    public final DmtDefaultStatus LIZ() {
        ACListenerS77S0100000_40 aCListenerS77S0100000_40 = new ACListenerS77S0100000_40(this, 6);
        FeedNetworkStateManager.LIZ.getClass();
        return this.LIZIZ.VV().LLZ(this.LIZ.getString(R.string.__res_0x7f11b48d), this.LIZ.getString(R.string.__res_0x7f11b489), FeedNetworkStateManager.LJFF(aCListenerS77S0100000_40));
    }

    public C20235513zq(C20234513zg c20234513zg, Context context) {
        this.LIZIZ = c20234513zg;
        this.LIZ = context;
    }
}
