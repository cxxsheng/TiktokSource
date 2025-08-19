package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.banner.LabelBannerUrl;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.push.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ph2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655730Ph2 extends RecyclerView.ViewHolder {
    public final ViewGroup a;
    public C655740Ph3 b;
    public LabelBannerUrl c;
    public boolean d;
    public boolean e;

    public final void release() {
        ALogger.d("KtvLabelBannerViewBinder", BuildConfig.BUILD_TYPE);
        C655740Ph3 c655740Ph3 = this.b;
        if (c655740Ph3 != null) {
            c655740Ph3.release();
        }
        this.b = null;
        this.e = false;
        this.d = false;
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C655730Ph2(View itemView, InterfaceC655750Ph4 listener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qas);
    }
}
