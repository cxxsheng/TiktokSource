package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0sH6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1624810sH6 implements InterfaceC1256404p5 {
    @Override // X.InterfaceC1256404p5
    public void LIZ() {
    }

    @Override // X.InterfaceC1256404p5
    public void LIZIZ(String str, boolean z) {
        String strRelease;
        if (z) {
            strRelease = "上报成功";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("上报失败：");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        ToastUtil.centerToast(strRelease);
    }
}
