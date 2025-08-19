package X;

import Y.ACallableS429S0100000_42;
import Y.ACallableS70S0300000_42;
import bolts.Task;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.sandbox.activity.DevelopModeActivity;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import java.util.List;

/* renamed from: X.15Lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20548415Lz implements C15M0 {
    public final /* synthetic */ PopupToast LIZ;
    public final /* synthetic */ DevelopModeActivity LIZIZ;

    public C20548415Lz(DevelopModeActivity developModeActivity, PopupToast popupToast) {
        this.LIZIZ = developModeActivity;
        this.LIZ = popupToast;
    }

    @Override // X.C15M0
    public final void LIZ(List<DevelopApp> list, boolean z) {
        Task.call(new ACallableS70S0300000_42(list, this, this.LIZ, 2), Task.UI_THREAD_EXECUTOR);
        ALog.i("DevelopModeActivity", "refresh develop when init develop mode success");
    }

    @Override // X.C15M0
    public final void onFail(int i, String str) {
        Task.call(new ACallableS429S0100000_42(this.LIZ, 19), Task.UI_THREAD_EXECUTOR);
        ALog.i("DevelopModeActivity", "refresh develop when init develop mode fail");
    }
}
