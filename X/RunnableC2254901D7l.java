package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.antiburn.AntiBurnFrequencyManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1D7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class RunnableC2254901D7l implements Runnable {
    public static final RunnableC2254901D7l a = new RunnableC2254901D7l();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C2209671BTm viewModel;
        MutableLiveData<Float> mutableLiveData;
        C1918820zvJ.LIZ.getClass();
        float fLIZ = C1918820zvJ.LIZ("top", true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("antiBurnTopSelectedAlpha: ");
        sb.append(fLIZ);
        sb.append(", source: reduceTopGrayRunnable");
        ALog.i("AntiBurnComponent", StringBuilderCache.release(sb));
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (viewModel = topTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.j) != null) {
            mutableLiveData.setValue(Float.valueOf(fLIZ));
        }
        AntiBurnFrequencyManager.LIZLLL("top");
        C0NHE.LIZ(fLIZ, "top");
    }
}
