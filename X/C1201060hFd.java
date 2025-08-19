package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201060hFd {
    public final View LIZ;
    public final TextView LIZIZ;
    public VideoItemParams LIZJ;
    public final NextLiveData<Integer> LIZLLL;
    public RecyclerView LJ;
    public C1397520mMV LJFF;
    public final C0VXJ LJI;

    public C1201060hFd(View rootView) {
        float specialDipSize;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZLLL = new NextLiveData<>();
        this.LJI = new C0VXJ(this);
        if (LargeFontModeService.LIZ().enableLargeFontCommentHotSwitch()) {
            specialDipSize = LargeFontModeService.LIZ().getSpecialDipSize(15.0f, UGCMonitor.EVENT_COMMENT);
        } else {
            specialDipSize = LargeFontModeService.LIZ().getSpecialDipSize(15.0f);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3jf_res_0x7f0abfd7);
        this.LIZIZ = textView;
        if (textView != null) {
            textView.setTextSize(1, specialDipSize);
        }
    }
}
