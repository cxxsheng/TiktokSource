package X;

import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetComponent;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.14Si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20310114Si implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SwitchNetComponent a;

    public RunnableC20310114Si(SwitchNetComponent switchNetComponent) {
        this.a = switchNetComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DmtToast.makeNeutralToast(this.a.getContext(), "正在使用移动数据提升网速").show();
        this.a.j.storeInt("key_last_toasted_day_r", DateUtils.LIZIZ(System.currentTimeMillis()));
    }
}
