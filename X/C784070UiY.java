package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784070UiY<VH> {
    public final int LIZ;
    public final Function2<? super VH, ? super View, Unit> LIZIZ;
    public final int LIZJ;

    public C784070UiY(int i, int i2, Function2 function2) {
        this.LIZ = i;
        this.LIZIZ = function2;
        this.LIZJ = i2;
    }

    public final void LIZ(View root, C1AGN c1agn, C784040UiV statusManager) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(statusManager, "statusManager");
        int i = this.LIZ;
        if (i == -1 || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, i)) == null) {
            return;
        }
        int i2 = this.LIZJ;
        statusManager.getClass();
        if (!statusManager.LIZIZ.containsKey(Integer.valueOf(i2))) {
            statusManager.LIZIZ.put(Integer.valueOf(i2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 8) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            Function2<? super VH, ? super View, Unit> function2 = this.LIZIZ;
            if (function2 != null) {
                function2.invoke(c1agn, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status: ");
        sb.append(i2);
        sb.append(", view: ");
        sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
