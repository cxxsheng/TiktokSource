package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BMS extends PopupWindow {
    public final FragmentActivity LIZ;
    public View LIZIZ;
    public View LIZJ;
    public FrameLayout LIZLLL;
    public View LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BMS(FragmentActivity activity) {
        super(LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d07dd, (ViewGroup) null), -1, -1);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        setOutsideTouchable(true);
        setFocusable(true);
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ek3);
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ek1);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ekz);
        this.LIZLLL = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ek2);
    }
}
