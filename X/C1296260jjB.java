package X;

import Y.ARunnableS363S0100000_27;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.ss.android.ugc.aweme.legoImp.task.JsBridge2InitTask;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;

/* renamed from: X.0jjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1296260jjB implements ConfigurationCallbacks {
    public final /* synthetic */ JsBridge2InitTask a;

    @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
    public final void onChanged() {
        ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS363S0100000_27(this, 52));
    }

    public C1296260jjB(JsBridge2InitTask jsBridge2InitTask) {
        this.a = jsBridge2InitTask;
    }
}
