package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0nu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456800nu7 implements InterfaceC2270621DnN {
    public static final C1456800nu7 LIZ = new C1456800nu7();
    public static boolean LIZIZ;

    @Override // X.InterfaceC2270621DnN
    public final void onCancel(String str) {
    }

    @Override // X.InterfaceC2270621DnN
    public final void onSuccess(String str) {
        if (LIZIZ) {
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f1191c0);
        LIZIZ = true;
    }
}
