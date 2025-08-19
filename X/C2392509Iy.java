package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Iy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2392509Iy extends C09L0 {
    public final DuxTextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2392509Iy(ViewGroup parent, Fragment fragment) {
        super(C19405010pB.LIZJ(R.layout.__res_0x7f0d2372, parent));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.krw);
    }
}
