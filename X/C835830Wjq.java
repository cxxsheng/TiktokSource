package X;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wjq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835830Wjq extends Toast {
    public static final /* synthetic */ int LIZJ = 0;
    public final TextView LIZ;
    public final ImageView LIZIZ;

    @Override // android.widget.Toast
    public final void show() {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            if (Build.VERSION.SDK_INT == 25) {
                C826250WMq.LIZ(this);
            }
            super.show();
        } else {
            ModalEventMonitor.record(1, C835830Wjq.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C1261570ipE.LJ(C1282220jMX.LJIJ, System.currentTimeMillis(), C835830Wjq.class.getName(), null);
            }
            if (Build.VERSION.SDK_INT == 25) {
                C826250WMq.LIZ(this);
            }
            super.show();
        }
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0Wjs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.cancel();
            }
        }, 3L, TimeUnit.SECONDS);
    }

    public final void LIZ(float f) {
        int iDip2Px = (int) UIUtils.dip2Px(f);
        int iDip2Px2 = (int) UIUtils.dip2Px(12.0f);
        View viewCom_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView(this);
        if (viewCom_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView != null) {
            viewCom_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C835830Wjq(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2454, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2oi_res_0x7f0aba56);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m_y_res_0x7f0a58fe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZIZ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dqd);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            C2189431Afi.LIZLLL(R.color.__res_0x7f0601d2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        setView(viewInflate);
        setGravity(17, 0, 0);
    }
}
