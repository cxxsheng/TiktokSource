package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e47, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1078600e47 extends RecyclerView.ViewHolder {
    public final C1078580e45 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1078600e47(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = C1078590e46.LIZ(this);
    }

    public final View getView(int i) {
        C1078580e45 c1078580e45 = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = c1078580e45.LIZIZ.get(i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1078580e45.LIZ, i);
        }
        c1078580e45.LIZIZ.put(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        throw new NullPointerException("null cannot be cast to non-null type V of com.bytedance.ies.fluent2.util.Query.require");
    }
}
